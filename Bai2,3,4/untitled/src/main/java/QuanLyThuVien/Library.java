package QuanLyThuVien;

import NguyenNhatQuan.observer.Observer;
import NguyenNhatQuan.observer.Subject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import QuanLyThuVien.search.SearchStrategy;

public class Library implements Subject<String> {
    private static Library instance;
    private final List<Book> books = new ArrayList<>();
    private final List<Observer<String>> observers = new ArrayList<>();
    private SearchStrategy searchStrategy;

    private Library() {}

    public static synchronized Library getInstance() {
        if (instance == null) instance = new Library();
        return instance;
    }

    public synchronized void addBook(Book book) {
        books.add(book);
        notifyObservers("New book added: " + book.getTitle());
    }

    public synchronized List<Book> listBooks() {
        return Collections.unmodifiableList(books);
    }

    public synchronized Optional<Book> findById(String id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst();
    }

    public synchronized boolean borrowBook(String id) {
        Optional<Book> ob = findById(id);
        if (!ob.isPresent()) return false;
        Book b = ob.get();
        if (!b.isAvailable()) return false;
        b.setAvailable(false);
        notifyObservers("Book borrowed: " + b.getTitle());
        return true;
    }

    public synchronized boolean returnBook(String id) {
        Optional<Book> ob = findById(id);
        if (!ob.isPresent()) return false;
        Book b = ob.get();
        if (b.isAvailable()) return false;
        b.setAvailable(true);
        notifyObservers("Book returned: " + b.getTitle());
        return true;
    }

    public synchronized List<Book> search(String keyword) {
        if (searchStrategy == null) return books;
        return searchStrategy.search(books, keyword);
    }

    public synchronized void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }

    @Override
    public void registerObserver(Observer<String> o) {
        if (o != null && !observers.contains(o)) observers.add(o);
    }

    @Override
    public void removeObserver(Observer<String> o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(String event) {
        for (Observer<String> o : new ArrayList<>(observers)) {
            o.update(event);
        }
    }
}
