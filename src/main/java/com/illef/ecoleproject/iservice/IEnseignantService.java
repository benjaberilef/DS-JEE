package com.illef.ecoleproject.iservice;

import com.illef.ecoleproject.entity.Enseignant;
import java.util.List;

public interface IEnseignantService {
    Enseignant saveEnseignant(Enseignant enseignant);
    List<Enseignant> getAllEnseignants();
    Enseignant getEnseignantById(Long id);
    Enseignant updateEnseignant(Long id, Enseignant enseignant);
    void deleteEnseignant(Long id);
}
