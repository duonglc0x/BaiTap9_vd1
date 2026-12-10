package com.vidu1.baitap1.service.impl;

import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import com.vidu1.baitap1.dto.UserDTO;
import com.vidu1.baitap1.mapper.UserMapper;
import com.vidu1.baitap1.repository.UserRepository;
import com.vidu1.baitap1.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository users;
    private final UserMapper mapper;

    public UserServiceImpl(UserRepository users, UserMapper mapper) {
        this.users = users;
        this.mapper = mapper;
    }

    @Override
    public UserDTO findById(Long id) {
        return mapper.toDTO(users.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Không tìm thấy người dùng: " + id)));
    }
}
