package QuanLyThuVien;

import NguyenNhatQuan.observer.Observer;

public class LibraryUser implements Observer<String> {
    private final String name;

    public LibraryUser(String name) {
        this.name = name;
    }

    @Override
    public void update(String event) {
        System.out.println("[User " + name + "] Notification: " + event);
    }
}
