package com.example.lab11.Repository;

import com.example.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    @Query("select  u from User u where u.id = ?1")
    User findUserById(Integer id);

    @Query("select u from User u where u.email = ?1")
    User findUserByEmail(String email);

    // 14
    @Query("select u from User u where u.username = ?1")
    User findUserByUsername(String username);

    // 15
    @Query("select u from User u where u.registrationDate between ?1 and ?2")
    List<User> findUsersByRegistrationDateBetween(LocalDate date1, LocalDate date2);

    // 16
    @Query("select u from User u where u.id not in (select p.userId from Post p)")
    List<User> findUsersWithNoPosts();

}
