package hr.persistence;


import hr.logging.ConsoleLogger;
import hr.personnel.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class EmployeeFileRepository {
    private final EmployeeFileSerializer employeeFileSerializer;

    public EmployeeFileRepository(EmployeeFileSerializer employeeFileSerializer) {
        this.employeeFileSerializer = employeeFileSerializer;
    }

    public void save(Employee employee) throws IOException {
        String employeeString = employeeFileSerializer.serialize(employee);
        Path path = Paths.get(employee.getFullName()
                .replace(" ","_") + ".rec2");
        Files.write(path, employeeString.getBytes());
    }
}
