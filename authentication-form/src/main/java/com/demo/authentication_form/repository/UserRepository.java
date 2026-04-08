package com.demo.authentication_form.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.authentication_form.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
