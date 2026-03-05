package com.startech.service;

import com.startech.pojo.Dept;

import java.util.List;

public interface DeptService {

    List<Dept> selectAll();

    void deleteById(int id);

    void add(Dept dept);
}
