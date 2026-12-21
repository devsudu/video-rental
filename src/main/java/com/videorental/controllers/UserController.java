package com.videorental.controllers;

import com.videorental.dtos.UserDto;
import com.videorental.dtos.GetUserDto;
import com.videorental.exceptions.RequiredParamException;
import com.videorental.exceptions.UserNotFoundException;
import com.videorental.exceptions.UserAlreadyPresentException;
import com.videorental.models.User;
import com.videorental.models.enums.UserRole;
import com.videorental.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody GetUserDto getGserDto) throws RequiredParamException, UserNotFoundException, UserAlreadyPresentException{
        getGserDto.validateGetUserDto();
        User newUser = userService.createUser(getGserDto);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<UserDto> getUserById(@RequestParam("id") Long userId) throws UserNotFoundException{
        User user = userService.getById(userId);
        UserDto userDtoRes = UserDto.from(user);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @GetMapping("/greet")
    public String greet() throws RequiredParamException, UserNotFoundException{
        return "hello greetings!";
    }

    @PatchMapping("/userId/{user-id}")
    public ResponseEntity<UserDto> updateNameById(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName, @PathVariable("user-id") Long userId) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateNameById(firstName, lastName, userId);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}")
    public ResponseEntity<UserDto> updateNameByEmail(@RequestParam("firstName") String firstName, @RequestParam("lastName") String lastName, @PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateNameByEmail(firstName, lastName, email);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}/admin")
    public ResponseEntity<UserDto> grantAdminPermissionByEmail(@PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateUserRoleByEmail(email, UserRole.ADMIN);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/email/{email}/revoke")
    public ResponseEntity<UserDto> revokeAdminPermissionByEmail(@PathVariable("email") String email) throws RequiredParamException, UserNotFoundException{
        User newUser = userService.updateUserRoleByEmail(email, UserRole.CUSTOMER);
        UserDto userDtoRes = UserDto.from(newUser);
        return new ResponseEntity<UserDto>(userDtoRes, HttpStatus.OK);
    }
}