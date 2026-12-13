
package com.hairstudio.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    // Bütün hizmetleri listele
    @GetMapping
    public List<com.hairstudio.service.Service> getAllServices() {
        return serviceService.getAllServices();
    }

    // ID ile hizmet getir
    @GetMapping("/{id}")
    public com.hairstudio.service.Service getServiceById(@PathVariable Long id) {
        return serviceService.getServiceById(id);
    }

    // Yeni hizmet ekle
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public com.hairstudio.service.Service createService(
            @RequestBody com.hairstudio.service.Service service) {
        return serviceService.createService(service);
    }

    // Hizmet güncelle
    @PutMapping("/{id}")
    public com.hairstudio.service.Service updateService(
            @PathVariable Long id,
            @RequestBody com.hairstudio.service.Service service) {
        return serviceService.updateService(id, service);
    }

    // Hizmet sil
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
    }
}
