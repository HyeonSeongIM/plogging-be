package com.leets.plogging.domain.user.service;

import com.leets.plogging.domain.user.dto.request.LoginRequest;
import com.leets.plogging.domain.user.dto.request.UpdateProfileRequest;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.mapper.UserMapper;
import com.leets.plogging.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserCommandService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public User saveUser(LoginRequest request) {
        User user = userMapper.toEntity(request);
        return userRepository.save(user);
    }

    public User updateProfile(Long userId, UpdateProfileRequest request, User user) {
        user.updateProfile(request.getNickname(), request.getProfileImageUrl());
        return user;
    }
}
