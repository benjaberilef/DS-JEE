package com.illef.ecoleproject.service;

import com.illef.ecoleproject.entity.Enseignant;
import com.illef.ecoleproject.repository.EnseignantRepository;
import com.illef.ecoleproject.iservice.IEnseignantService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnseignantService implements IEnseignantService {

    private final EnseignantRepository enseignantRepository;

    public EnseignantService(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }

    @Override
    public Enseignant saveEnseignant(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    @Override
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }

    @Override
    public Enseignant getEnseignantById(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant non trouvé avec id " + id));
    }

    @Override
    public Enseignant updateEnseignant(Long id, Enseignant enseignant) {
        Enseignant existing = getEnseignantById(id);
        existing.setNom(enseignant.getNom());
        existing.setSpecialite(enseignant.getSpecialite());
        return enseignantRepository.save(existing);
    }

    @Override
    public void deleteEnseignant(Long id) {
        enseignantRepository.deleteById(id);
    }
}
