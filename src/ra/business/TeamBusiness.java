package ra.business;

import ra.entity.Team;

import java.util.*;
import java.util.stream.Collectors;

public class TeamBusiness {
    private static TeamBusiness instance;
    private List<Team> teamList;

    private TeamBusiness() {
        teamList = new ArrayList<>();
    }

    public static TeamBusiness getInstance() {
        if (instance == null) {
            instance = new TeamBusiness();
        }
        return instance;
    }

    public void displayList() {
        if (teamList.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-10s | %-20s | %-10s | %-10s\n",
                "ID", "Name", "Members", "Weight");
        teamList.forEach(Team::displayData);
    }

    public void addTeam(Team team) {

        boolean exists = teamList.stream()
                .anyMatch(t -> t.getTeamId().equalsIgnoreCase(team.getTeamId()));

        if (exists) {
            System.out.println("Trùng teamId!");
            return;
        }
        teamList.add(team);
        System.out.println("Thêm thành công!");
    }

    public void updateTeam(String id, Scanner sc) {
        Optional<Team> opt = teamList.stream()
                .filter(t -> t.getTeamId().equalsIgnoreCase(id))
                .findFirst();

        if (opt.isPresent()) {
            System.out.println("Nhập lại thông tin:");
            opt.get().inputData(sc);
        } else {
            System.out.println("mã đội thi ko tồn tại trong hệ thống");
        }
    }

    public void deleteTeam(String id) {
        int before = teamList.size();

        teamList.removeIf(t -> t.getTeamId().equalsIgnoreCase(id));

        if (teamList.size() == before) {
            System.out.println("mã đội thi ko tồn tại trong hệ thống");
        } else {
            System.out.println("Xóa thành công!");
        }
    }

    public void searchByName(String name) {
        List<Team> result = teamList.stream()
                .filter(t -> t.getTeamName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy!");
        } else {
            result.forEach(Team::displayData);
            System.out.println("Tổng: " + result.size());
        }
    }

    public void sortByWeightDesc() {
        teamList = teamList.stream()
                .sorted((a, b) -> Double.compare(b.getAverageweight(), a.getAverageweight()))
                .collect(Collectors.toList());

        System.out.println("Đã sắp xếp!");
        displayList();
    }



}