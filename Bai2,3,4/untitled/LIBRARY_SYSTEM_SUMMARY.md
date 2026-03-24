# Hệ Thống Quản Lý Thư Viện - Library Management System

## Tóm Tắt (Summary)

Đã hoàn thành xây dựng hệ thống quản lý thư viện sử dụng 5 Design Patterns chính:

1. **Singleton Pattern** - Library (đảm bảo chỉ có một instance duy nhất)
2. **Factory Method Pattern** - BookFactory (tạo các loại sách khác nhau: Printed, Ebook, Audio)
3. **Strategy Pattern** - SearchStrategy (tìm kiếm theo Title, Author, Genre)
4. **Observer Pattern** - Library với LibraryUser (thông báo khi có sách mới, mượn, trả)
5. **Decorator Pattern** - Borrow decorators (mở rộng tính năng mượn sách)

## Cấu Trúc File (File Structure)

### Core Classes
- `src/main/java/QuanLyThuVien/Book.java` - Base class cho sách
- `src/main/java/QuanLyThuVien/PrintedBook.java` - Sách in giấy
- `src/main/java/QuanLyThuVien/Ebook.java` - Sách điện tử
- `src/main/java/QuanLyThuVien/AudioBook.java` - Sách nói
- `src/main/java/QuanLyThuVien/BookFactory.java` - Factory tạo sách
- `src/main/java/QuanLyThuVien/Library.java` - Singleton quản lý thư viện

### Observer
- `src/main/java/QuanLyThuVien/LibraryUser.java` - Observer (người dùng)
- `src/main/java/NguyenNhatQuan/observer/Observer.java` - Observer interface
- `src/main/java/NguyenNhatQuan/observer/Subject.java` - Subject interface

### Search Strategy
- `src/main/java/QuanLyThuVien/search/SearchStrategy.java` - Strategy interface
- `src/main/java/QuanLyThuVien/search/SearchByTitle.java`
- `src/main/java/QuanLyThuVien/search/SearchByAuthor.java`
- `src/main/java/QuanLyThuVien/search/SearchByGenre.java`

### Borrow Decorator
- `src/main/java/QuanLyThuVien/borrow/Borrow.java` - Borrow interface
- `src/main/java/QuanLyThuVien/borrow/BasicBorrow.java` - Base implementation
- `src/main/java/QuanLyThuVien/borrow/BorrowDecorator.java` - Abstract decorator
- `src/main/java/QuanLyThuVien/borrow/ExtendDueDateDecorator.java` - Extend due date
- `src/main/java/QuanLyThuVien/borrow/SpecialEditionRequestDecorator.java` - Special edition

### Demo & Diagram
- `src/main/java/QuanLyThuVien/MainLibrary.java` - Demo chương trình
- `docs/library_system.puml` - PlantUML sơ đồ hệ thống

## Cách Chạy (How to Run)

### 1. Biên dịch (Compile)
```bash
# Tạo thư mục classes
mkdir target\classes

# Biên dịch tất cả file Java
javac -d target/classes -sourcepath src/main/java ^
  src/main/java/NguyenNhatQuan/observer/*.java ^
  src/main/java/QuanLyThuVien/*.java ^
  src/main/java/QuanLyThuVien/search/*.java ^
  src/main/java/QuanLyThuVien/borrow/*.java
```

### 2. Chạy Demo (Run Demo)
```bash
java -cp target/classes QuanLyThuVien.MainLibrary
```

### 3. Kỳ vọng Output (Expected Output)
```
--- Thêm sách (Adding books) ---
[User Alice] Notification: New book added: The Java Handbook
[User Bob] Notification: New book added: The Java Handbook
[User Alice] Notification: New book added: Effective Java
...

All books:
[B1] The Java Handbook - Herbert (Programming) (available)
[B2] Effective Java - Joshua Bloch (Programming) (borrowed)
...

Search 'Java' by title:
[B1] The Java Handbook - Herbert (Programming) (available)
[B2] Effective Java - Joshua Bloch (Programming) (borrowed)

--- Mượn sách (Borrowing) ---
[User Alice] Notification: Book borrowed: The Java Handbook
Charlie borrowed 'The Java Handbook' (extended 7 days) (special request: Braille edition)

--- Trả sách (Returning) ---
[User Alice] Notification: Book returned: The Java Handbook
```

## Lỗi Cú Pháp Đã Sửa (Syntax Errors Fixed)

### Lỗi 1: Package Resolution
**Vấn đề:** Có nhiều package `observer` ở các vị trí khác nhau:
- `Observer.observer.Observer`
- `NguyenNhatQuan.observer.Observer`
- `QuanLyThuVien.observer.Observer`

**Giải pháp:** 
- Library.java: Import từ `NguyenNhatQuan.observer`
- LibraryUser.java: Import từ `NguyenNhatQuan.observer`
- Một package duy nhất được sử dụng để tránh xung đột type

### Lỗi 2: Generic Type Mismatch
**Vấn đề:** `Library.registerObserver(Observer<String>)` không thể nhận `LibraryUser` vì kiểu không khớp.

**Giải pháp:** Đảm bảo `LibraryUser implements Observer<String>` sử dụng cùng `Observer` interface từ `NguyenNhatQuan.observer.Observer`.

## Ví Dụ Sử Dụng (Usage Example)

```java
// 1. Lấy instance của Library (Singleton)
Library lib = Library.getInstance();

// 2. Tạo sách qua Factory
Book book = BookFactory.createBook(
    BookFactory.Type.EBOOK, 
    "B1", 
    "Java Design Patterns", 
    "Gang of Four", 
    "Programming",
    "http://example.com/book.pdf"
);

// 3. Thêm sách vào thư viện (trigger Observer notification)
lib.addBook(book);

// 4. Đặt chiến lược tìm kiếm (Strategy Pattern)
lib.setSearchStrategy(new SearchByTitle());
List<Book> results = lib.search("Design");

// 5. Mượn sách với Decorator
if (lib.borrowBook("B1")) {
    Borrow borrow = new BasicBorrow(book, "John");
    borrow = new ExtendDueDateDecorator(borrow, 7);
    borrow = new SpecialEditionRequestDecorator(borrow, "Large print");
    System.out.println(borrow.borrow());
}

// 6. Trả sách
lib.returnBook("B1");
```

## Design Pattern Details

### 1. Singleton - Library
```java
public class Library implements Subject<String> {
    private static Library instance;
    
    private Library() {} // Constructor private
    
    public static synchronized Library getInstance() {
        if (instance == null) instance = new Library();
        return instance;
    }
}
```

### 2. Factory Method - BookFactory
```java
public class BookFactory {
    public enum Type { PRINTED, EBOOK, AUDIO }
    
    public static Book createBook(Type type, String id, String title, 
                                   String author, String genre, Object extra) {
        switch (type) {
            case PRINTED: return new PrintedBook(...);
            case EBOOK: return new Ebook(...);
            case AUDIO: return new AudioBook(...);
        }
    }
}
```

### 3. Strategy - SearchStrategy
```java
public interface SearchStrategy {
    List<Book> search(List<Book> books, String keyword);
}

// Runtime switching:
lib.setSearchStrategy(new SearchByTitle());
lib.search("Java");
```

### 4. Observer - Notification
```java
lib.registerObserver(new LibraryUser("Alice"));
lib.addBook(book); // Triggers: "Book added notification"
lib.borrowBook("B1"); // Triggers: "Book borrowed notification"
```

### 5. Decorator - Borrow Features
```java
Borrow borrow = new BasicBorrow(book, "John");
borrow = new ExtendDueDateDecorator(borrow, 7);
borrow = new SpecialEditionRequestDecorator(borrow, "Braille");
// Output: "John borrowed ... (extended 7 days) (special request: Braille)"
```

## PlantUML Diagram

File: `docs/library_system.puml`

Sơ đồ mô tả:
- Mối quan hệ giữa các class
- Interfaces (Factory, Strategy, Observer, Borrow)
- Implementations (PrintedBook, Ebook, AudioBook, etc.)

Để render:
```bash
plantuml docs\library_system.puml
```
hoặc xem online: https://www.plantuml.com/plantuml/

## Kết Luận (Conclusion)

Hệ thống quản lý thư viện đã được triển khai hoàn chỉnh với:
✅ Singleton - Đảm bảo một Library duy nhất
✅ Factory - Tạo các loại sách khác nhau
✅ Strategy - Tìm kiếm linh hoạt theo nhiều tiêu chí
✅ Observer - Thông báo tự động cho người dùng
✅ Decorator - Mở rộng tính năng mượn sách
✅ Compilable & Runnable - Biên dịch và chạy thành công
✅ PlantUML - Sơ đồ minh họa hệ thống

