package com.videorental.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.videorental.exceptions.UserNotFoundException;
import com.videorental.exceptions.RequiredParamException;
import com.videorental.models.User;
import com.videorental.models.enums.UserRole;

@Data
@NoArgsConstructor
public class UserDto {
    private Long userId;
    private String firstName;
    private String lastName;
    private String userName;
    private String email;
    private String password;
    private UserRole userRole;
    private Date createdAt;
    private Date updatedAt;

    private UserDto(User user) throws UserNotFoundException{
        if(user == null) throw new UserNotFoundException("User not found exception");
        this.userId = user.getUserId();
        this.firstName = user.getFirstName();
        this.lastName = user.getLastName();
        this.userName = user.getUserName();
        this.email = user.getEmail();
        this.userRole = user.getUserRole();
    }

    public static UserDto from(User user) throws UserNotFoundException{
        return new UserDto(user);
    }

    public boolean validateUser() throws RequiredParamException{
        if(this.firstName == null || this.firstName.isBlank()) throw new RequiredParamException("firstName is required param");
        this.firstName = this.firstName.trim();
        if(this.lastName == null || this.lastName.isBlank()) throw new RequiredParamException("lastName is required param");
        this.lastName = this.lastName.trim();

        if(this.userName == null || this.userName.isBlank()) throw new RequiredParamException("userName is required param");
        this.userName = this.userName.trim();

        if(this.email == null || this.email.isBlank()) throw new RequiredParamException("email is required param");
        this.email = this.email.trim();

        if(this.password == null || this.password.isBlank()) throw new RequiredParamException("password number is required param");
        this.password = this.password.trim();

        return true;
    }
}
