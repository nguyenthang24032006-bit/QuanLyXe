
import java.util.ArrayList;
import java.io.*;
import java.util.Scanner;
import java.util.InputMismatchException;

public class QuanLyXe implements IQuanLyXe {
    private ArrayList<Xe> danhSach;
    private final String TEN_FILE = "danhSachXe.txt";

    public QuanLyXe() {
        this.danhSach = new ArrayList<>();
        docFile();
    }

    public void ghiFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEN_FILE))) {
            for (Xe xe : danhSach) {
                bw.write(xe.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Loi khi ghi file: " + e.getMessage());
        }
    }

    public void docFile() {
        danhSach.clear(); 
        try (BufferedReader br = new BufferedReader(new FileReader(TEN_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");

                try {
                    String maXe = parts[0];
                    String tenXe = parts[1];
                    int namSanXuat = Integer.parseInt(parts[2]);
                    String hangSanXuat = parts[3];
                    String mauSac = parts[4];
                    int soLuong = Integer.parseInt(parts[5]);
                    double giaGoc = Double.parseDouble(parts[6]);
                    String tinhTrang = parts[7];
                    String viTri = parts[8];
                    String loaiXe = parts[9]; 

                    Xe xeMoi = null;
                    switch (loaiXe) {
                        case "XeOto":
                            xeMoi = new XeOto(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri,
                                parts[10], parts[11], parts[12]);
                            break;
                        case "XeDien":
                            xeMoi = new XeDien(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri,
                                Double.parseDouble(parts[10]), parts[11], parts[12]);
                            break;
                        case "XeGanMay":
                            xeMoi = new XeGanMay(maXe, tenXe, namSanXuat, hangSanXuat, mauSac, soLuong, giaGoc, tinhTrang, viTri,
                                Integer.parseInt(parts[10]), parts[11], parts[12]);
                            break;
                    }
                    if (xeMoi != null) danhSach.add(xeMoi);
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.err.println("Loi dinh dang du lieu trong file: Dong: " + line);
                }
            }
            System.out.println("doc file thanh cong tai " + danhSach.size() + " xe.");
        } catch (FileNotFoundException e) {
            System.out.println(" File danhSachXe.txt khong ton tai. khoi tao danh sach rong.");
        } catch (IOException e) {
            System.err.println("Loi khi doc file: " + e.getMessage());
        }
    }


    private Xe timXeTheoMa(String maXe) {
        for (Xe xe : danhSach) {
            if (xe.getMaXe().equalsIgnoreCase(maXe)) return xe;
        }
        return null;
    }
    
    @Override
    public void themXe(Xe xe) {
        if (timXeTheoMa(xe.getMaXe()) == null) {
            danhSach.add(xe);
            System.out.println("Them Xe " + xe.getTenXe() + " thanh cong.");
            ghiFile(); 
        } else {
            System.err.println("Ma xe da ton tai. Them that bai.");
        }
    }

    @Override
    public void xoaXe(String maXe) {
        Xe xeCanXoa = timXeTheoMa(maXe);
        if (xeCanXoa != null) {
            danhSach.remove(xeCanXoa);
            System.out.println("Xoa xe co ma " + maXe + " thanh cong.");
            ghiFile(); 
        } else {
            System.err.println("khong tim thay xe co ma " + maXe + ".");
        }
    }
    @Override
    public void capNhatXe(String maXe, Xe xeMoi) {
        // Không triển khai
    } 
    @Override
public void timKiemXe(String maXe) {
    Xe xe = timXeTheoMa(maXe); // Sử dụng phương thức private đã định nghĩa trước đó

    if (xe != null) {
        System.out.println("\nDa tim thay xe:");
        
        // Hiển thị thông tin cơ bản
        System.out.printf("--- THONG TIN XE %s ---\n", maXe.toUpperCase());
        System.out.printf("| Ten Xe: %s\n", xe.getTenXe());
        System.out.printf("| Loai Xe: %s\n", xe.getClass().getSimpleName());
        System.out.printf("| Hang SX: %s (Nam: %d)\n", xe.getHangSanXuat(), xe.getNamSanXuat());
        System.out.printf("| Mau Sac: %s\n", xe.getMauSac());
        System.out.printf("| So Luong Ton: %d\n", xe.getSoLuong());
        System.out.printf("| Gia Goc: %,.0f VNĐ\n", xe.getGiaGoc());
        System.out.printf("| Gia Ban (Đa tinh phi/thue): **%,.0f** VNĐ\n", xe.tinhGiaBan());
        System.out.printf("| Vi tri: %s | Tinh Trang: %s\n", xe.getViTri(), xe.getTinhTrang());

       if (xe instanceof XeOto) {
            XeOto oTo = (XeOto) xe;//ép kiểu
            System.out.println("--- Thong tin khac cua oto ---");
            System.out.printf("| So cho ngoi: %s\n", oTo.getSoChoNgoi());
            System.out.printf("| Dung tich dong co: %s\n", oTo.getDungTichDongCo());
            System.out.printf("| Kieu dang xe: %s\n", oTo.getKieuDangXe());

        } else if (xe instanceof XeDien) {
            XeDien xeDien = (XeDien) xe; 
            System.out.println("--- Thong tin khac cua xe dien ---");
            System.out.printf("| Dung luong pin: %.2f KWh\n", xeDien.getDungLuongPin());
            System.out.printf("| Thoi gian sac: %s\n", xeDien.getThoiGianSac());
            System.out.printf("| Loai pin: %s\n", xeDien.getLoaiPin());

        } else if (xe instanceof XeGanMay) {
            XeGanMay xeGanMay = (XeGanMay) xe; 
            System.out.println("--- Thong tin khac cua xe gan may ---");
            System.out.printf("| Dung tich XL: %d cc\n", xeGanMay.getDungTichXL());
            System.out.printf("| Loai xe: %s\n", xeGanMay.getLoaiXe());
            System.out.printf("| Trong luong: %s\n", xeGanMay.getTrongLuong());
        }

    } else {
        System.err.println("Khong tim thay xe co ma " + maXe + " trong danh sach.");
    }
}
    @Override
    public ArrayList<Xe> hienThiDanhSach() {
        System.out.println("\n--- DANH SACH HIEN CO (" + danhSach.size() + " xe) ---");
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return danhSach;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            Xe xe = danhSach.get(i);
            System.out.printf("%d. [Ma: %s] | Ten: %s | Loai: %s | SL: %d | Gia Ban: **%,.0f** VNĐ\n", 
                i + 1, xe.getMaXe(), xe.getTenXe(), xe.getClass().getSimpleName(), xe.getSoLuong(), xe.tinhGiaBan());
        }
        return danhSach;
    }

    @Override
    public ArrayList<Xe> getDanhSach() {
        return this.danhSach;
    }

    public void capNhatThuocTinhXe(Scanner scanner) {
        System.out.print("Nhap ma xe can cap nhat: ");
        String maXe = scanner.nextLine();
        Xe xe = timXeTheoMa(maXe);

        if (xe == null) {
            System.err.println("Khong tim thay xe co ma" + maXe + ".");
            return;
        }

        System.out.println("--- Cap nhap Xe " + xe.getTenXe() + " (Ma: " + maXe + ") ---");
        System.out.println("1. Ten xe | 2. Mau sac | 3. So luong | 4. Gia goc");
        System.out.print("Chon thuoc tinh can cap nhat (1-4): ");
        
        try { // Bắt lỗi InputMismatchException trong cập nhật
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhap Ten Xe moi: ");
                    xe.setTenXe(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Nhap mau sac moi: ");
                    xe.setMauSac(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Nhap so luong moi (so nguyen): ");
                    xe.setSoLuong(scanner.nextInt());
                    scanner.nextLine();
                    break;
                case 4:
                    System.out.print("Nhap gia goc moi (so thuc): ");
                    xe.setGiaGoc(scanner.nextDouble());
                    scanner.nextLine();
                    break;
                default:
                    System.err.println("Lua chon khong hop le.");
            }
            ghiFile(); 
            System.out.println("cap nhat thanh cong");
        } catch (InputMismatchException e) {
            System.err.println("loi nhap lieu: vui long nhap dung kieu du lieu (so nguyen/thuc).");
            scanner.nextLine();
        }
    }
}
