
import java.util.ArrayList;

public interface IQuanLyXe {
    void themXe(Xe xe);
    void xoaXe(String maXe);
    void capNhatXe(String maXe, Xe xeMoi); // Sẽ được triển khai chi tiết hơn trong class Impl
    void timKiemXe(String maXe);
    ArrayList<Xe> hienThiDanhSach();
    ArrayList<Xe> getDanhSach();
}
