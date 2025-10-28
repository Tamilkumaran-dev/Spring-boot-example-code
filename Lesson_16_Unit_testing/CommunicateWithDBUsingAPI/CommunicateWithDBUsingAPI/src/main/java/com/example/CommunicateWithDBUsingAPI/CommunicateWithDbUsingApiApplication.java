package com.example.CommunicateWithDBUsingAPI;

import com.example.CommunicateWithDBUsingAPI.Entity.User;
import com.example.CommunicateWithDBUsingAPI.dto.UserDto;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "Communicat with data base using api ",
		description = "used api, hibernate, modelmapper, exceptionhandle, validation, actuator and swagger",
		version = "1.0.0",
		contact = @Contact(
				name = "Tamil",
				email = "Tamil@gmail.com",
				url = "www.google.com"
		)
))
public class CommunicateWithDbUsingApiApplication {

	@Bean
	public ModelMapper modelMapper(){
		ModelMapper MM = new ModelMapper();
		MM.createTypeMap(UserDto.class,User.class)
				.addMappings((mapper)->{
					mapper.map(UserDto::getName,User::setName);
					mapper.skip(User::setEmail);
				});

		return MM;
	}

	public static void main(String[] args)
	{
		SpringApplication.run(CommunicateWithDbUsingApiApplication.class, args);
	}

}
