package com.bruce.thagwana.employeecompensation.controller;

import com.bruce.thagwana.employeecompensation.employeedata.EmployeeDetails;
import com.bruce.thagwana.employeecompensation.employeedata.EmployeeInfo;
import com.bruce.thagwana.employeecompensation.employeefinance.Balance;
import com.bruce.thagwana.employeecompensation.service.EmployeeCompensationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compensation")
@CrossOrigin(origins = "*") // Allows your frontend to call these endpoints freely during development
public class EmployeeCompensationController {

    private final EmployeeCompensationService employeeCompensationService;

    @Autowired
    public EmployeeCompensationController(EmployeeCompensationService employeeCompensationService) {
        this.employeeCompensationService = employeeCompensationService;
    }

    // --- Employee Details Endpoints (Lookups) ---

    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeDetails>> getAllEmployees() {
        List<EmployeeDetails> employees = employeeCompensationService.getAllEmployeeDetails();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/employees/{employeeID}")
    public ResponseEntity<EmployeeDetails> getEmployeeByBusinessId(@PathVariable String employeeID) {
        EmployeeDetails employee = employeeCompensationService.getEmployeeDetailsByBusinessId(employeeID);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.notFound().build();
    }

    // --- Employee Info Graph Hub Endpoints ---

    @GetMapping("/info")
    public ResponseEntity<List<EmployeeInfo>> getAllEmployeeInfo() {
        List<EmployeeInfo> infos = employeeCompensationService.getAllEmployeeInfo();
        return ResponseEntity.ok(infos);
    }

    // --- Unified Aggregate Registration Endpoint ---

    @PostMapping("/register")
    public ResponseEntity<EmployeeInfo> registerEmployee(@RequestBody EmployeeRegistrationWrapper payload) {
        EmployeeInfo saved = employeeCompensationService.registerEmployeeWithDetails(
            payload.getEmployeeDetails(),
            payload.getBalance()
        );
        return ResponseEntity.ok(saved);
    }

    // --- Helper wrapper DTO to receive both entities cleanly in a single JSON payload from Postman/Frontend ---
    public static class EmployeeRegistrationWrapper {
        private EmployeeDetails employeeDetails;
        private Balance balance;

        public EmployeeDetails getEmployeeDetails() {
            return employeeDetails;
        }

        public void setEmployeeDetails(EmployeeDetails employeeDetails) {
            this.employeeDetails = employeeDetails;
        }

        public Balance getBalance() {
            return balance;
        }

        public void setBalance(Balance balance) {
            this.balance = balance;
        }
    }
}

