package com.example.CommunicateWithDBUsingAPI.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class FullUserDto {

        private int id;
        @NotEmpty
        @Schema(name = " username", description = "enter the user name",allowableValues = "username")
        private String name;
        private String email;
}
