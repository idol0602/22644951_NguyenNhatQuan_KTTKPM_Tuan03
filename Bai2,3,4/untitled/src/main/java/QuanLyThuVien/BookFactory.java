package QuanLyThuVien;

public class BookFactory {
    public enum Type { PRINTED, EBOOK, AUDIO }

    public static Book createBook(Type type, String id, String title, String author, String genre, Object extra) {
        switch (type) {
            case PRINTED:
                return new PrintedBook(id, title, author, genre);
            case EBOOK:
                return new Ebook(id, title, author, genre, extra instanceof String ? (String) extra : "");
            case AUDIO:
                return new AudioBook(id, title, author, genre, extra instanceof Integer ? (Integer) extra : 0);
            default:
                throw new IllegalArgumentException("Unknown book type");
        }
    }
}

