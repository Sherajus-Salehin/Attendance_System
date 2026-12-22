package com.njbl.attendance.attendanceLogs.entity;

import com.njbl.attendance.basic.enums.LeaveType;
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
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger id;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger userId;
    LeaveType type;
    Date startDate;
    Date endDate;
    String reason;
    RequestStatus sratus;
    @Column(columnDefinition = "bigint")
    @JdbcTypeCode(SqlTypes.BIGINT)
    BigInteger reviwer;
    Timestamp reviewedAt;
    Timestamp createdAt;
}
