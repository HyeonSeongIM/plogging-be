package com.leets.plogging.domain.user.service;

import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.repository.UserRepository;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserQueryService {

    private final UserRepository userRepository;

    public User findById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new PloggingException(ErrorCode.USER_NOT_FOUND));
    }

    public Optional<User> findByKakaoId(String kakaoId) {
        return userRepository.findByKakaoId(kakaoId);
    }
}
