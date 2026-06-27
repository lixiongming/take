package com.example.reggie.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.reggie.common.CustomException;
import com.example.reggie.entity.Employee;
import com.example.reggie.mapper.EmployeeMapper;
import com.example.reggie.service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;



@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService{

    @Override
    public Employee login(HttpServletRequest request, Employee employee){
        String username=employee.getUsername();
        String password=employee.getPassword();

        password = DigestUtils.md5DigestAsHex(password.getBytes());

        LambdaQueryWrapper<Employee> queryWrapper=new LambdaQueryWrapper<Employee>();

        queryWrapper.eq(Employee::getUsername,username);

        Employee emp = super.getOne(queryWrapper);

        if(emp==null){
            throw new CustomException("用户不存在");
        }

        if(!password.equals(emp.getPassword())){
            throw new CustomException("用户名或密码错误！");
        }

        //用于记录用户信息
        request.getSession().setAttribute("employee",emp);

        return emp;
    }

}
