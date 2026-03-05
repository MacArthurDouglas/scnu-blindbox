package com.startech.service;

import com.startech.pojo.Emp;
import com.startech.pojo.PageBean;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    PageBean page(Integer page,Integer pageSize,
                         String name, Short gender,
                         LocalDate begin,
                         LocalDate end);
    void delete(List<Integer> ids);

    void save(Emp emp);
}
