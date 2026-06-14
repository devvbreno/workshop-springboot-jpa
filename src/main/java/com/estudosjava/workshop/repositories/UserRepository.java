package com.estudosjava.workshop.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estudosjava.workshop.entities.User;

public interface UserRepository extends JpaRepository <User, Long> {


}