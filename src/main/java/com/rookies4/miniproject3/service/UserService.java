package com.rookies4.miniproject3.service;






import com.rookies4.miniproject3.controller.dto.UserDTO;
import com.rookies4.miniproject3.entity.User;
import com.rookies4.miniproject3.entity.UserType;
import com.rookies4.miniproject3.exception.BusinessException;
import com.rookies4.miniproject3.exception.ErrorCode;
import com.rookies4.miniproject3.repository.UserRepository;
import com.rookies4.miniproject3.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    // 유저 생성
    public UserDTO.Response createUser(UserDTO.SignUpRequest request) {
        // 비밀번호 암호화
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        //아이디 중복
        if (userRepository.existsByUserId(request.getUserId())) {
            throw new BusinessException(ErrorCode.USER_ID_DUPLICATE);
        }
        //닉네임 중복
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BusinessException(ErrorCode.USER_NAME_DUPLICATE);
        }

        User user = User.builder()
                .userId(request.getUserId())
                .password(encodedPassword)
                .username(request.getUsername())
                .type(UserType.USER)
                .build();
        return UserDTO.Response.fromEntity(userRepository.save(user));
    }

    // 유저 수정
    public UserDTO.Response editUser(Long userNum, UserDTO.EditRequest request) {
        User user = userRepository.findById(userNum)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        user.setUsername(request.getUsername());

        return UserDTO.Response.fromEntity(userRepository.save(user));
    }

    // 유저 삭제
    public void deleteUser(Long userNum) {
        if (!userRepository.existsById(userNum)) {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
        userRepository.deleteById(userNum);
    }

    @Transactional(readOnly = true)
    public List<UserDTO.Response> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserDTO.Response::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserDTO.Response getUserByUserNum(Long userNum) {
        User user = userRepository.findById(userNum)
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));
        return UserDTO.Response.fromEntity(user);
    }

    @Transactional(readOnly = true)
    public UserDTO.LoginResponse login(UserDTO.LoginRequest authRequest) {
        User user = userRepository.findByUserId(authRequest.getUserId())
                .orElseThrow(() -> new BusinessException(ErrorCode.USER_NOT_FOUND));

        if (!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
            throw new BusinessException(ErrorCode.AUTH_INVALID_CREDENTIALS);
        }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUserId(),
                        authRequest.getPassword()
                ));
        if (authentication.isAuthenticated()) {
            String token =  jwtService.generateToken(authRequest.getUserId());
            return UserDTO.LoginResponse.builder()
                    .token(token)
                    .username(user.getUsername())
                    .role(user.getType())
                    .build();
        } else {
            throw new UsernameNotFoundException("invalid user request !");
        }

    }


}