package com.njbl.attendance.user.repository;

import com.njbl.attendance.user.entiry.BaseUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface userRepository extends JpaRepository<BaseUser, BigInteger> {
    boolean existsByEmployeeCode(String employeeCode);
    boolean existsByUsername(String username);
    boolean existsByDeviceUserId(String deviceUserId);
    boolean existsByEmployeeCodeAndIdNot(String employeeCode, BigInteger id);
    boolean existsByUsernameAndIdNot(String username, BigInteger id);
    boolean existsByDeviceUserIdAndIdNot(String deviceUserId, BigInteger id);
    List<BaseUser> findByActiveTrueOrderByIdAsc();
}
