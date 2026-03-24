package QuanLyThuVien.borrow;

public abstract class BorrowDecorator implements Borrow {
    protected final Borrow wrapped;

    public BorrowDecorator(Borrow wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public String borrow() {
        return wrapped.borrow();
    }
}

