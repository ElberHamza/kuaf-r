
package com.hairstudio.appointment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    // Bir çalışanın belirli tarihteki randevularını getirir.
    List<Appointment> findByEmployeeIdAndAppointmentDate(
            Long employeeId,
            LocalDate appointmentDate
    );

    // Çalışanın seçilen saat aralığında çakışan randevusu var mı?

@Query("""
    SELECT COUNT(a)
    FROM Appointment a
    WHERE a.employee.id = :employeeId
      AND a.appointmentDate = :appointmentDate
      AND a.status <> 'CANCELLED'
      AND a.startTime < :endTime
      AND a.endTime > :startTime
""")
long hasOverlappingAppointment(
        @Param("employeeId") Long employeeId,
        @Param("appointmentDate") LocalDate appointmentDate,
        @Param("startTime") LocalTime startTime,
        @Param("endTime") LocalTime endTime
);

}
