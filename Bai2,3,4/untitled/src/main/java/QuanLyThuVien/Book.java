package QuanLyThuVien;

public abstract class Book {
    protected final String id;
    protected final String title;
    protected final String author;
    protected final String genre;
    protected boolean available = true;

    public Book(String id, String title, String author, String genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s) %s", id, title, author, genre, available?"(available)":"(borrowed)");
    }
}

