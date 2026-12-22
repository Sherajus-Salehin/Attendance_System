package com.njbl.attendance.attendanceLogs.entity;

import com.njbl.attendance.basic.enums.RequestStatus;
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

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ManualAttendance {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger id;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger userId;
    Timestamp requestedAt;
    String reason;
    RequestStatus status;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger reviewerId;
    Timestamp reviewedAt;
    String managerText;
    Timestamp createdAt;
}
