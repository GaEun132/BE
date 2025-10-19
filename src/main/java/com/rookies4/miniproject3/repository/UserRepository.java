package com.rookies4.miniproject3.repository;


import com.rookies4.miniproject3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    //사용자 아이디로 찾기
    Optional<User> findByUserId(String userId);
    //db id로 찾기
    Optional<User> findById(Long userNum);
    boolean existsByUserId(String userId);
    boolean existsById(Long userNum);
    boolean existsByUsername(String username);

}
