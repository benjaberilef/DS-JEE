package com.illef.ecoleproject.iservice;

import com.illef.ecoleproject.entity.Etudiant;
import java.util.List;

public interface IEtudiantService {
    Etudiant saveEtudiant(Etudiant etudiant);
    List<Etudiant> getAllEtudiants();
    Etudiant getEtudiantById(Long id);
    Etudiant updateEtudiant(Long id, Etudiant etudiant);
    void deleteEtudiant(Long id);
}
