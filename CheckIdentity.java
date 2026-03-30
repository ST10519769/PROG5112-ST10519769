package com.mycompany.checkidentity;
import java.util.Scanner;

public class CheckIdentity 
{
// Method to check Jack's identity
    public static boolean CheckIdentity(String name, String surname, int age) 
    {
       return name.equals("Jack")&& surname.equals("Khoza")&& age == 25;
    }
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        
        // Ask user for input
        System.out.print("Enter name: ");
        String name = input.nextLine();
        
        System.out.print("Enter surname: ");
        String surname = input.nextLine();
        
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        
        // Call method
        boolean result = CheckIdentity(name, surname, age);
        
        // Display result
        if (result)
        {
            System.out.println("It is Jack");
        }
        else
        {
            System.out.println("This is not Jack");
        }
            input.close();
        }  
    }    
      



    

    
    

