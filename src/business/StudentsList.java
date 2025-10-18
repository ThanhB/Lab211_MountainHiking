/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package business;

import java.io.BufferedReader;
import model.Mountain;
import model.Student;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import static java.util.Collections.list;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tool.Inputter;
import tool.Acceptable;

/**
 *
 * @author Admin
 */
public class StudentsList {

    private ArrayList<Student> listStudent = new ArrayList<>();
    private ArrayList<Mountain> listMountain = new ArrayList<>();
    private boolean isSaved = true;

    // Tải dữ liệu núi khi khởi tạo danh sách sinh viên
    public StudentsList() {
        loadMountainData();
        loadStudentFromFile();
    }

    // Nạp dữ liệu núi từ file MountainList.csv
    private void loadMountainData() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("src/file/MountainList.csv"));
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String mountainCode = parts[0].trim();
                    String mountain = parts[1].trim();
                    String province = parts[2].trim();
                    String description = parts[3].trim();
                    listMountain.add(new Mountain(mountainCode, mountain, province, description));
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error loading mountain data: " + e.getMessage());
        }
    }

    public void loadStudentFromFile() {
        // Xóa dữ liệu cũ trước khi nạp lại
        listStudent.clear();
        File filePath = new File("src/file/student.dat");
        if (filePath.exists()) {
            try {
                FileReader fr = new FileReader(filePath);
                BufferedReader br = new BufferedReader(fr);
                String line = "";
                while ((line = br.readLine()) != null) {
                    String student[] = line.split(",");
                    if (student.length == 6) {
                        String id = student[0].trim();
                        String name = student[1].trim();
                        String phone = student[2].trim();
                        String email = student[3].trim();
                        String mountainCode = student[4].trim();
                        double tutionFee = Double.parseDouble(student[5].trim());

                        listStudent.add(new Student(id, name, phone, email, mountainCode, tutionFee));
                    }
                }
                br.close();
                fr.close();
            } catch (Exception e) {
                System.out.println("Cannot read line data. Please check it.");
            }
        } else {
            System.out.println("No data file found!");
        }
    }

    // Kiểm tra mã núi có tồn tại không
    private boolean isValidMountainCode(String code) {
        for (Mountain mountain : listMountain) {
            if (mountain.getMountainCode().equals(code.trim())) {
                return true;
            }
        }
        return false;
    }

    /// Đăng ký sinh viên mới
    public void registerStudent() {
        System.out.println("=== STUDENT REGISTRATION ===");
        String id;
        boolean idExists;
        do {
            id = Inputter.inputAndLoop("Enter student ID: ", new Acceptable().STU_ID_VALID);

            // Kiểm tra trùng ID
            idExists = false;
            for (Student s : listStudent) {
                if (s.getId().equalsIgnoreCase(id)) {
                    System.out.println("ID already exists! Please enter a different ID.");
                    idExists = true;
                    break;
                }
            }
        } while (idExists);

        String name = Inputter.inputAndLoop("Enter name: ", new Acceptable().NAME_VALID);
        String phone = Inputter.inputAndLoop("Enter phone (VNPT/Viettel will get 35% discount): ",
                new Acceptable().PHONE_VALID);
        String email = Inputter.inputAndLoop("Enter email: ", new Acceptable().EMAIL_VALID);

        
        double tutionFee = 6_000_000;
        if (Acceptable.isVaild(phone, new Acceptable().VNPT_VALID)
                || Acceptable.isVaild(phone, new Acceptable().VIETTEL_VALID)) {
            tutionFee *= 0.65; // 35% discount
        }

        listStudent.add(new Student(id, name, phone, email, mountainCode, tutionFee));
        isSaved = false;
        System.out.println("Added successfully!");
    }

    // Cập nhật thông tin sinh viên đã đăng ký
    public void updateRegister() {
        if (listStudent.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }

        System.out.println("=== UPDATE STUDENT REGISTRATION ===");
        String id = Inputter.getString("Enter student ID to update: ");

        // Tìm kiếm sinh viên theo ID
        Student foundStudent = searchById(id);
        if (foundStudent == null) {
            System.out.println("Student with ID " + id + " not found!");
            return;
        }

        // Hiển thị thông tin hiện tại
        System.out.println("Current information:");
        System.out.println(foundStudent);

        // Cập nhật thông tin
        System.out.println("\nEnter new information (press Enter to keep current value):");

        // Cập nhật tên, điện thoại, email
        foundStudent.setName(Inputter.inputOptional("Enter name", new Acceptable().NAME_VALID, foundStudent.getName()));
        foundStudent
                .setPhone(Inputter.inputOptional("Enter phone", new Acceptable().PHONE_VALID, foundStudent.getPhone()));
        foundStudent
                .setEmail(Inputter.inputOptional("Enter email", new Acceptable().EMAIL_VALID, foundStudent.getEmail()));

        // cập nhật mountain code
        String newMCode = Inputter
                .getString("Enter mountain code (Enter to keep '" + foundStudent.getMountainCode() + "'): ").trim();
        if (!newMCode.isEmpty()) {
            if (isValidMountainCode(newMCode)) {
                foundStudent.setMountainCode(newMCode);
            } else {
                System.out.println("Invalid mountain code. Keeping old value: " + foundStudent.getMountainCode());
            }
        }

        // Tính tuition fee
        double tutionFee = 6_000_000;
        if (Acceptable.isVaild(foundStudent.getPhone(), new Acceptable().VNPT_VALID)
                || Acceptable.isVaild(foundStudent.getPhone(), new Acceptable().VIETTEL_VALID)) {
            tutionFee *= 0.65; // 35% discount
        }
        foundStudent.setTutionFee(tutionFee);

        isSaved = false;
        System.out.println("\nStudent information updated successfully!");
    }

    // Hiển thị thông tin sinh viên chi tiết
    public void showStudentDetails(Student s) {
        System.out.println("--------------------------------------------------");
        System.out.println("Student Details:");
        System.out.println("--------------------------------------------------");
        System.out.println("Student ID : " + s.getId());
        System.out.println("Name       : " + s.getName());
        System.out.println("Phone      : " + s.getPhone());
        System.out.println("Mountain   : " + s.getMountainCode());
        System.out.printf("Fee        : %,d%n", (long) s.getTutionFee());
        System.out.println("--------------------------------------------------");
    }

    // Hiển thị danh sách sinh viên đã đăng ký
    public void displayRegisterList() {
        if (listStudent.isEmpty()) {
            System.out.println("No students have registerd yet.");
            return;
        }

        System.out.println("Registered Students:");
        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("%-10s | %-12s | %-10s | %-9s | %-10s%n",
                "Student ID", "Name", "Phone", "Mountain Code", "Fee");
        System.out.println("----------------------------------------------------------------------------");

        for (Student s : listStudent) {
            System.out.printf("%-10s | %-12s | %-10s | %-9s | %10s%n",
                    s.getId(), s.getName(), s.getPhone(),
                    s.getMountainCode(), s.getTutionFee());
        }

        System.out.println("----------------------------------------------------------------------------");
    }

    // Xóa đăng ký của sinh viên
    public void deleteRegister() {
        if (listStudent.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }

        String id = Inputter.getString("Enter student ID to delete: ");
        Iterator<Student> it = listStudent.iterator();

        while (it.hasNext()) {
            Student s = it.next();
            if (s.getId().equalsIgnoreCase(id)) {
                showStudentDetails(s);

                String confirm = Inputter.getString("Delete? (Y/N): ");
                if (confirm.equalsIgnoreCase("Y")) {
                    it.remove();
                    isSaved = false;
                    System.out.println("The registration has been successfully deleted!");
                } else {
                    System.out.println("Canceled.");
                }
                return;
            }
        }
        System.out.println("This student has not registered yet!");
    }

    // Tìm kiếm sinh viên theo tên
    public void SearchParticipaintbyName() {
        if (listStudent.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }

        String keyword = Inputter.getString("Enter name to search: ").trim().toLowerCase();

        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty!");
            return;
        }

        ArrayList<Student> results = new ArrayList<>();
        for (Student s : listStudent) {
            if (s.getName().toLowerCase().contains(keyword)) {
                results.add(s);
            }
        }

        if (results.isEmpty()) {
            System.out.println("No one matches the search criteria!");
        } else {
            System.out.println("----------------------------------------------------------------------------");
            System.out.printf("%-10s | %-12s | %-12s | %-10s | %-10s%n",
                    "Student ID", "Name", "Phone", "Mountain Code", "Fee");
            System.out.println("----------------------------------------------------------------------------");

            for (Student s : results) {
                System.out.printf("%-10s | %-12s | %-12s | %-10s | %,10.0f%n",
                        s.getId(), s.getName(), s.getPhone(),
                        s.getMountainCode(), s.getTutionFee());
            }

            System.out.println("----------------------------------------------------------------------------");
        }
    }

    public void FilterbyCampus() {
        if (listStudent.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }

        String campus = Inputter.getString("Enter campus code [SE/HE/DE/QE/CE]: ").trim().toUpperCase();

        // Map địa điểm theo mã campus
        String location;
        switch (campus) {
            case "CE":
                location = "Cần Thơ";
                break;
            case "DE":
                location = "Đà Nẵng";
                break;
            case "HE":
                location = "Hà Nội";
                break;
            case "SE":
                location = "Hồ Chí Minh";
                break;
            case "QE":
                location = "Quy Nhơn";
                break;
            default:
                System.out.println("Invalid campus code!");
                return;
        }

        // lọc students theo theo id
        ArrayList<Student> results = new ArrayList<>();
        for (Student s : listStudent) {
            if (s.getId().toUpperCase().startsWith(campus)) {
                results.add(s);
            }
        }
        if (results.isEmpty()) {
            System.out.println("No students have registered under this campus.");
        } else {
            System.out.println("Registered Students Under " + location + " Campus (" + campus + "):");
            System.out.println("-------------------------------------------------------------");
            System.out.printf("%-10s | %-12s | %-10s | %-8s | %-10s%n",
                    "Student ID", "Name", "Phone", "Mountain", "Fee");
            System.out.println("-------------------------------------------------------------");
            for (Student s : results) {
                System.out.printf("%-10s | %-12s | %-10s | %-8s | %,10.0f%n",
                        s.getId(), s.getName(), s.getPhone(),
                        s.getMountainCode(), s.getTutionFee());
            }
            System.out.println("-------------------------------------------------------------");
        }
    }

    public void Statistic() {
        if (listStudent.isEmpty()) {
            System.out.println("No registration data available!");
            return;
        }

        // map code -> count & total
        Map<String, Integer> count = new HashMap<>();
        Map<String, Double> total = new HashMap<>();

        for (Student s : listStudent) {
            String code = s.getMountainCode();
            count.put(code, count.getOrDefault(code, 0) + 1);
            total.put(code, total.getOrDefault(code, 0.0) + s.getTutionFee());
        }

        System.out.println("Statistics of Registration by Mountain Peak:");
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-25s | %-22s | %-12s%n",
                "Moutain Name", "Number of Participants", "Total Cost");
        System.out.println("-----------------------------------------------------------------");

        for (String code : count.keySet()) {
            String mountainName = getMountainName(code);
            System.out.printf("%-25s | %-22d | %,12.0f%n",
                    mountainName, count.get(code), total.get(code));
        }
        System.out.println("-----------------------------------------------------------------");
    }

    public void saveDataToFile() {
        try {
            FileWriter fw = new FileWriter("src/file/student.dat");
            BufferedWriter bw = new BufferedWriter(fw);
            for (Student s : listStudent) {
                bw.write(s.getId() + "," + s.getName() + "," + s.getPhone() + ","
                        + s.getEmail() + "," + s.getMountainCode() + "," + s.getTutionFee());
                bw.newLine();
            }
            System.out.println("Registration data has been successfully saved to `student.dat`");
            isSaved = true;
            bw.close();
            fw.close();
        } catch (Exception e) {
            System.out.println("Cannot save data.Please check it.");
        }
    }

    public boolean isSaved() {
        return isSaved;
    }

    // tìm student theo id
    private Student searchById(String id) {
        for (Student s : listStudent) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    // tìm tên núi theo code
    private String getMountainName(String code) {
        for (Mountain m : listMountain) {
            if (m.getMountainCode().equalsIgnoreCase(code)) {
                return m.getMountain();
            }
        }
        return code;
    }

}
