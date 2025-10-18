/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dispatcher;

import business.Menu;
import business.StudentsList;
import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Main {

    public static void main(String[] args) {
        Menu menu = new Menu("\"\\n===== MOUNTAIN HIKING CHALLENGE REGISTRATION SYSTEM =====");
        menu.addNewOption("1. New Registration");
        menu.addNewOption("2. Update Registration Information");
        menu.addNewOption("3. Display Registered List");
        menu.addNewOption("4. Delete Registration Information");
        menu.addNewOption("5. Search Participants by Name");
        menu.addNewOption("6. Filter Data by Campus");
        menu.addNewOption("7. Statistics of Registration Numbers by Location");
        menu.addNewOption("8. Save Data to File");
        menu.addNewOption("9. Exit the Program");
        Scanner sc = new Scanner(System.in);
        StudentsList studentList = new StudentsList();

        int choice;
        do {
            menu.printMenu();
            choice = menu.getChoice();
            switch (choice) {
                case 1:
                    studentList.registerStudent();
                    break;
                case 2:
                    studentList.updateRegister();
                    break;
                case 3:
                    studentList.displayRegisterList();
                    break;
                case 4:
                    studentList.deleteRegister();
                    break;
                case 5:
                    studentList.SearchParticipaintbyName();
                    break;
                case 6:
                    studentList.FilterbyCampus();
                    break;
                case 7:
                    studentList.Statistic();
                    break;
                case 8:
                    studentList.saveDataToFile();
                    break;
                case 9:
                    if (!studentList.isSaved()) {
                        System.out.print("You have unsaved changes. Save before exit? (Y/N): ");
                        String ans = sc.nextLine();
                        if (ans.equalsIgnoreCase("Y")) {
                            studentList.saveDataToFile();
                        }
                    }
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 9);
    }
}
