package com.njbl.attendance.user.entiry;

import com.njbl.attendance.basic.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigInteger;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BaseUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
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
