package re.bt1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import re.bt1.entity.Employee;

import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees(){
        return List.of(
                new Employee(1L,"Nguyen Van A",50000.0),
                new Employee(2L,"Nguyen Van B",20000.0),
                new Employee(3L,"Pham Van C",30000.0)
        );
    }
}
