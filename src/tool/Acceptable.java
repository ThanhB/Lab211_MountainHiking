/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tool;

import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class Acceptable {

    public final String STU_ID_VALID = "^[CcDdHhSsQq][Ee]\\d{6}$";
    public final String NAME_VALID = "^.{2,20}$";
    public final String DOUBLE_VALID = "^[0-9]{1,13}(\\.[0-9]*)?$";
    public final String INTEGER_VALID = "\\d+";
    public final String PHONE_VALID = "^0\\d{9}$";
    public final String VIETTEL_VALID = "^0(86|96|97|98|39|38|37|36|35|34|33|32)\\d{7}$";
    public final String VNPT_VALID = "^0(81|82|83|84|85|88|91|94)\\d{7}$";
    public final String EMAIL_VALID = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

    
    public static boolean isVaild(String data, String pattern) {
        return data.matches(pattern);
    }
    

}
