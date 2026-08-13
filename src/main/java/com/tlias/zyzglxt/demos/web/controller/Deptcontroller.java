package com.tlias.zyzglxt.demos.web.controller;

import com.tlias.zyzglxt.demos.web.dto.DeptDto;
import com.tlias.zyzglxt.demos.web.result.Result;
import com.tlias.zyzglxt.demos.web.service.Deptservice;
import com.tlias.zyzglxt.demos.web.po.deptname;
import jakarta.servlet.http.HttpServlet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//跨域问题（CORS）虽然状态码是 200，但可能仍被浏览器拦截）
//在 Controller 或全局配置类上添加 @CrossOrigin
@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Deptcontroller {
    @Autowired
    private Deptservice deptservice;


    @GetMapping("/depts")
    public Result<List<deptname>> getDeptName() {
        List<deptname> deptname = deptservice.getlist();
        System.out.println(deptname);
        return Result.success(deptname);
    }

    @DeleteMapping("/depts")
    public Result deleteDeptName(Integer id) {
        deptservice.deleteDeptName(id);
        return Result.success();
    }

    @PostMapping("/depts")
    public Result addDeptName(@RequestBody DeptDto dto) {
        deptservice.addDeptName(dto);
        return Result.success();
    }


    @PutMapping("/depts")
    public Result updateDeptName(@RequestBody DeptDto dto) {
        deptservice.update(dto);
        return Result.success();
    }

}
