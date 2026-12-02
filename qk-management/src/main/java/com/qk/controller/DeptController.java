package com.qk.controller;

import com.qk.common.PageResult;
import com.qk.common.Result;
import com.qk.entity.Dept;
import com.qk.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/depts")
@Slf4j
public class DeptController {

    @Autowired
    private DeptService deptService;
    @PostMapping
    public Result addDept(@RequestBody Dept dept){
        log.info("新增部门: {}" , dept);
        deptService.addDept(dept);
        return Result.success();
    }

    @GetMapping
    public Result listDept(String name, Integer status,
                           @RequestParam(defaultValue = "1") Integer page,
                           @RequestParam(defaultValue = "10")Integer pageSize){
        log.info("条件分页查询部门: name={}, status={}, page={}, pageSize={}", name, status, page, pageSize);
        PageResult<Dept> pageResult = deptService.listDepts(name,status,page,pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result getDept(@PathVariable Integer id){
        log.info("根据ID查询部门: {}" , id);
        Dept dept = deptService.getDept(id);
        return Result.success(dept);
    }

    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        log.info("修改部门: {}" , dept);
        deptService.updateDept(dept);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result deleteDept(@PathVariable("id") Integer id) {
        log.info("删除部门: {}", id);
        deptService.removeDept(id);
        return Result.success();
    }
}
