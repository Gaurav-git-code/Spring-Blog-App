package com.darknightcoder.blogging.service;

import com.darknightcoder.blogging.payload.LoginDto;

public interface AuthService {
    String login (LoginDto loginDto);
}
