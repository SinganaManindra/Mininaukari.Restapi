package com.vcube.vcubenaukariportal.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.vcubenaukariportal.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
