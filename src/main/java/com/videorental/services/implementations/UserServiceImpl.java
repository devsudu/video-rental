package com.videorental.services.implementations;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.videorental.dtos.UserDto;
import com.videorental.dtos.GetUserDto;
import com.videorental.models.User;
import com.videorental.models.Video;
import com.videorental.models.enums.UserRole;
import com.videorental.repositories.UserRepository;
import com.videorental.services.UserService;
import com.videorental.exceptions.UserNotFoundException;
import com.videorental.exceptions.UserAlreadyPresentException;

import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));

    UserRole role = (user.getUserRole() != null) ? user.getUserRole() : UserRole.CUSTOMER;

    return org.springframework.security.core.userdetails.User.builder()
            .username(user.getEmail())
            .password(passwordEncoder.encode(user.getPassword()))
            // .setAuthorities(Collections.emptyList())
            // .setUserRole(role)
            .build();
    }


    @Override
    public User createUser(GetUserDto getUserDto) throws UserAlreadyPresentException {
        if (userRepository.existsByEmail(getUserDto.getEmail()) || userRepository.existsByUserName(getUserDto.getUserName())) {
            throw new UserAlreadyPresentException("Email or username already exists");
        }
        User userToSave = User.builder()
            .setFirstName(getUserDto.getFirstName())
            .setLastName(getUserDto.getLastName())
            .setUserName(getUserDto.getUserName())
            .setEmail(getUserDto.getEmail())
            .setPassword(getUserDto.getPassword())
            .build();
        System.out.println("===========================");
        System.out.println(userToSave);
        return userRepository.save(userToSave);
    }

    @Override
    public User getById(Long userId) throws UserNotFoundException{
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User with id "+userId+" does not exists"));
    }

    @Override
    public User getByEmail(String email) throws UserNotFoundException{
        return userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User with email "+email+" does not exists"));
    }

    @Override
    public User updateNameById(String firstName, String lastName, Long userId) throws UserNotFoundException {
        User fetchedUser = getById(userId);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setFirstName(firstName)
            .setLastName(lastName)
            .build();
        return userRepository.save(userToSave);
    }

    @Override
    public User updateNameByEmail(String firstName, String lastName, String email) throws UserNotFoundException {
        User fetchedUser = getByEmail(email);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setFirstName(firstName)
            .setLastName(lastName)
            .build();
        return userRepository.save(userToSave);
    }

    @Override
    public User updateUserRoleByEmail(String email, UserRole userRole) throws UserNotFoundException {
        User fetchedUser = getByEmail(email);
        User userToSave = User.builder()
            .setSavedFields(fetchedUser)
            .setUserRole(userRole)
            .build();
        return userRepository.save(userToSave);
    }
    
}
