package com.cts.service;

import com.cts.entity.Employee;
import com.cts.vo.ResponseVO;

public interface IEmployee {
    Employee save(Employee employee);
    ResponseVO findByID(long empId);
}
