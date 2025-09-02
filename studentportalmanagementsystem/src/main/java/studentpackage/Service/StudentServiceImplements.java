package studentpackage.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studentpackage.DTO.StudentDTO;
import studentpackage.Entity.StudentEntity;
import studentpackage.Repository.StudentRepository;

import java.util.Optional;

@Service
public class StudentServiceImplements implements StudentService{
    @Autowired
    private StudentRepository callthequery;

    @Override
    public StudentEntity Registerlogic(StudentDTO callthedata){
        StudentEntity savethedata=new StudentEntity(callthedata.getRegisterno(),
                callthedata.getStudentname(),
                callthedata.getDob(),
                callthedata.getDepartment(),
                callthedata.getYear(),
                callthedata.getCollegename());
        return callthequery.save(savethedata);
    }
    @Override
    public boolean Loginlogic(String registerno,String dob){
        Optional<StudentEntity> check=callthequery.findByRegisternoAndDob(registerno,dob);
        return check.isPresent();
    }
}
