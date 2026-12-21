package com.njbl.attendance.attendanceLogs.entity;

import com.njbl.attendance.basic.enums.RequestStatus;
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
public class ManualAttendance {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    BigInteger id;
    BigInteger userId;
    Timestamp requestedAt;
    String reason;
    RequestStatus status;
    BigInteger reviewerId;
    Timestamp reviewedAt;
    String managerText;
    Timestamp createdAt;
}
