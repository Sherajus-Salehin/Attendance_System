package com.njbl.attendance.attendanceLogs.entity;

import com.njbl.attendance.basic.enums.LeaveType;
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
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    BigInteger id;
    BigInteger userId;
    LeaveType type;
    Date startDate;
    Date endDate;
    String reason;
    RequestStatus sratus;
    BigInteger reviwer;
    Timestamp reviewedAt;
    Timestamp createdAt;
}
