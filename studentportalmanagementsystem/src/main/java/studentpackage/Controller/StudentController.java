package studentpackage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import studentpackage.DTO.StudentDTO;
import studentpackage.Entity.StudentEntity;
import studentpackage.Service.StudentService;
@CrossOrigin
@RestController
public class StudentController {
    @Autowired
    private StudentService calltheservicelogic;
    @PostMapping("/register")
    public StudentEntity register(@RequestBody StudentDTO callthefrontend){
        return calltheservicelogic.Registerlogic(callthefrontend);
    }
    @PostMapping("/Login")
    public ResponseEntity<String> Login(@RequestBody StudentDTO calltheforntend){
        System.out.println(calltheservicelogic.Loginlogic(calltheforntend.getRegisterno(),calltheforntend.getDob()));
        if (calltheservicelogic.Loginlogic(calltheforntend.getRegisterno(),calltheforntend.getDob())){
            return ResponseEntity.ok("login successful");
        }
        else {
            return ResponseEntity.ok("login failed");
        }
    }
}
