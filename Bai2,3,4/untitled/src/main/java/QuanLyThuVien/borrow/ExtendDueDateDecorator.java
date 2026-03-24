package QuanLyThuVien.borrow;

public class ExtendDueDateDecorator extends BorrowDecorator {
    private final int extraDays;

    public ExtendDueDateDecorator(Borrow wrapped, int extraDays) {
        super(wrapped);
        this.extraDays = extraDays;
    }

    @Override
    public String borrow() {
        return super.borrow() + String.format(" (extended %d days)", extraDays);
    }
}

