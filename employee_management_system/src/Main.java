import controller.EmployeeController;
import repository.EmployeeRepository;
import repository.EmployeeRepositoryImpl;
import service.EmployeeService;
import service.EmployeeServiceImpl;

public class Main {
    public static void main(String[] args) {

        EmployeeRepository employeeRepository = new EmployeeRepositoryImpl(10);
        EmployeeService EmployeeService = new EmployeeServiceImpl(employeeRepository);
        EmployeeController employeeController= new EmployeeController(EmployeeService);


        employeeController.run();

    }
}