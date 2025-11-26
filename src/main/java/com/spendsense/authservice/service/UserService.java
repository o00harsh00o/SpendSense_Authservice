package com.spendsense.authservice.service;

import com.spendsense.authservice.dto.UserDto;
import com.spendsense.authservice.entity.UserEntity;
import com.spendsense.authservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserDto> findAll() {
        return userRepository.findAll().stream().map(e -> {
            UserDto d = new UserDto();
            d.setId(e.getId());
            d.setName(e.getName());
            d.setEmail(e.getEmail());
            return d;
        }).collect(Collectors.toList());
    }

    public UserDto create(UserDto dto) {
        UserEntity e = new UserEntity();
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        e = userRepository.save(e);
        dto.setId(e.getId());
        return dto;
    }
}
