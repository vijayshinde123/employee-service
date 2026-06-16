package com.cts.service;

import com.cts.entity.Employee;
import com.cts.repo.EmployeeRepo;
import com.cts.vo.Department;
import com.cts.vo.ResponseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployee{

    private final EmployeeRepo employeeRepo;
    private final DepartmentClient departmentClient;

    @Override
    public Employee save(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Override
    public ResponseVO findByID(long empId) {
        ResponseVO responseVO=new ResponseVO();
        Employee employee=employeeRepo.findById(empId).get();
        responseVO.setEmployee(employee);

        Department department=departmentClient.findByID(employee.getDeptId());
        responseVO.setDepartment(department);
        return responseVO;
    }
}
