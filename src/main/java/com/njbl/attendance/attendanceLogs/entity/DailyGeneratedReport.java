package com.njbl.attendance.attendanceLogs.entity;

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
public class DailyGeneratedReport {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    BigInteger id;
    BigInteger userId;
    BigInteger branchId;
    Date reportDate;
    Boolean isPresent;
    Timestamp firstLog;
    Timestamp lastLog;
    Integer lateMinutes;
    Integer AccessCount;
    Timestamp generatedAt;
}
