package hr.main;

import hr.logging.ConsoleLogger;
import hr.persistence.EmployeeFileRepository;
import hr.persistence.EmployeeFileSerializer;
import hr.persistence.EmployeeRepository;
import hr.personnel.Employee;

import java.io.IOException;
import java.util.List;

public class SaveEmployeesMain {
    public static void main(String[] args) {
        // Grab employees
        var repository = new EmployeeRepository();
        var employees = repository.findAll();
        var employeeFileSerializer = new EmployeeFileSerializer();
        var c = new ConsoleLogger();
        var employeeFileRepository = new EmployeeFileRepository(employeeFileSerializer);
        // Save all
        for (Employee e : employees){
            try {
                employeeFileRepository.save(e);
                c.info("Saved employee " + e.toString());
            } catch (IOException exception) {
                c.error("ERROR: Could not save employee. ", exception);
                throw new RuntimeException(exception);
            }
        }
    }
}
