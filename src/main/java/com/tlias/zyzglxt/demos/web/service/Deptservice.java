package com.tlias.zyzglxt.demos.web.service;

import com.tlias.zyzglxt.demos.web.dto.DeptDto;
import com.tlias.zyzglxt.demos.web.po.deptname;
import org.springframework.stereotype.Service;

import java.util.List;


public interface Deptservice {
    List<deptname> getlist();

    void deleteDeptName(Integer id);

    void addDeptName(DeptDto dto);

    void update(DeptDto dto);
}
