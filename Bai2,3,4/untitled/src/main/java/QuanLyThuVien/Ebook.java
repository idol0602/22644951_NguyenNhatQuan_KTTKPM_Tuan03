package QuanLyThuVien;

public class Ebook extends Book {
    private final String downloadUrl;

    public Ebook(String id, String title, String author, String genre, String downloadUrl) {
        super(id, title, author, genre);
        this.downloadUrl = downloadUrl;
    }

    public String getDownloadUrl() { return downloadUrl; }
}

