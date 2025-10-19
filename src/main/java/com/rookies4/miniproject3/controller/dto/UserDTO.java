package com.rookies4.miniproject3.controller.dto;


import com.rookies4.miniproject3.entity.User;
import com.rookies4.miniproject3.entity.UserType;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.time.LocalDateTime;

@RequiredArgsConstructor
public class UserDTO {

    private final PasswordEncoder passwordEncoder;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    //회원가입
    public static class SignUpRequest {

        @NotBlank(message = "아이디는 필수 입력 항목입니다.")
        private String userId;

        @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
        private String password;

        @NotBlank(message = "닉네임은 필수 입력 항목입니다.")
        private String username;

    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private Long id;
        private String userId;
        private String username;
        private LocalDateTime createdAt;


        public static Response fromEntity(User user) {

            return Response.builder()
                    .id(user.getId())
                    .userId(user.getUserId())
                    .username(user.getUsername())
                    .createdAt(user.getCreatedAt())
                    .build();
        }


    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    //로그인
    public static class LoginRequest {

        @NotBlank(message = "아이디는 필수 입력 항목입니다.")
        private String userId;

        @NotBlank(message = "비밀번호는 필수 입력 항목입니다.")
        private String password;

    }
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class LoginResponse {
        private String token;
        private UserType role;
        private String username;
    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    //회원의 닉네임 변경
    public static class EditRequest {

        @NotBlank(message = "닉네임은 필수 입력 항목입니다.")
        private String username;

    }

}