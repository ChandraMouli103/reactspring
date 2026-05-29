package com.example.Reactspring.Repository;

import com.example.Reactspring.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User,Long>
{


    List<User> id(Long id);
}
