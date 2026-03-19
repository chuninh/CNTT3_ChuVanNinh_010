package ra.entity;

import java.util.Scanner;

public class Team {
    private String teamId;
    private String teamName;
    private int memberCount;
    private double averageweight;

    public Team() {}

    public Team(String teamId, String teamName, int memberCount, double averageweight) {
        this.teamId = teamId;
        this.teamName= teamName;
        this.memberCount = memberCount;
        this.averageweight = averageweight;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(int memberCount) {
        this.memberCount = memberCount;
    }

    public double getAverageweight() {
        return averageweight;
    }

    public void setAverageweight(double averageweight) {
        this.averageweight = averageweight;
    }


    public void inputData(Scanner sc) {

            System.out.print("Nhập mã đội (T001,T002...): ");
            this.teamId = sc.nextLine();

            do {
                System.out.print("Nhập tên lớp đội thi: ");
                this.teamName = sc.nextLine();
            } while (teamName.trim().isEmpty());

            do{
                System.out.print("Nhập số lượng thanh viên (>10): ");
                this.memberCount =Integer.parseInt(sc.nextLine());
            }while(memberCount<10);


            do {
                System.out.print("nhập cân nặng trung binh của thanh vien trong đội: ");
                this.averageweight = Double.parseDouble(sc.nextLine());
            } while (averageweight <= 0);

        }


    public void displayData() {
        System.out.printf("%-10s | %-20s | %-20s | %-10.2f\n", teamId,teamName,memberCount,averageweight);
    }
}
