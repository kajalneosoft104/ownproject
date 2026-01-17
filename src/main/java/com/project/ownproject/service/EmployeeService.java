package com.project.ownproject.service;

import com.project.ownproject.domain.Employee;
import com.project.ownproject.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public String uploadFile(MultipartFile file) {
        List<Employee> employees = new ArrayList<>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(file.getInputStream()));
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals("EmployeeID")) {
                    continue;
                }
                Employee employee = new Employee();
                employee.setEmployeeId(Integer.valueOf(data[0]));
                employee.setFirstName(data[1]);
                employee.setLastName(data[2]);
                employee.setDepartment(data[3]);
                employee.setJoiningDate(LocalDate.parse(data[4]));
                employee.setSalary(data[5]);

                employees.add(employee);
            }
            employeeRepository.saveAll(employees);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
}
