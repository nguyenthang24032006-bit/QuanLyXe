

public class XeGanMay extends Xe {
    private int dungTichXL;
    private String loaiXe;
    private String trongLuong;

    public XeGanMay(String maXe, String tenXe, int namSanXuat, String hangSanXuat, String mauSac, int soLuong, double giaGoc, String tinhTrang, String viTri, int dungTichXL, String loaiXe, String trongLuong) {
        super(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri);
        this.dungTichXL = dungTichXL;
        this.loaiXe = loaiXe;
        this.trongLuong = trongLuong;
    }
         public int getDungTichXL() {
    return dungTichXL;
}
public String getLoaiXe() {
    return loaiXe;
}
public String getTrongLuong() {
    return trongLuong;
}
    @Override
    public double tinhGiaBan() {
        //  Giá bán xe gắn máy = Giá gốc + 5% phí trước bạ
        return this.giaGoc * 1.05;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("|XeGanMay|%d|%s|%s", dungTichXL, loaiXe, trongLuong);
    }

  
}