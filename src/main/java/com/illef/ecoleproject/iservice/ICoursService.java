package com.illef.ecoleproject.iservice;

import com.illef.ecoleproject.entity.Cours;
import java.util.List;

public interface ICoursService {
    Cours saveCours(Cours cours);
    List<Cours> getAllCours();
    Cours getCoursById(Long id);
    Cours updateCours(Long id, Cours cours);
    void deleteCours(Long id);
}
