package in.rishirajsingh.learnspringboot.controllers;

import in.rishirajsingh.learnspringboot.dto.EmployeeDTO;
import in.rishirajsingh.learnspringboot.entity.EmployeeEntity;
import in.rishirajsingh.learnspringboot.repositories.EmployeeRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @RestController
 * - Marks this class as a REST API controller.
 * - Return values are automatically converted to JSON.
 *
 * @RequestMapping("/employees")
 * - Base URL for all endpoints in this controller.
 * - Every endpoint here starts with /employees.
 */
@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeRepository employeeRepository;

    /**
     * GET /employees/{employeeId}
     *
     * @PathVariable
     * - Extracts values from URL path segments.
     * - Example:
     *   GET /employees/10
     *   employeeId = 10
     */
    @GetMapping(path = "/{employeeId}")
    public EmployeeEntity getEmployee(@PathVariable Long employeeId) {
        return employeeRepository.findById(employeeId).orElse(null);

        //        return new EmployeeDTO(
        //                employeeId,
        //                "Rishi",
        //                "singh34rishi@gmail.com",
        //                24,
        //                LocalDate.parse("2024-02-01"),
        //                true
        //        );
    }

    @GetMapping
    public List<EmployeeEntity> getAllEmployees(
        @RequestParam(required = false, name = "inputAge") Integer age,
        @RequestParam(required = false) String sortBy
    ) {
        return employeeRepository.findAll();
    }

    /**
     * GET /employees?age=24&anotherParam=test
     *
     * @RequestParam
     * - Reads values from query parameters.
     *
     * required = false
     * - Parameter becomes optional.
     * - If not provided, age will be null.
     *
     * anotherParam
     * - Required by default.
     * - Request fails if missing.
     */
    @GetMapping("/age")
    public String getEmployeeByAge(
        @RequestParam(required = false) Integer age,
        @RequestParam String anotherParam
    ) {
        return "age: " + age + " " + anotherParam;
    }

    /**
     * POST /employees
     *
     * @RequestBody
     * - Converts incoming JSON into a Java object.
     *
     * Request JSON:
     * {
     *   "name": "Rishi",
     *   "email": "abc@gmail.com"
     * }
     *
     * Spring automatically maps JSON fields
     * to EmployeeDTO fields.
     */
    @PostMapping
    public EmployeeDTO createNewEmployee(
        @RequestBody EmployeeDTO inputEmployee
    ) {
        inputEmployee.setId(100L); // Simulating DB-generated id
        return inputEmployee;
    }

    /*
     * Common REST annotations:
     *
     * @GetMapping    -> Fetch data
     * @PostMapping   -> Create new resource
     * @PutMapping    -> Full update
     * @PatchMapping  -> Partial update
     * @DeleteMapping -> Delete resource
     */
}
