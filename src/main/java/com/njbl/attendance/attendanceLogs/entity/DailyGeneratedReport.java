package com.njbl.attendance.attendanceLogs.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DailyGeneratedReport {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger id;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger userId;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger branchId;
    Date reportDate;
    Boolean isPresent;
    Timestamp firstLog;
    Timestamp lastLog;
    Integer lateMinutes;
    Integer AccessCount;
    Timestamp generatedAt;
}
