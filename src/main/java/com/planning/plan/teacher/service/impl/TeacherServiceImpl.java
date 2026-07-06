package com.planning.plan.teacher.service.impl;

import com.planning.plan.teacher.dto.TeacherDTO;
import com.planning.plan.teacher.entity.Teacher;
import com.planning.plan.teacher.repository.TeacherRepository;
import com.planning.plan.teacher.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    private static final Logger logger = LoggerFactory.getLogger(TeacherServiceImpl.class);

    private TeacherDTO mapToDTO(Teacher teacher) {
        return new TeacherDTO(
                teacher.getId(),
                teacher.getName(),
                teacher.getAddress(),
                teacher.getProfessionalSubject(),
                teacher.getSubjectDetails()
        );
    }

    private Teacher mapToEntity(TeacherDTO dto) {
        Teacher teacher = new Teacher();
        teacher.setName(dto.getName());
        teacher.setAddress(dto.getAddress());
        teacher.setProfessionalSubject(dto.getProfessionalSubject());
        teacher.setSubjectDetails(dto.getSubjectDetails());
        return teacher;
    }

    @Override
    public TeacherDTO createTeacher(TeacherDTO teacherDTO) {
        return mapToDTO(teacherRepository.save(mapToEntity(teacherDTO)));
    }

    @Override
    public TeacherDTO getTeacherById(Long id) {
        return mapToDTO(teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id)));
    }

    @Override
    public List<TeacherDTO> getAllTeachers() {
        return teacherRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public TeacherDTO updateTeacher(Long id, TeacherDTO teacherDTO) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        teacher.setName(teacherDTO.getName());
        teacher.setAddress(teacherDTO.getAddress());
        teacher.setProfessionalSubject(teacherDTO.getProfessionalSubject());
        teacher.setSubjectDetails(teacherDTO.getSubjectDetails());
        return mapToDTO(teacherRepository.save(teacher));
    }

    @Override
    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new RuntimeException("Teacher not found with id: " + id);
        }
        teacherRepository.deleteById(id);
    }

    @Override
    public List<TeacherDTO> getTeachersBySubject(String subject) {
        return teacherRepository.findByProfessionalSubject(subject).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public List<TeacherDTO> searchTeachersByName(String name) {
        return teacherRepository.findByNameContainingIgnoreCase(name).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public void testFindByProfessionalSubject(String subject) {
        logger.info("Testing repository with subject: {}", subject);
        List<Teacher> teachers = teacherRepository.findByProfessionalSubject(subject);
        if (teachers.isEmpty()) {
            logger.info("No teachers found for subject: {}", subject);
        } else {
            teachers.forEach(teacher -> logger.info("Found teacher: {}", teacher));
        }
    }
}
