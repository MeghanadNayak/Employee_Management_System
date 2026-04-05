package service;

import models.Employee;
import repository.EmployeeRepository;
import repository.EmployeeRepositoryImpl;
import util.EmployeeListReached;
import util.EmployeeNotFoundException;
//1
//import util.EmployeeNotFoundExecption;
import util.EmployeeOutofBound;

public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee addEmployee(Employee employee) {
        Employee addEmployee = employeeRepository.addEmployee(employee);
        if (employee == null) {
            throw new EmployeeListReached("Employee count excided");
        }
        return addEmployee;
    }

    @Override
    public Employee getEmployeeById(long id) {
        Employee foundEmployee = employeeRepository.getEmployeeById(id);
        if (foundEmployee == null) {
            throw new EmployeeNotFoundException("Employee not found " + foundEmployee);
        }
        return foundEmployee;
    }

    @Override
    public Employee[] getAllEmployee() {
        return employeeRepository.getAllEmployee();
    }

    @Override
    public boolean deletEmployee(long id) {
            boolean isDeleted = employeeRepository.deletEmployee(id);
            if (isDeleted == false) {
                throw new EmployeeNotFoundException("invalid Employee id " + id);
            }
        return isDeleted;
    }


    @Override
    public Employee updateEmployee(long id, int newSalary) {

        Employee updateEmployee = employeeRepository.updateEmployee(id, newSalary);
        if (updateEmployee == null) {
            throw new EmployeeOutofBound("not valid Employee salary");


        }
        return updateEmployee;
    }


    @Override
    public Employee updateEmployeeContact(long id, String newContact) {
        Employee updateEmployee = employeeRepository.updateEmployeeContact(id ,newContact);
        if(updateEmployee == null){
            throw new EmployeeOutofBound("not valid Employee contact no");

        }
        return updateEmployee;
    }
}
