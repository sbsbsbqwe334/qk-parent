package com.qk.service;

import com.qk.common.PageResult;
import com.qk.dto.UserDto;

public interface UserService {
    PageResult getUsers(UserDto userDto);
}
