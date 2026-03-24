package QuanLyThuVien.borrow;

public class SpecialEditionRequestDecorator extends BorrowDecorator {
    private final String note;

    public SpecialEditionRequestDecorator(Borrow wrapped, String note) {
        super(wrapped);
        this.note = note;
    }

    @Override
    public String borrow() {
        return super.borrow() + String.format(" (special request: %s)", note);
    }
}

