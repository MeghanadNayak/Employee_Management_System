package repository;


import models.Employee;

public interface EmployeeRepository {
    Employee addEmployee(Employee employee);
    Employee getEmployeeById(long id);
    Employee[] getAllEmployee();
    boolean deletEmployee(long id);
    Employee updateEmployee(long id,int newSalary);
    Employee updateEmployeeContact(long id,String newContact);
}
