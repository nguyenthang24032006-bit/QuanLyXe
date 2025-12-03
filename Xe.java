

public abstract class Xe implements IKiemKe, IGiaBan {
    // Thuộc tính
    protected String maXe;
    protected String tenXe;
    protected int namSanXuat;
    protected String hangSanXuat;
    protected String mauSac;
    protected int soLuong;
    protected double giaGoc; 
    protected String tinhTrang;
    protected String viTri;

    // Constructor
    public Xe(String maXe, String tenXe, int namSanXuat, String hangSanXuat, String mauSac, int soLuong, double giaGoc, String tinhTrang, String viTri) {
        this.maXe = maXe;
        this.tenXe = tenXe;
        this.namSanXuat = namSanXuat;
        this.hangSanXuat = hangSanXuat;
        this.mauSac = mauSac;
        this.soLuong = soLuong;
        this.giaGoc = giaGoc;
        this.tinhTrang = tinhTrang;
        this.viTri = viTri;
    }

    // Getters
    public String getMaXe() { return maXe; }
    public String getTenXe() { return tenXe; }
    public int getNamSanXuat() { return namSanXuat; }
    public String getHangSanXuat() { return hangSanXuat; }
    public String getMauSac() { return mauSac; }
    public int getSoLuong() { return soLuong; }
    public double getGiaGoc() { return giaGoc; }
    public String getTinhTrang() { return tinhTrang; }
    public String getViTri() { return viTri; }

    // Setters 
    public void setTenXe(String tenXe) { this.tenXe = tenXe; }
    public void setNamSanXuat(int namSanXuat) { this.namSanXuat = namSanXuat; }
    public void setHangSanXuat(String hangSanXuat) { this.hangSanXuat = hangSanXuat; }
    public void setMauSac(String mauSac) { this.mauSac = mauSac; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public void setGiaGoc(double giaGoc) { this.giaGoc = giaGoc; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    // Phương thức từ IKiemKe
    @Override
    public boolean kiemTraTonKho(int soLuongToiThieu) {
        return this.soLuong >= soLuongToiThieu;
    }

    @Override
    public void capNhatViTri(String viTriMoi) {
        this.viTri = viTriMoi;
    }

    // Phương thức từ IGiaBan
    @Override
    public double giamGia(double x) {
        double giaSauGiam = tinhGiaBan() * (1 - x / 100.0);
        return Math.max(0, giaSauGiam);
    }
    
    // Phương thức trừu tượng
    @Override
    public abstract double tinhGiaBan(); 

    // Override toString() để ghi file
    @Override
    public String toString() {
        return String.format("%s|%s|%d|%s|%s|%d|%.2f|%s|%s",
            maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri);
    }
}
