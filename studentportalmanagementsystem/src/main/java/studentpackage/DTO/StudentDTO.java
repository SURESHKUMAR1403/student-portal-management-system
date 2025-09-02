package studentpackage.DTO;

public class StudentDTO {
    private String registerno;
    private String studentname;
    private String dob;
    private String department;
    private String year;
    private String collegename;
    public StudentDTO(){

    }

    public StudentDTO(String registerno, String studentname, String dob, String department, String year, String collegename) {
        this.registerno = registerno;
        this.studentname = studentname;
        this.dob = dob;
        this.department = department;
        this.year = year;
        this.collegename = collegename;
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

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getCollegename() {
        return collegename;
    }

    public void setCollegename(String collegename) {
        this.collegename = collegename;
    }
}
