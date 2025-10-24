package com.gyojincompany.member.repository;

import com.gyojincompany.member.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRopository extends JpaRepository<User, Long> {
}
