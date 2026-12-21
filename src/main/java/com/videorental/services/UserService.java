package com.videorental.services;

import java.util.List;

import com.videorental.dtos.UserDto;
import com.videorental.dtos.GetUserDto;
import com.videorental.models.User;
import com.videorental.models.enums.UserRole;
import com.videorental.exceptions.UserNotFoundException;
import com.videorental.exceptions.UserAlreadyPresentException;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User createUser(GetUserDto getUserDto) throws UserAlreadyPresentException;

    User getById(Long userId) throws UserNotFoundException;

    User getByEmail(String email) throws UserNotFoundException;

    User updateNameById(String firstName, String lastName, Long userId) throws UserNotFoundException;

    User updateNameByEmail(String firstName, String lastName, String email) throws UserNotFoundException;

    User updateUserRoleByEmail(String email, UserRole userRole) throws UserNotFoundException;
}