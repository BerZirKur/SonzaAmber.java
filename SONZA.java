/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication3;
import java.util.Scanner;
/**
 *
 * @author Amber Sonza <ambersonza>
 */
public class JavaApplication3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create a Scanner object to read input from the console
        Scanner input = new Scanner(System.in);
        
        /*[Comment 1] You can initialize the String variable "name" at
        the start then follow what's on (Comment 3), or
        intialize it when reading an input check (Comment 4)*/
        String name;
        
        System.out.println("Hello! Welcome to the Student Information Form!");
        System.out.println("This is where you, a student of SMCBI, can introduce yourself in a simple form.\n");
        
        System.out.print("Let's start with your NAME→ ");                          // [Comment 2] Remember the difference between "println" and "print" and use them appropriately
        name = input.nextLine();                                        // [Comment 3] "name" is a variable and can be changed based on your preference 
        
        System.out.print("Alright, now for your AGE:→ ");
        int age = input.nextInt();
        input.nextLine();                                      // [Comment 4] "age" variable is initiated without using "int age;" in previous lines but they still work the same way
        
        System.out.print("Good! Next is your COURSE→ ");             
        String course = input.nextLine();
        
        System.out.print("Please enter your YEAR LEVEL→ ");
        int level = input.nextInt();
        input.nextLine();
        
        System.out.print("Quick question! What is your favorite QUOTE?→ ");
        String quote = input.nextLine();
        
        
        System.out.println("\nOkay! I have gathered everything, here is your Summary! ↓↓↓\n");
        
        System.out.println("Full name: " + name);                       // [Comment 6] The variable displayed here should be similar to the variable name used to enter the name. Check (Comment 3 or 4)
        System.out.println("Age: " + age + " years old");                // [Comment 7] This output shows the age the user inputs plus the phrase "years old" after the number.
        
        System.out.println("Course and Year Level: " + course + ", year " + level);
        
        System.out.println("Favorite Quote: " + quote);
        
        System.out.println("We are now done! Thank you for sharing and have a nice day!");
        
        //[NOTE FOR SIR AIDAN] Sorry if I missed anything here. As I'm writing this, it is almost the deadline so I'm just gonna have to submit it as it is and hope for the ever loving best.. and maybe cry myself to sleep or something! :D
    }
    
}
