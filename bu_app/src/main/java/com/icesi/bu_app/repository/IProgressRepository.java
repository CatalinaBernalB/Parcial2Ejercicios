package com.icesi.bu_app.repository;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icesi.bu_app.model.Progress;

@Repository
public interface IProgressRepository extends JpaRepository<Progress, Integer> {

    List<Progress> findByTraineeCode(Integer traineeCode);
    List<Progress> findByStressLevelId(Integer stressLevelId);
    List<Progress> findByProgressTypeId(Integer progressTypeId);
    List<Progress> findByTraineeCodeAndStressLevelId(Integer traineeCode, Integer stressLevelId);

    // Buscar progreso por trainee y progress type
    List<Progress> findByTraineeCodeAndProgressTypeId(Integer traineeCode, Integer progressTypeId);

    //Me falta el findUserByID, me estaba generando errores y no lo pude solucionar
}
