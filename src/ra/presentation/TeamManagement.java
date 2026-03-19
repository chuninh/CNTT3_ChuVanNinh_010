
package ra.presentation;

import ra.business.TeamBusiness;
import ra.entity.Team;

import java.util.Scanner;

public class TeamManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TeamBusiness service = TeamBusiness.getInstance();

        while (true) {
            System.out.println("\n===== QUẢN LÝ ĐỘI =====");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm đội");
            System.out.println("3. Cập nhật thông tin đội ");
            System.out.println("4. Xóa theo ma đội");
            System.out.println("5. Tìm theo tên đội ");
            System.out.println("6. Sắp xếp giảm dầm theo cân nặng trung bình");
            System.out.println("7. Thoát");

            System.out.print("Chọn: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    service.displayList();
                    break;

                case 2:
                    Team t = new Team();
                    t.inputData(sc);
                    service.addTeam(t);
                    break;

                case 3:
                    System.out.print("Nhập ID: ");
                    service.updateTeam(sc.nextLine(), sc);
                    break;

                case 4:
                    System.out.print("Nhập ID: ");
                    service.deleteTeam(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Nhập tên đội : ");
                    service.searchByName(sc.nextLine());
                    break;

                case 6:
                    service.sortByWeightDesc();
                    break;

                case 7:
                    System.out.println("Thoát!");
                    return;

                default:
                    System.out.println("Sai lựa chọn!");
            }
        }
    }
}