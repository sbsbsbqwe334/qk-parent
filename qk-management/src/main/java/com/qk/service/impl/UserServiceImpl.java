package com.qk.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qk.common.PageResult;
import com.qk.dto.UserDto;
import com.qk.entity.User;
import com.qk.mapper.UserMapper;
import com.qk.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public PageResult<User> getUsers(UserDto userDto) {
        //开启分页
        PageHelper.startPage(userDto.getPage(), userDto.getPageSize());
        //第二步，查询数据
        List<User> userList = userMapper.selectUsers(userDto);
         //第三步，拿到分页总数
        PageInfo<User> pageInfo = new PageInfo<>(userList)  ;
        //第四步，封装返回数据
        return new PageResult<>(pageInfo.getTotal(), userList);
    }
}
