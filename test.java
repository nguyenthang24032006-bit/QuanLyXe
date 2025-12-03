import java.util.Scanner;
import java.util.InputMismatchException;
    public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuanLyXe quanLy = new QuanLyXe();
        int luaChon = -1;

        do {
            System.out.println("\n=====================================");
            System.out.println("--- HE THONG QUAN LY XE ---");
            System.out.println("1. Nhap xe moi");
            System.out.println("2. Xuat danh sach xe");
            System.out.println("3. Cap nhat thong tin xe");
            System.out.println("4. Xoa xe theo ma");
            System.out.println("5. Tim kiem theo ma");
            System.out.println("6. Ghi du lieu ra file (Luu)"); 
            System.out.println("7. doc du lieu tu file (Tai lai)"); 
            System.out.println("0. Thoat va luu du lieu");
            System.out.println("=====================================");
            System.out.print(">>> Nhap lua chon cua ban: ");
            
            try { 
                luaChon = scanner.nextInt();
                scanner.nextLine(); 

                switch (luaChon) {
                    case 1:
                        nhapXeMoi(scanner, quanLy);
                        break;
                    case 2:
                        quanLy.hienThiDanhSach();
                        break;
                    case 3:
                        quanLy.capNhatThuocTinhXe(scanner);
                        break;
                    case 4:
                        System.out.print("Nhap ma xe can xoa: ");
                        String maXoa = scanner.nextLine();
                        quanLy.xoaXe(maXoa);
                        break;
                    case 5:
                        System.out.print("Nhap ma xe can tim: ");
                        String maTim = scanner.nextLine();
                        quanLy.timKiemXe(maTim);
                        break;
                    case 6:
                        System.out.println("He thong dang luu du lieu ra file");
                        quanLy.ghiFile();
                        break;
                    case 7:
                        System.out.println("He thong dang doc lai tu file. Du lieu hien tai co the bi ghi de.");
                        quanLy.docFile();
                        break;
                    case 0:
                        System.out.println("Dang luu du lieu va thoat chuong trinh");
                        quanLy.ghiFile(); 
                        break;
                    default:
                        System.err.println("lua chon khong hop le.Vui long thu lai");
                }
            } catch (InputMismatchException e) {
                System.err.println("Loi nhap lieu: Vui long nhap 1 so cho lua chon.");
                scanner.nextLine();
                luaChon = -1;
            }
        } while (luaChon != 0);
        
        scanner.close();
    }

    private static void nhapXeMoi(Scanner scanner, QuanLyXe quanLy) {
        System.out.println("--- Chon loai xe can nhap ---");
        System.out.println("1. O to | 2. Xe dien | 3. Xe gan may");
        System.out.print(">>> Lua chon: ");

        try { 
            int loaiXe = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Nhap ma xe: ");
            String maXe = scanner.nextLine();
            System.out.print("Nhap ten xe: ");
            String tenXe = scanner.nextLine();
            System.out.print("Nhap hang SX: ");
            String hangSanXuat = scanner.nextLine();
            System.out.print("Nhap mau sac: ");
            String mauSac = scanner.nextLine();
            
            System.out.print("Nhap nam san xuat : ");
            int namSanXuat = scanner.nextInt();
            System.out.print("Nhap so luong: ");
            int soLuong = scanner.nextInt();
            System.out.print("Nhap gia goc: ");
            double giaGoc = scanner.nextDouble();
            scanner.nextLine(); 
            
            System.out.print("Nhap Tinh trang: ");
            String tinhTrang = scanner.nextLine();
            System.out.print("Nhap Vi tri kho: ");
            String viTri = scanner.nextLine();

            Xe xeMoi = null;

            switch (loaiXe) {
                case 1: // Ô tô
                    System.out.print("So cho ngoi: ");
                    String soCho = scanner.nextLine();
                    System.out.print("Dung tich dong co: ");
                    String dtdc = scanner.nextLine();
                    System.out.print("Kieu dang xe: ");
                    String kieuDang = scanner.nextLine();
                    xeMoi = new XeOto(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri, soCho, dtdc, kieuDang);
                    break;
                case 2: // Xe điện
                    System.out.print("Dung luong pin: ");
                    double dungLuongPin = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Thoi gian sac: ");
                    String tgSac = scanner.nextLine();
                    System.out.print("Loai Pin: ");
                    String loaiPin = scanner.nextLine();
                    xeMoi = new XeDien(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri, dungLuongPin, tgSac, loaiPin);
                    break;
                case 3: // Xe gắn máy
                    System.out.print("dung tich xi lanh: ");
                    int dtXL = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Loai (Tay ga/Con tay/So): ");
                    String loaiXeGM = scanner.nextLine();
                    System.out.print("Trong luong: ");
                    String trongLuong = scanner.nextLine();
                    xeMoi = new XeGanMay(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri, dtXL, loaiXeGM, trongLuong);
                    break;
                default:
                    System.err.println("Lua chon them xe khong hop le. Thao tac them xe bi huy.");
            }

            if (xeMoi != null) {
                quanLy.themXe(xeMoi);
            }
        } catch (InputMismatchException e) {
            System.err.println("Loi nhap lieu.");
            scanner.nextLine(); 
        }
    }
}
