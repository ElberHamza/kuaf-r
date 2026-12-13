
package com.hairstudio.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    // Bütün hizmetleri listele
    public List<com.hairstudio.service.Service> getAllServices() {
        return serviceRepository.findAll();
    }

    // ID ile hizmet getir
    public com.hairstudio.service.Service getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hizmet bulunamadı: " + id));
    }

    // Yeni hizmet ekle
    public com.hairstudio.service.Service createService(com.hairstudio.service.Service service) {
        return serviceRepository.save(service);
    }

    // Hizmet güncelle
    public com.hairstudio.service.Service updateService(Long id, com.hairstudio.service.Service updatedService) {
        com.hairstudio.service.Service existingService = getServiceById(id);

        existingService.setName(updatedService.getName());
        existingService.setDescription(updatedService.getDescription());
        existingService.setPrice(updatedService.getPrice());
        existingService.setDuration(updatedService.getDuration());
        existingService.setActive(updatedService.getActive());

        return serviceRepository.save(existingService);
    }

    // Hizmet sil
    public void deleteService(Long id) {
        serviceRepository.delete(getServiceById(id));
    }
}
