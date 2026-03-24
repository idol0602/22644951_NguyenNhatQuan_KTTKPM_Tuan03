package QuanLyThuVien.borrow;

import QuanLyThuVien.Book;

public class BasicBorrow implements Borrow {
    protected final Book book;
    protected final String borrower;

    public BasicBorrow(Book book, String borrower) {
        this.book = book;
        this.borrower = borrower;
    }

    @Override
    public String borrow() {
        return String.format("%s borrowed '%s'", borrower, book.getTitle());
    }
}

