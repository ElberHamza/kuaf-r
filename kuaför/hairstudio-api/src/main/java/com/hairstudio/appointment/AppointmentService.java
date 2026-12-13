package com.hairstudio.appointment;

import com.hairstudio.employee.Employee;
import com.hairstudio.employee.EmployeeRepository;
import com.hairstudio.service.ServiceRepository;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final EmployeeRepository employeeRepository;
    private final ServiceRepository serviceRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            EmployeeRepository employeeRepository,
            ServiceRepository serviceRepository) {

        this.appointmentRepository = appointmentRepository;
        this.employeeRepository = employeeRepository;
        this.serviceRepository = serviceRepository;
    }

    @Transactional
    public Appointment createAppointment(
            String customerName,
            String customerPhone,
            Long serviceId,
            Long employeeId,
            LocalDate appointmentDate,
            LocalTime startTime) {

    	// Müşteri bilgilerini kontrol et

    	if (customerName == null || customerName.isBlank()) {
    	    throw new IllegalArgumentException("Müşteri adı boş olamaz.");
    	}

    	if (customerName.matches(".*\\d.*")) {
    	    throw new IllegalArgumentException("Müşteri adı sayı içeremez.");
    	}

    	if (customerPhone == null || !customerPhone.matches("05\\d{9}")) {
    	    throw new IllegalArgumentException(
    	        "Telefon numarası 05 ile başlamalı ve 11 haneli olmalıdır."
    	    );
    	}
    	
    	// Tarih ve saat kontrolü

    	if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
    	    throw new IllegalArgumentException(
    	        "Geçmiş bir tarihe randevu alınamaz."
    	    );
    	}

    	if (startTime == null) {
    	    throw new IllegalArgumentException(
    	        "Randevu saati seçilmelidir."
    	    );
    	}

    	if (appointmentDate.equals(LocalDate.now())
    	        && !startTime.isAfter(LocalTime.now())) {
    	    throw new IllegalArgumentException(
    	        "Geçmiş bir saate randevu alınamaz."
    	    );
    	}

        // Çalışanı bul
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Çalışan bulunamadı."));

        if (!employee.isActive()) {
            throw new IllegalArgumentException("Seçilen çalışan aktif değil.");
        }

        // Hizmeti bul
        com.hairstudio.service.Service service = serviceRepository.findById(serviceId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Hizmet bulunamadı."));

        if (!Boolean.TRUE.equals(service.getActive())) {
            throw new IllegalArgumentException("Seçilen hizmet aktif değil.");
        }

     // Hizmet süresine göre bitiş saatini hesapla

        if (service.getDuration() <= 0) {
            throw new IllegalArgumentException(
                "Hizmet süresi geçersiz."
            );
        }

        LocalTime endTime = startTime.plusMinutes(service.getDuration());

        // Çalışma saatleri kontrolü
        if (startTime.isBefore(LocalTime.of(9, 0))
                || !endTime.isAfter(startTime)
                || endTime.isAfter(LocalTime.of(20, 0))) {

            throw new IllegalArgumentException(
                "Randevu saatleri 09:00 - 20:00 arasında olmalıdır."
            );
        }

     // Aynı çalışanın saat çakışmasını kontrol et

        long conflictCount = appointmentRepository.hasOverlappingAppointment(
                employeeId,
                appointmentDate,
                startTime,
                endTime
        );

        if (conflictCount > 0) {
            throw new IllegalArgumentException(
                "Bu çalışan seçilen saat aralığında başka bir müşteriye hizmet veriyor."
            );
        }
        // Randevuyu oluştur
        Appointment appointment = new Appointment();

        appointment.setCustomerName(customerName);
        appointment.setCustomerPhone(customerPhone);
        appointment.setService(service);
        appointment.setEmployee(employee);
        appointment.setAppointmentDate(appointmentDate);
        appointment.setStartTime(startTime);
        appointment.setEndTime(endTime);
        appointment.setStatus("PENDING");

        return appointmentRepository.save(appointment);
    }
}

