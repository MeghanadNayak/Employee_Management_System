package controller;

import models.Employee;
import service.EmployeeService;
import util.EmployeeNotFoundException;
import util.EmployeeOutofBound;
import view.AppView;

import java.util.InputMismatchException;
import java.util.Scanner;

import static view.AppView.adminMenu;
import static view.AppView.userMenu;

public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    public void run(){
        Scanner scan = new Scanner(System.in);

        while(true){
            AppView.displayMainMenu();
            int choice =scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1:

                    adminMenu(scan);
                    break;
                case 2: userMenu(scan);
                break;
                case 3:
                    System.out.println("Exiting System ! godbay");
                    //return;
                    scan.close();
                    return;
                default:
                    System.out.println("Invalid choice please try again");
            }
        }

    }

    private void adminMenu(Scanner scan) {
        while (true) {

            AppView.adminMenu();
            int choice = scan.nextInt();
            switch(choice){
                case 1:
                    try {
                        System.out.println("Enter employee id :");
                        long id = scan.nextInt();
                        scan.nextLine();
                        System.out.println("Enter employee name :");
                        String name = scan.nextLine();
                        System.out.println("Enter employee department :");
                        String department = scan.nextLine();
                        System.out.println("Enter employee Designation :");
                        String designation = scan.nextLine();
                        System.out.println("Enter employee salary :");
                        int salary = scan.nextInt();
                        scan.nextLine();
                        System.out.println("Enter employee contact no :");
                        String contact = scan.nextLine();
                        Employee addEmployee = employeeService.addEmployee(new Employee(id, name, department, designation, salary, contact));
                        System.out.println("Employee added Successfully " + addEmployee);
                    }catch (InputMismatchException e){
                        System.out.println("please valid input");
                        scan.nextLine();
                    }
                    break;
                case 2:
                    Employee[] employees = employeeService.getAllEmployee();
                    for(Employee employee:employees){
                        System.out.println(employee);
                    }
                    break;
                case 3:
                    try {
                        try {
                            System.out.println("Enter id to update :");
                            long empid = scan.nextInt();
                            scan.nextLine();
                            System.out.println("enter newSalary :");
                            int newSalary = scan.nextInt();
                            scan.nextLine();
                            Employee emp = employeeService.updateEmployee(empid, newSalary);
                            System.out.println("Employee salary updated successfully");
                        }catch(EmployeeOutofBound e){
                            System.out.println("This id is not exit Please enter the valid employee Id");
                        }
                    }catch (InputMismatchException e){
                        System.out.println("invalid input please try corect input");
                        scan.nextLine();
                    }

                    break;
                case 4:
                    try {
                        try {
                            System.out.println("Enter employee id to delete :");
                            long employeeId = scan.nextInt();
                            scan.nextLine();
                            boolean Employee = employeeService.deletEmployee(employeeId);
                            System.out.println("Employee deleted successfully");
                        }catch (EmployeeNotFoundException e){
                            System.out.println("Wrong id  this id dose not exit ! please enter correct id");
                        }
                    }catch (InputMismatchException e){
                        System.out.println("please valid input");
                        scan.nextLine();
                    }
                    break;
                case 5:
                    System.out.println("Logging out for the system ! goodby");
                    return;
                default:
                    System.out.println("Invalid your choice please try again");
            }
        }
    }

    private void userMenu(Scanner scan) {
        while(true){
            AppView.userMenu();
            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice){
                case 1:
                    try {
                        System.out.println("enter your id : ");
                        long id = scan.nextInt();
                        scan.nextLine();
                        System.out.println(employeeService.getEmployeeById(id));
                    }catch(EmployeeNotFoundException e){
                        System.out.println("This id is not exit Please enter correct User id");
                    }
                    break;
                case 2:
                    try {
                        try {
                            System.out.println("Enter id to update :");
                            long empId = scan.nextInt();
                            scan.nextLine();
                            System.out.println("enter newContact :");
                            String newContact = scan.nextLine();
                            Employee emp = employeeService.updateEmployeeContact(empId, newContact);
                            System.out.println("Employee Contact updated successfully");
                        }catch (EmployeeOutofBound e){
                            System.out.println("please enter correct id to update contact no ");
                        }
                    }catch (InputMismatchException e){
                        System.out.println("please valid input");
                        scan.nextLine();
                    }
                    break;
                case 3:
                    System.out.println("Logging out for the system ");
                    return;
                default: System.out.println("Invalid your choice please try again");
            }
        }
    }
}
