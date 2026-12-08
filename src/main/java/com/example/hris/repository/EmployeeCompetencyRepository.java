package com.example.hris.repository;

import com.example.hris.model.entity.EmployeeCompetency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EmployeeCompetencyRepository extends JpaRepository<EmployeeCompetency, Long> {

    @Modifying
    @Query("DELETE FROM EmployeeCompetency ec WHERE ec.competency.id = :competencyId")
    int deleteAllByCompetencyId(@Param("competencyId") Long competencyId);

    @Query("""
           SELECT ec FROM EmployeeCompetency ec
           JOIN FETCH ec.employee
           WHERE ec.competency.id = :competencyId
           ORDER BY ec.employee.name ASC
           """)
    List<EmployeeCompetency> findByCompetencyIdWithEmployee(@Param("competencyId") Long competencyId);
}
