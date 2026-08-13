package com.tlias.zyzglxt.demos.web.mapper;

import com.tlias.zyzglxt.demos.web.dto.DeptDto;
import com.tlias.zyzglxt.demos.web.po.deptname;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper

public interface Deptmapper {
    @Select("select * from dept")
    List<deptname> getlist();

    @Delete("delete from dept where id=#{id}")
    void deleteName(Integer id);

    @Insert("insert into dept(name) values(#{name})")
    void add(DeptDto dto);

    @Update("update dept set name=#{name} where id=#{id}")
    void update(DeptDto dto);
}
