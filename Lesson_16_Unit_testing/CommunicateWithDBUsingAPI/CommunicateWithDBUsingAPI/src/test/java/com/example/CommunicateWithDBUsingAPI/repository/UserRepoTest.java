package com.example.CommunicateWithDBUsingAPI.repository;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;
import lombok.AllArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.jdbc.DataJdbcTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepoTest {

    @Autowired
    private UserRepo userRepoTest;

    @Test
    public void findByEmailTest(){

        //Given
        String email = "Tamil@gmail.com";
        
        User user1 = new User();
        user1.setName("Tamil");
        user1.setEmail(email);

        userRepoTest.save(user1);

        //When
        Optional<User> user = userRepoTest.findByEmail(email);

        //then
        assertThat(user.isPresent());
        assertThat(user.get().getId()).isGreaterThan(0);
    }


}