package com.njbl.attendance.attendanceLogs.entity;

import com.njbl.attendance.basic.enums.Source;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.sql.Timestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class logData {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    BigInteger id;
    BigInteger userId;
    Integer branchId;
    Timestamp occurredAt;
    Source source;

}
