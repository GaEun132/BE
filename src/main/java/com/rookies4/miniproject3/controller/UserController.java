package com.rookies4.miniproject3.controller;




import com.rookies4.miniproject3.controller.dto.UserDTO;
import com.rookies4.miniproject3.security.CurrentUser;
import com.rookies4.miniproject3.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    //회원가입
    @PostMapping
    public ResponseEntity<UserDTO.Response> createUser(@Valid @RequestBody UserDTO.SignUpRequest request) {
        return ResponseEntity.ok(userService.createUser(request));
    }

    //회원 이름 수정
    @PutMapping
    public ResponseEntity<UserDTO.Response> editUser(
            @CurrentUser Long userNum,
            @Valid @RequestBody UserDTO.EditRequest request
    ) {
        return ResponseEntity.ok(userService.editUser(userNum, request));
    }

    //회원 삭제
    @DeleteMapping("/{userNum}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userNum) {
        userService.deleteUser(userNum);
        return ResponseEntity.noContent().build();
    }

    //모든 회원 조회
    @GetMapping
    public ResponseEntity<List<UserDTO.Response>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }


    //로그인한 유저의 정보 조회
    @GetMapping("/user-info")
    public ResponseEntity<UserDTO.Response> getUserInfo(@CurrentUser Long userNum) {
        UserDTO.Response userResponse = userService.getUserByUserNum(userNum);
        return ResponseEntity.ok(userResponse);
    }

    //로그인: jwt 토큰 생성
    @PostMapping("/login")
    public ResponseEntity<UserDTO.LoginResponse>  authenticateAndGetToken(@RequestBody UserDTO.LoginRequest authRequest) {
        UserDTO.LoginResponse userResponse = userService.login(authRequest);
        return ResponseEntity.ok(userResponse);
    }
}
