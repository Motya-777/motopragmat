package com.belov.motopragmat.Service;

import com.belov.motopragmat.Model.Service;
import com.belov.motopragmat.Repo.ServiceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public List<Service> findAllServices() {
        return serviceRepository.findAll();
    }

    public void saveService(Service service) {
        serviceRepository.save(service);
    }
}



