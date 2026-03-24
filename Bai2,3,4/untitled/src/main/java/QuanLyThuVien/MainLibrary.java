package QuanLyThuVien;

import QuanLyThuVien.search.*;
import QuanLyThuVien.borrow.*;

public class MainLibrary {
    public static void main(String[] args) {
        Library lib = Library.getInstance();

        // register observers
        LibraryUser alice = new LibraryUser("Alice");
        LibraryUser bob = new LibraryUser("Bob");
        lib.registerObserver(alice);
        lib.registerObserver(bob);

        // create books using factory
        Book b1 = BookFactory.createBook(BookFactory.Type.PRINTED, "B1", "The Java Handbook", "Herbert", "Programming", null);
        Book b2 = BookFactory.createBook(BookFactory.Type.EBOOK, "B2", "Effective Java", "Joshua Bloch", "Programming", "http://example.com/ej.pdf");
        Book b3 = BookFactory.createBook(BookFactory.Type.AUDIO, "B3", "Clean Code Audio", "Robert C. Martin", "Programming", 360);

        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);

        System.out.println("All books:");
        lib.listBooks().forEach(System.out::println);

        // search by title
        lib.setSearchStrategy(new SearchByTitle());
        System.out.println("Search 'Java' by title:");
        lib.search("Java").forEach(System.out::println);

        // borrow a book with decorators
        if (lib.borrowBook("B1")) {
            Borrow borrow = new BasicBorrow(b1, "Charlie");
            borrow = new ExtendDueDateDecorator(borrow, 7);
            borrow = new SpecialEditionRequestDecorator(borrow, "Braille edition");
            System.out.println(borrow.borrow());
        }

        // return book
        lib.returnBook("B1");
    }
}

