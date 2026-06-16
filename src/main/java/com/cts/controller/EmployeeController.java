package com.cts.controller;

import com.cts.entity.Employee;
import com.cts.service.IEmployee;
import com.cts.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final IEmployee iEmployee;

    @PostMapping("/save")
    public ResponseEntity<Employee> save(@RequestBody Employee employee)
    {
        return new ResponseEntity<>(iEmployee.save(employee), HttpStatus.CREATED);
    }
    @GetMapping("/findById/{empId}")
    public ResponseEntity<ResponseVO> findById(@PathVariable long empId)
    {
        return new ResponseEntity<>(iEmployee.findByID(empId),HttpStatus.OK);
    }
}
