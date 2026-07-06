package com.planning.plan.teacher.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "teacher")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String address;

    @Column(name = "professional_subject", nullable = false)
    private String professionalSubject;

    @Column(name = "subject_details")
    private String subjectDetails;

    public Teacher() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getProfessionalSubject() { return professionalSubject; }
    public void setProfessionalSubject(String professionalSubject) { this.professionalSubject = professionalSubject; }

    public String getSubjectDetails() { return subjectDetails; }
    public void setSubjectDetails(String subjectDetails) { this.subjectDetails = subjectDetails; }
}

