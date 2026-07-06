package com.planning.plan.teacher.controller;

import com.planning.plan.common.util.DecoderUtil;
import com.planning.plan.teacher.dto.TeacherDTO;
import com.planning.plan.teacher.service.TeacherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    private static final Logger logger = LoggerFactory.getLogger(TeacherController.class);

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public ResponseEntity<TeacherDTO> createTeacher(@RequestBody TeacherDTO teacherDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teacherService.createTeacher(teacherDTO));
    }

    @GetMapping
    public ResponseEntity<List<TeacherDTO>> getAllTeachers() {
        return ResponseEntity.ok(teacherService.getAllTeachers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDTO> getTeacherById(@PathVariable String id) {
        String decodedId = DecoderUtil.decode(id);
        Long teacherId = Long.parseLong(decodedId);
        return ResponseEntity.ok(teacherService.getTeacherById(teacherId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> updateTeacher(@PathVariable String id, @RequestBody TeacherDTO teacherDTO) {
        String decodedId = DecoderUtil.decode(id);
        Long teacherId = Long.parseLong(decodedId);
        return ResponseEntity.ok(teacherService.updateTeacher(teacherId, teacherDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTeacher(@PathVariable String id) {
        String decodedId = DecoderUtil.decode(id);
        Long teacherId = Long.parseLong(decodedId);
        teacherService.deleteTeacher(teacherId);
        return ResponseEntity.ok("Teacher deleted successfully.");
    }

    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<TeacherDTO>> getBySubject(@PathVariable String subject) {
        String decodedSubject = DecoderUtil.decode(subject);
        return ResponseEntity.ok(teacherService.getTeachersBySubject(decodedSubject));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TeacherDTO>> searchByName(@RequestParam String name) {
        String decodedName = DecoderUtil.decode(name);
        return ResponseEntity.ok(teacherService.searchTeachersByName(decodedName));
    }
}
