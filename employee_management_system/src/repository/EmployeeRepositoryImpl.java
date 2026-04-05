package repository;

import com.sun.source.tree.CompilationUnitTree;
import models.Employee;

import java.util.Arrays;

public class EmployeeRepositoryImpl implements EmployeeRepository{
    private Employee[] employeedb;
    private int employeeCount;

    public EmployeeRepositoryImpl(int employeeCount) {
        this.employeedb =new Employee[employeeCount];
        this.employeeCount=0;
    }

    @Override
    public Employee addEmployee(Employee employee) {
        if(employeeCount>employeedb.length)return null;
        else employeedb[employeeCount++]=employee;
        return employee;

    }

    @Override
    public Employee getEmployeeById(long id) {
        Employee foundEmployee = null;
        for(int i=0;i<=employeeCount;i++){
            if(employeedb[i].getId()==id){
                foundEmployee=employeedb[i];
            }
            break;
        }
        return foundEmployee;
    }

    @Override
    public Employee[] getAllEmployee() {
      return Arrays.copyOf(employeedb,employeeCount);
    }

    @Override
    public boolean deletEmployee(long id) {
      boolean foundEmployee = false;
      for(int i=0;i<employeeCount;i++){
          if(employeedb[i].getId() == id){
              for(int j =i;j<employeeCount;j++){
                  employeedb[j]=employeedb[j+1];
              }
              employeedb[employeeCount --]=null;
              foundEmployee = true;
          }
      }
      return foundEmployee;
    }

    @Override
    public Employee updateEmployee(long id, int newSalary) {
         Employee foundEmployee = getEmployeeById(id);
         if(foundEmployee !=null){
             foundEmployee.setSalary(newSalary);
         }
         return foundEmployee;
    }

    @Override
    public Employee updateEmployeeContact(long id, String newContact) {
        Employee foundEmployee = getEmployeeById(id);
        if(foundEmployee !=null){
            foundEmployee.setContact(newContact);
        }
        return foundEmployee;
    }
}
