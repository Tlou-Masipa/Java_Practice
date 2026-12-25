//import JOptionPane from the swing Library to create a GUI pop-Up dialog box 
import java.time.*;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
public class UserInfoDialog
{
    public static void main(String[] args)
    {
        String results,areaCode,phoneNumber;
        LocalDateTime time1 = LocalDateTime.now();
        

        /*create do while for checking if the user still wants to continue*/
        do
        {
            /*create text boxes for each input*/
            JTextField nameField = new JTextField();
            JTextField areaCodeField = new JTextField();
            JTextField phoneNumberField = new JTextField();
            /*group the text boxes together in an array to display them in a single dialog box*/
            
            Object[] message = 
            {
                "Provide your name :", nameField,
                "Provide your area code [4 digits]: ", areaCodeField,
                "Provide your phone number [10 digits]: ", phoneNumberField
            };
            
            /*Show all input fields in a single dialog box and store the user's input in the corresponding variables*/
            int option = JOptionPane.showConfirmDialog(
                null, 
                message, 
                "User Information", 
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
                );
            
            LocalDateTime time2 = LocalDateTime.now();
            long timeDifference = Duration.between(time1, time2).getSeconds();
                
            /*Only show if the user pressed OK*/
            if (option == JOptionPane.OK_OPTION) {
                results = nameField.getText();
                areaCode = areaCodeField.getText();
                /*validate the phone number input to ensure it is a valid number for South african area Codes*/
                if(areaCode.length() != 4 || !areaCode.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Invalid area code. Please enter a 4-digit number.", "Error", JOptionPane.ERROR_MESSAGE);
                    continue; // Skip to the next iteration of the loop
                }
                phoneNumber = phoneNumberField.getText();
                if(phoneNumber.length() != 10 || !phoneNumber.matches("\\d+")) {
                    JOptionPane.showMessageDialog(null, "Invalid phone number. Please enter a 10-digit number.", "Error", JOptionPane.ERROR_MESSAGE);
                    continue; // Skip to the next iteration of the loop
                }
                /*opens a pop up box displaying a message with the user's name*/
                JOptionPane.showMessageDialog(
                    null,
                    "Name: " + results + "\n"+
                    "Area Code: " + areaCode + "\n"+
                    "Phone Number: " + phoneNumber + "\n"+
                    "Time took to fill the form: " + timeDifference + " seconds\n",
                    "User Information",
                    JOptionPane.INFORMATION_MESSAGE
                    );
            }
            /*Asks the user if they want to enter another user's information and continues the loop if they select 'Yes'*/
        }while (JOptionPane.showConfirmDialog(null, "Do you want to enter another user's information?", "Continue?", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION);
    }
}