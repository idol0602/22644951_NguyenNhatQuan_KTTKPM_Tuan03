package QuanLyThuVien.search;

import QuanLyThuVien.Book;
import java.util.List;
import java.util.stream.Collectors;

public class SearchByTitle implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String keyword) {
        String k = keyword == null ? "" : keyword.toLowerCase();
        return books.stream().filter(b -> b.getTitle().toLowerCase().contains(k)).collect(Collectors.toList());
    }
}

