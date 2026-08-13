package com.tlias.zyzglxt.demos.web.service;

import com.tlias.zyzglxt.demos.web.dto.DeptDto;
import com.tlias.zyzglxt.demos.web.mapper.Deptmapper;
import com.tlias.zyzglxt.demos.web.po.deptname;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class DeptserviceImp implements Deptservice{

    @Autowired
    private Deptmapper deptmapper;
    @Override
    public List<deptname> getlist() {
        List<deptname> list = deptmapper.getlist();
        return list;
    }

    @Override
    public void deleteDeptName(Integer id) {
        deptmapper.deleteName(id);
    }

    @Override
    public void addDeptName(DeptDto dto) {
        deptmapper.add(dto);
    }

    @Override
    public void update(DeptDto dto) {
        deptmapper.update(dto);
    }
}
