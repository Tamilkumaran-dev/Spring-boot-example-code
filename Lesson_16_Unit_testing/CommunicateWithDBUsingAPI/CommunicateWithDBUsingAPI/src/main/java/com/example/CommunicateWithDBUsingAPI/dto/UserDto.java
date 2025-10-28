package com.example.CommunicateWithDBUsingAPI.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.NotFound;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {


    private int id;
    @NotEmpty
    @Schema(name = " username", description = "enter the user name",allowableValues = "username")
    private String name;



}
