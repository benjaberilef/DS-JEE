package com.illef.ecoleproject.service;

import com.illef.ecoleproject.entity.Cours;
import com.illef.ecoleproject.repository.CoursRepository;
import com.illef.ecoleproject.iservice.ICoursService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursService implements ICoursService {

    private final CoursRepository coursRepository;

    public CoursService(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public Cours saveCours(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }

    @Override
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Cours non trouvé avec id " + id)
        );
    }

    @Override
    public Cours updateCours(Long id, Cours cours) {
        Cours existing = getCoursById(id);
        existing.setTitre(cours.getTitre());
        existing.setDuree(cours.getDuree());
        existing.setEnseignant(cours.getEnseignant());
        return coursRepository.save(existing);
    }

    @Override
    public void deleteCours(Long id) {
        coursRepository.deleteById(id);
    }
}
