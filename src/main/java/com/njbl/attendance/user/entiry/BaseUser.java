package com.njbl.attendance.user.entiry;

import com.njbl.attendance.basic.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Entity
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class BaseUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    BigInteger id;
    String employeeCode;
    String username;
    String pass;
    String name;
    Integer branchId;
    String department;
    String position;
    Role role;
    String deviceUserId; //ZKT k40
    Boolean active;
}
