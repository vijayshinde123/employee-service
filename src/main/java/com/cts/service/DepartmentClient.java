package com.cts.service;

import com.cts.vo.Department;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "DepartemntService",url = "http://localhost:9191/department")
public interface DepartmentClient {
    @GetMapping("/findById/{deptID}")
    public Department findByID(long deptId);
}
