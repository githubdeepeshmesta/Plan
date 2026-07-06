package com.planning.plan.teacher.repository;

import com.planning.plan.teacher.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    List<Teacher> findByProfessionalSubject(String professionalSubject);
    List<Teacher> findByNameContainingIgnoreCase(String name);
}

