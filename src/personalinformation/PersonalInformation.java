/*Contributor 19/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package personalinformation;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class PersonalInformation {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String name = JOptionPane.showInputDialog("Input your name");
        String surname= JOptionPane.showInputDialog("Input your surname");
        String idnum = JOptionPane.showInputDialog("Input your id number");;
        name = name.substring(0,1);
        String idnum2 = idnum.substring(0,2);
        int idnum4 = Integer.parseInt(idnum2);
         if (idnum4 >= 0) {
            idnum4 = 2000+idnum4;//2000 + 05 = 2005
        } else {
             idnum4 = 1900+idnum4;
        }
        int idnum3 = Integer.parseInt(idnum2);
        if (idnum3 >= 0) {
            idnum3 = 2000+idnum3;//2000 + 05 = 2005
        } else {
             idnum3 = 1900+idnum3;
        }
        idnum3 = 2021-idnum3;
        System.out.println(name+" " + surname +" "+ idnum4 +" " + idnum3);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
