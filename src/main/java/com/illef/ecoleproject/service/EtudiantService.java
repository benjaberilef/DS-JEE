package com.illef.ecoleproject.service;

import com.illef.ecoleproject.entity.Etudiant;
import com.illef.ecoleproject.repository.EtudiantRepository;
import com.illef.ecoleproject.iservice.IEtudiantService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EtudiantService implements IEtudiantService {

    private final EtudiantRepository etudiantRepository;

    public EtudiantService(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }

    @Override
    public Etudiant saveEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant getEtudiantById(Long id) {
        return etudiantRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Etudiant non trouvé avec id " + id)
        );
    }

    @Override
    public Etudiant updateEtudiant(Long id, Etudiant etudiant) {
        Etudiant existing = getEtudiantById(id);
        existing.setNom(etudiant.getNom());
        existing.setPrenom(etudiant.getPrenom());
        existing.setEmail(etudiant.getEmail());
        return etudiantRepository.save(existing);
    }

    @Override
    public void deleteEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }
}
