
package com.hairstudio.appointment;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Yeni randevu oluştur
    @PostMapping
    public ResponseEntity<?> createAppointment(
            @RequestBody Map<String, String> request) {

        try {

            Appointment appointment = appointmentService.createAppointment(
                    request.get("customerName"),
                    request.get("customerPhone"),
                    Long.valueOf(request.get("serviceId")),
                    Long.valueOf(request.get("employeeId")),
                    LocalDate.parse(request.get("appointmentDate")),
                    LocalTime.parse(request.get("startTime"))
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(appointment);

        } catch (IllegalArgumentException | NullPointerException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage() != null
                            ? e.getMessage()
                            : "Eksik veya hatalı bilgi gönderildi.")
            );

        } catch (Exception e) {

            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Randevu oluşturulurken bir hata oluştu.")
            );
        }
    }
}
