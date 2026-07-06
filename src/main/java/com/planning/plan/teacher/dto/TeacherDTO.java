package com.planning.plan.teacher.dto;

public class TeacherDTO {

    private Long id;
    private String name;
    private String address;
    private String professionalSubject;
    private String subjectDetails;

    public TeacherDTO() {}

    public TeacherDTO(Long id, String name, String address, String professionalSubject, String subjectDetails) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.professionalSubject = professionalSubject;
        this.subjectDetails = subjectDetails;
    }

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

