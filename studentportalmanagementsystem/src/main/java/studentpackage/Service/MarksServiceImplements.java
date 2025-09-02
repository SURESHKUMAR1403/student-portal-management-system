package studentpackage.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studentpackage.DTO.MarksDTO;
import studentpackage.Entity.MarksEntity;
import studentpackage.Repository.MarksRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MarksServiceImplements implements MarksService{
    @Autowired
    private MarksRepository callthequery1;
    @Override
    public MarksEntity markslogic(MarksDTO marksDTO){
        MarksEntity savethedata1=new MarksEntity(marksDTO.getRegisterno(),
                marksDTO.getStudentname(),
                marksDTO.getDepartment(),
                marksDTO.getSemester(),
                marksDTO.getSubjectcode(),
                marksDTO.getGrade(),
                marksDTO.getResult());
        return callthequery1.save(savethedata1);
    }
    @Override
    public List<MarksDTO> Displaymarkslogic(String registerid){
        List<MarksEntity> getthedata=callthequery1.findByRegisterno(registerid);
        List<MarksDTO> transfer=new ArrayList<>();
        for(MarksEntity getdatas:getthedata){
            MarksDTO setdata=new MarksDTO();
            setdata.setId(getdatas.getId());
            setdata.setRegisterno(getdatas.getRegisterno());
            setdata.setStudentname(getdatas.getStudentname());
            setdata.setDepartment(getdatas.getDepartment());
            setdata.setSemester(getdatas.getSemester());
            setdata.setSubjectcode(getdatas.getSubjectcode());
            setdata.setGrade(getdatas.getGrade());
            setdata.setResult(getdatas.getResult());
            transfer.add(setdata);
        }
        return transfer;
    }
    @Override
    public String updatemarkslogic(MarksDTO getdata){
        Optional<MarksEntity> check= callthequery1.findById(getdata.getId());
        if (check.isPresent()){
            MarksEntity setdata=check.get();
            setdata.setRegisterno(getdata.getRegisterno());
            setdata.setStudentname(getdata.getStudentname());
            setdata.setDepartment(getdata.getDepartment());
            setdata.setSemester(getdata.getSemester());
            setdata.setSubjectcode(getdata.getSubjectcode());
            setdata.setGrade(getdata.getGrade());
            setdata.setResult(getdata.getResult());
            callthequery1.save(setdata);
            return "Mark updated";
        }
        else {
            return "Mark was not updated ";
        }
    }
    @Override
    public String Deletemarklogic(Long id){
        Optional<MarksEntity> check=callthequery1.findById(id);
        if (check.isPresent()){
            callthequery1.deleteById(id);
            return "Mark was deleted";
        }
        else {
            return "Mark was not deleted";
        }
    }
}
