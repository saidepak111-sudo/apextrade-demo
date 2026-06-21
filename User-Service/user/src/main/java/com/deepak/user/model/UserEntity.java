package com.deepak.user.model;


import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="users")
public class UserEntity {
    @Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long  id;
@Column(name = "user_id",unique = true)
private String userId;
private String name;
private String password;
@Column(name="email" ,unique = true)
private String email;
private LocalDate dob;
}
