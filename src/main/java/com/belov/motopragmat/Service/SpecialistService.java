package com.belov.motopragmat.Service;


import com.belov.motopragmat.Model.Specialist;
import com.belov.motopragmat.Repo.SpecialistRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpecialistService {

    private final SpecialistRepository specialistRepository;

    public SpecialistService(SpecialistRepository specialistRepository) {
        this.specialistRepository = specialistRepository;
    }

    public List<Specialist> findAllSpecialists() {
        return specialistRepository.findAll();
    }

    public void saveSpecialist(Specialist specialist) {
        specialistRepository.save(specialist);
    }
}


