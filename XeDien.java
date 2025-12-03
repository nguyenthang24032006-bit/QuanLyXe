

public class XeDien extends Xe {
    private double dungLuongPin;
    private String thoiGianSac;
    private String loaiPin;

    public XeDien(String maXe, String tenXe, int namSanXuat, String hangSanXuat, String mauSac, int soLuong, double giaGoc, String tinhTrang, String viTri, double dungLuongPin, String thoiGianSac, String loaiPin) {
        super(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri);
        this.dungLuongPin = dungLuongPin;
        this.thoiGianSac = thoiGianSac;
        this.loaiPin = loaiPin;
    }
    public double getDungLuongPin() {
    return dungLuongPin;
   }
    public String getThoiGianSac() {
    return thoiGianSac;
     }
    public String getLoaiPin() {
    return loaiPin;
    }

    @Override
    public double tinhGiaBan() {
        //  Giá bán xe điện = Giá gốc + 10% VAT
        return this.giaGoc * 1.1;
    }

    @Override
    public String toString() {
        return super.toString() + String.format("|XeDien|%.2f|%s|%s", dungLuongPin, thoiGianSac, loaiPin);
    }

}
