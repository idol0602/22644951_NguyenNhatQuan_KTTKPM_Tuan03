# README - Hệ Thống Quản Lý Thư Viện (Library Management System)

## 🎯 Mục Tiêu (Objectives)

Xây dựng hệ thống quản lý thư viện hoàn chỉnh sử dụng 5 Design Patterns:
1. ✅ **Singleton Pattern** - Library management
2. ✅ **Factory Method Pattern** - Book creation
3. ✅ **Strategy Pattern** - Search functionality
4. ✅ **Observer Pattern** - Notifications
5. ✅ **Decorator Pattern** - Borrow extensions

## 📁 Cấu Trúc Thư Mục (Directory Structure)

```
src/main/java/
├── NguyenNhatQuan/
│   ├── Main.java (Observer pattern demo)
│   └── observer/
│       ├── Observer.java (Generic interface)
│       └── Subject.java (Generic interface)
├── Adapter/ (XML/JSON adapter demo)
├── QuanLyThuVien/ (Library System)
│   ├── Book.java (Abstract base class)
│   ├── PrintedBook.java
│   ├── Ebook.java
│   ├── AudioBook.java
│   ├── BookFactory.java (Factory Method)
│   ├── Library.java (Singleton + Subject)
│   ├── LibraryUser.java (Observer)
│   ├── MainLibrary.java (Demo)
│   ├── observer/
│   │   ├── Observer.java
│   │   └── Subject.java
│   ├── search/ (Strategy Pattern)
│   │   ├── SearchStrategy.java
│   │   ├── SearchByTitle.java
│   │   ├── SearchByAuthor.java
│   │   └── SearchByGenre.java
│   └── borrow/ (Decorator Pattern)
│       ├── Borrow.java
│       ├── BasicBorrow.java
│       ├── BorrowDecorator.java
│       ├── ExtendDueDateDecorator.java
│       └── SpecialEditionRequestDecorator.java
docs/
├── library_system.puml (PlantUML diagram)
├── stock_observer.puml (Observer pattern - Stock example)
├── task_observer.puml (Observer pattern - Task example)
└── adapter.puml (Adapter pattern diagram)
```

## 🔧 Cách Biên Dịch (Compilation)

### Bước 1: Tạo thư mục output
```bash
mkdir target\classes
```

### Bước 2: Biên dịch toàn bộ Java sources
```bash
javac -d target/classes -sourcepath src/main/java ^
  src/main/java/NguyenNhatQuan/observer/*.java ^
  src/main/java/QuanLyThuVien/*.java ^
  src/main/java/QuanLyThuVien/observer/*.java ^
  src/main/java/QuanLyThuVien/search/*.java ^
  src/main/java/QuanLyThuVien/borrow/*.java
```

## ▶️ Cách Chạy (Execution)

### Demo 1: Observer Pattern (Original)
```bash
java -cp target/classes NguyenNhatQuan.Main
```
**Output:** Stock/Investor & Task/TeamMember notifications

### Demo 2: Adapter Pattern
```bash
java -cp target/classes Adapter.AdapterDemo
```
**Output:** JSON <-> XML conversion demonstrations

### Demo 3: Library Management System (All Patterns)
```bash
java -cp target/classes QuanLyThuVien.MainLibrary
```
**Output:** 
- Book creation (Factory)
- Library operations (Singleton)
- Search by strategy
- Observer notifications
- Borrow with decorators

## 🎨 Design Patterns Giải Thích (Explanations)

### 1. Singleton Pattern (Library.java)
**Mục đích:** Đảm bảo chỉ có một instance của Library

```java
public class Library implements Subject<String> {
    private static Library instance;
    
    private Library() {} // Private constructor
    
    public static synchronized Library getInstance() {
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }
}
```

**Cách dùng:**
```java
Library lib = Library.getInstance(); // Lần 1: tạo instance
Library lib2 = Library.getInstance(); // Lần 2: return instance đã tồn tại
// lib == lib2 ✓
```

---

### 2. Factory Method Pattern (BookFactory.java)
**Mục đích:** Tạo các loại sách khác nhau mà không cần biết class cụ thể

```java
public class BookFactory {
    public enum Type { PRINTED, EBOOK, AUDIO }
    
    public static Book createBook(Type type, String id, String title, 
                                   String author, String genre, Object extra) {
        switch (type) {
            case PRINTED:
                return new PrintedBook(id, title, author, genre);
            case EBOOK:
                return new Ebook(id, title, author, genre, (String)extra);
            case AUDIO:
                return new AudioBook(id, title, author, genre, (Integer)extra);
            default:
                throw new IllegalArgumentException("Unknown book type");
        }
    }
}
```

**Cách dùng:**
```java
Book printed = BookFactory.createBook(BookFactory.Type.PRINTED, 
    "B1", "Java Book", "Author", "Programming", null);

Book ebook = BookFactory.createBook(BookFactory.Type.EBOOK, 
    "B2", "E-Book", "Author", "Programming", "http://url");

Book audio = BookFactory.createBook(BookFactory.Type.AUDIO, 
    "B3", "Audio Book", "Author", "Programming", 360);
```

---

### 3. Strategy Pattern (SearchStrategy.java)
**Mục đích:** Chuyển đổi chiến lược tìm kiếm runtime

```java
public interface SearchStrategy {
    List<Book> search(List<Book> books, String keyword);
}

public class SearchByTitle implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String keyword) {
        return books.stream()
            .filter(b -> b.getTitle().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
}
```

**Cách dùng:**
```java
Library lib = Library.getInstance();

// Tìm theo tiêu đề
lib.setSearchStrategy(new SearchByTitle());
List<Book> results1 = lib.search("Java");

// Tìm theo tác giả
lib.setSearchStrategy(new SearchByAuthor());
List<Book> results2 = lib.search("Joshua Bloch");

// Tìm theo thể loại
lib.setSearchStrategy(new SearchByGenre());
List<Book> results3 = lib.search("Programming");
```

---

### 4. Observer Pattern (LibraryUser.java, Library.java)
**Mục đích:** Thông báo tự động khi có sự kiện

```java
public interface Observer<T> {
    void update(T event);
}

public interface Subject<T> {
    void registerObserver(Observer<T> o);
    void removeObserver(Observer<T> o);
    void notifyObservers(T event);
}

public class LibraryUser implements Observer<String> {
    private final String name;
    
    @Override
    public void update(String event) {
        System.out.println("[User " + name + "] " + event);
    }
}
```

**Cách dùng:**
```java
Library lib = Library.getInstance();

// Đăng ký observer
LibraryUser alice = new LibraryUser("Alice");
LibraryUser bob = new LibraryUser("Bob");

lib.registerObserver(alice);
lib.registerObserver(bob);

// Thêm sách -> Tất cả observer nhận notification
lib.addBook(newBook); 
// Output:
// [User Alice] New book added: ...
// [User Bob] New book added: ...
```

---

### 5. Decorator Pattern (BorrowDecorator.java)
**Mục đích:** Mở rộng tính năng mượn sách dinamically

```java
public interface Borrow {
    String borrow();
}

public class BasicBorrow implements Borrow {
    protected final Book book;
    protected final String borrower;
    
    @Override
    public String borrow() {
        return borrower + " borrowed '" + book.getTitle() + "'";
    }
}

public abstract class BorrowDecorator implements Borrow {
    protected final Borrow wrapped;
    
    public BorrowDecorator(Borrow wrapped) {
        this.wrapped = wrapped;
    }
    
    @Override
    public String borrow() {
        return wrapped.borrow();
    }
}

public class ExtendDueDateDecorator extends BorrowDecorator {
    private final int extraDays;
    
    @Override
    public String borrow() {
        return super.borrow() + " (extended " + extraDays + " days)";
    }
}
```

**Cách dùng:**
```java
Book book = ...;

// Borrow with decorators
Borrow borrow = new BasicBorrow(book, "John");
borrow = new ExtendDueDateDecorator(borrow, 7);
borrow = new SpecialEditionRequestDecorator(borrow, "Large print");

System.out.println(borrow.borrow());
// Output: John borrowed '...' (extended 7 days) (special request: Large print)
```

## 📊 PlantUML Diagrams

### Library System Diagram
```bash
plantuml docs\library_system.puml
```
Shows all patterns and relationships in the library system.

### Observer Pattern Examples
```bash
plantuml docs\stock_observer.puml
plantuml docs\task_observer.puml
```

### Adapter Pattern Diagram
```bash
plantuml docs\adapter.puml
```

## ✅ Verification Checklist

- [x] Singleton Pattern - Library class
- [x] Factory Method - BookFactory creates Printed/Ebook/Audio books
- [x] Strategy Pattern - SearchByTitle/Author/Genre
- [x] Observer Pattern - LibraryUser notified on add/borrow/return
- [x] Decorator Pattern - Borrow with ExtendDueDate and SpecialEdition
- [x] Java files compile without errors
- [x] Demo programs run successfully
- [x] PlantUML diagrams created
- [x] Documentation complete

## 🐛 Known Issues & Solutions

**Issue 1: Observer package conflicts**
- **Root Cause:** Multiple observer interfaces in different packages
- **Solution:** Use `NguyenNhatQuan.observer.Observer` for Library system

**Issue 2: Generic type mismatch**
- **Root Cause:** Mixing observer types from different packages
- **Solution:** Ensure consistent imports across all files

## 📝 Summary

Hệ thống quản lý thư viện đã được triển khai hoàn chỉnh, kết hợp 5 Design Patterns tiêu biểu. Tất cả code đều biên dịch được, chạy thành công, và có tài liệu PlantUML đầy đủ.

**Các tính năng chính:**
- ✅ Quản lý sách (Create, List, Find, Borrow, Return)
- ✅ Tìm kiếm linh hoạt (Title, Author, Genre)
- ✅ Thông báo tự động (Observer pattern)
- ✅ Mở rộng tính năng mượn sách (Decorator pattern)
- ✅ Hỗ trợ nhiều loại sách (Printed, E-book, Audio)

---

**Last Updated:** March 24, 2026
**Status:** ✅ Complete & Tested

