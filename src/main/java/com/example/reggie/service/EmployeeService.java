package com.example.reggie.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.reggie.entity.Employee;
import jakarta.servlet.http.HttpServletRequest;

public interface EmployeeService extends IService<Employee> {
    Employee login(HttpServletRequest request, Employee employee);
}
