/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package business;

import java.util.ArrayList;
import tool.Inputter;

/**
 *
 * @author Admin
 */
public class Menu extends ArrayList<String> {

    private String title;

    public Menu(String title) {
        this.title = title;
    }

    public void addNewOption(String newOption) {
        this.add(newOption);
    }

    public void printMenu() {
        System.out.println("Welcome To " + title + "/n");
        for (int i = 0; i < this.size(); i++) {
            System.out.println(this.get(i));
        }
    }
    
    public int getChoice() {
    String inputMsg= "Choose [[1.." + this.size() + "]; ";
    return Inputter.getIntInRange(inputMsg, "Wrong.Input again!", 1, this.size());
    }
}
