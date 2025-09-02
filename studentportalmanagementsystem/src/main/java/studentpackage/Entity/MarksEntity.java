package studentpackage.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "marks_info")

public class MarksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String registerno;
    private String studentname;
    private String department;
    private String semester;
    private String subjectcode;
    private String grade;
    private String result;
    public MarksEntity(){

    }

    public MarksEntity(String registerno, String studentname, String department, String semester, String subjectcode, String grade, String result) {
        this.registerno = registerno;
        this.studentname = studentname;
        this.department = department;
        this.semester = semester;
        this.subjectcode = subjectcode;
        this.grade = grade;
        this.result = result;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRegisterno() {
        return registerno;
    }

    public void setRegisterno(String registerno) {
        this.registerno = registerno;
    }

    public String getStudentname() {
        return studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getSubjectcode() {
        return subjectcode;
    }

    public void setSubjectcode(String subjectcode) {
        this.subjectcode = subjectcode;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
