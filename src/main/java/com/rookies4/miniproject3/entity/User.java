package com.rookies4.miniproject3.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    //아이디
    @Column(unique = true, nullable = false)
    private String userId;

    //비밀번호
    @Column(nullable = false)
    private String password;

    //사용자 이름(닉네임)
    @Column(unique = true, nullable = false)
    private String username;

    //사용자 타입
    @Enumerated(EnumType.STRING)
    private UserType type;

    //과목 1:N
    @Builder.Default
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Subject> subjects = new ArrayList<>();
    //문제지 1:N(사용자가 소유한 문제지들을 빠르게 조회하기 위해 관계 중복이더라도 유지)
    @Builder.Default
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Title> titles = new ArrayList<>();


    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;


}
