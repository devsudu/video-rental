package com.videorental.models;

import com.videorental.models.enums.UserRole;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@NoArgsConstructor
@ToString(exclude = "videos")
@EntityListeners(AuditingEntityListener.class)
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String firstName;
    private String lastName;
    @NonNull
    @Column(name = "user_name", unique = true, nullable = false)
    private String userName;
    @NonNull
    @Column(name = "email", unique = true, nullable = false)
    private String email;
    @NonNull
    private String password;
    @NonNull
    @Enumerated(EnumType.STRING)
    private UserRole userRole;
    // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Video> videos = new ArrayList<>();
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private User(UserBuilder userBuilder){
        this.userId = userBuilder.getUserId();
        this.firstName = userBuilder.getFirstName();
        this.lastName = userBuilder.getLastName();
        this.userName = userBuilder.getUserName();
        this.email = userBuilder.getEmail();
        this.password = userBuilder.getPassword();
        this.userRole = userBuilder.getUserRole() == null || userBuilder.getUserRole().toString().isBlank() ? UserRole.CUSTOMER : userBuilder.getUserRole();
    }

    public static UserBuilder builder(){
        return new UserBuilder();
    }

    @Getter
    public static class UserBuilder{
        private Long userId;
        private String firstName;
        private String lastName;
        private String userName;
        private String email;
        private String password;
        private UserRole userRole;

        public UserBuilder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public UserBuilder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }
        public UserBuilder setPassword(String password) {
            this.password = password;
            return this;
        }
        public UserBuilder setUserRole(UserRole userRole) {
            if(userRole == null){
                this.userRole = UserRole.CUSTOMER;
                return this;
            }
            this.userRole = userRole;
            return this;
        }
        public UserBuilder setSavedFields(User user) {
            this.userId = user.getUserId();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.userName = user.getUserName();
            this.email = user.getEmail();
            this.password = user.getPassword();
            this.userRole = user.getUserRole();
            return this;
        }
        public User build(){
            return new User(this);
        }
    }
}
