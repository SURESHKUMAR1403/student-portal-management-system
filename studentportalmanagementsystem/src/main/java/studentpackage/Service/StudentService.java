package studentpackage.Service;

import studentpackage.DTO.StudentDTO;
import studentpackage.Entity.StudentEntity;

public interface StudentService {
    public StudentEntity Registerlogic(StudentDTO callthedata);
    public boolean Loginlogic(String registerno,String dob);
}
