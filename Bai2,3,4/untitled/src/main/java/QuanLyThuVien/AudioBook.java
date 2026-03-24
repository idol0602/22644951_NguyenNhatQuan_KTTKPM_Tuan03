package QuanLyThuVien;

public class AudioBook extends Book {
    private final int durationMinutes;

    public AudioBook(String id, String title, String author, String genre, int durationMinutes) {
        super(id, title, author, genre);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }
}

