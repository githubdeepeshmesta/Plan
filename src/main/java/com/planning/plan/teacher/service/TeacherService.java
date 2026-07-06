package com.planning.plan.teacher.service;

import com.planning.plan.teacher.dto.TeacherDTO;

import java.util.List;

public interface TeacherService {
    TeacherDTO createTeacher(TeacherDTO teacherDTO);
    TeacherDTO getTeacherById(Long id);
    List<TeacherDTO> getAllTeachers();
    TeacherDTO updateTeacher(Long id, TeacherDTO teacherDTO);
    void deleteTeacher(Long id);
    List<TeacherDTO> getTeachersBySubject(String subject);
    List<TeacherDTO> searchTeachersByName(String name);
}

