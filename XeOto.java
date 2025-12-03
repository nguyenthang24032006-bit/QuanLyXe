

public class XeOto extends Xe {
    private String soChoNgoi;
    private String dungTichDongCo;
    private String kieuDangXe;

    public XeOto(String maXe, String tenXe, int namSanXuat, String hangSanXuat, String mauSac, int soLuong, double giaGoc, String tinhTrang, String viTri, String soChoNgoi, String dungTichDongCo, String kieuDangXe) {
        super(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri);
        this.soChoNgoi = soChoNgoi;
        this.dungTichDongCo = dungTichDongCo;
        this.kieuDangXe = kieuDangXe;
    }
        public String getSoChoNgoi() {
    return soChoNgoi;
}
public String getDungTichDongCo() {
    return dungTichDongCo;
}
public String getKieuDangXe() {
    return kieuDangXe;
}
    @Override
    public double tinhGiaBan() {
        //  Giá bán ô tô = Giá gốc + 15% phí/thuế
        return this.giaGoc * 1.15;
    }

    @Override
    public String toString() {
        // Thêm trường riêng và tên lớp (XeOto) để ghi file
        return super.toString() + String.format("|XeOto|%s|%s|%s", soChoNgoi, dungTichDongCo, kieuDangXe);
    }

}
