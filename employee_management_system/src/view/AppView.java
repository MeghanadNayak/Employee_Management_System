package view;

import java.util.Scanner;

public class AppView {
   public static void  displayMainMenu(){
       System.out.println("==== Employee Mnagement System ====");
       System.out.println("1. admin login");
       System.out.println("2. user login");
       System.out.println("3. Exit ");
       System.out.println("enter your choice ");
    }
    public static void adminMenu(){
        System.out.println("==== well com admin Menu ====");
        System.out.println("1.add Employee");
        System.out.println("2. view employee");
        System.out.println("3. update employee");
        System.out.println("4. delete employee");
        System.out.println("5. Logout ");
        System.out.println("enter your choice");
    }
    public static void userMenu(){
        System.out.println("==== well com user Menu ====");
        System.out.println("1.view on pofile");
        System.out.println("2.update Contact");
        System.out.println("3.Logout");
        System.out.println("enter your choice");
    }
}
