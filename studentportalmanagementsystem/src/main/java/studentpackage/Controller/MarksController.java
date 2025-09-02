package studentpackage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import studentpackage.DTO.MarksDTO;
import studentpackage.Entity.MarksEntity;
import studentpackage.Service.MarksService;

import java.util.List;

@CrossOrigin
@RestController
public class MarksController {
    @Autowired
    private MarksService calltheservicelogic1;
    @PostMapping("/marks")
    public MarksEntity marks(@RequestBody MarksDTO marksDTO){
        return calltheservicelogic1.markslogic(marksDTO);
    }
    @GetMapping("/displayMarks/{registerno}")
    public List<MarksDTO> DislayMarksinformation(@PathVariable(name = "registerno")String registerno){
        return calltheservicelogic1.Displaymarkslogic(registerno);
    }
    @PutMapping("/updatemarks")
    public ResponseEntity<String> updatemarks(@RequestBody MarksDTO getdata){
        String response=calltheservicelogic1.updatemarkslogic(getdata);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/deletemarks/{id}")
    public ResponseEntity<String> deletemarks(@PathVariable(name = "id") Long id){
        String response=calltheservicelogic1.Deletemarklogic(id);
        return ResponseEntity.ok(response);
    }
}
