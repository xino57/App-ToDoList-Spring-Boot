package fr.mns.springbootdemo.persistence.repository;

import fr.mns.springbootdemo.persistence.model.User;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<User, Long> { }