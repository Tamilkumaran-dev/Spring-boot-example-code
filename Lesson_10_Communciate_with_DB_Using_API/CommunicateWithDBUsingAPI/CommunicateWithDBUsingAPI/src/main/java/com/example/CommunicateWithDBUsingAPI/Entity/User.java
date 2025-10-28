package com.example.CommunicateWithDBUsingAPI.Entity;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.UniqueElements;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Schema(name = "name",description = "enter the user name",defaultValue = "Username")
    @Column(nullable = false)
    @NotEmpty(message = "Name must not be empty")
    private String name;
    @Schema(name="email",description = "enter the unigue email id",defaultValue = "EmailId")
    @Column(nullable = false,unique = true)
    @NotEmpty(message = "Name must not be empty")
    @Email
    private String email;

}
