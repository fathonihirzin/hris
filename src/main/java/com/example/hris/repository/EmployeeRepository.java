package com.example.hris.repository;

import com.example.hris.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    long countByJoinDateAfter(LocalDate date);
    long countByJoinDateBetween(LocalDate start, LocalDate end);

    @Query("SELECT e.position, COUNT(e) FROM Employee e GROUP BY e.position")
    List<Object[]> countByPosition();

    @Query("""
           SELECT ec.competency.name, ec.grade, COUNT(DISTINCT ec.employee.id)
           FROM EmployeeCompetency ec
           GROUP BY ec.competency.name, ec.grade
           ORDER BY ec.competency.name ASC, ec.grade ASC
           """)
    List<Object[]> countByCompetencyAndGrade();
}