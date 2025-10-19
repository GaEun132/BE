package com.rookies4.miniproject3.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "problems")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
//문제
public class Problem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    //정답 여부
    @Column(nullable = false)
    private boolean isCorrect;

    //사용자의 답
    @Column(nullable = false)
    private String userAnswer;

    //ai의 답
    @Column(nullable = false)
    private String aiAnswer;

    //FK: 문제지
    //과목명은 문제 -> 문제지 -> 과목명으로 접근할 수 있으므로 FK로 두지 않음.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "title_id",nullable = false)
    private Title title;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
