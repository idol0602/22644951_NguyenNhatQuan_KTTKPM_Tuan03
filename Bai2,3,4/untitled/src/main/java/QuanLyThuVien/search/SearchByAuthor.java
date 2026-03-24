package QuanLyThuVien.search;

import QuanLyThuVien.Book;
import java.util.List;
import java.util.stream.Collectors;

public class SearchByAuthor implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String keyword) {
        String k = keyword == null ? "" : keyword.toLowerCase();
        return books.stream().filter(b -> b.getAuthor().toLowerCase().contains(k)).collect(Collectors.toList());
    }
}

