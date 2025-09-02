package studentpackage.Service;

import studentpackage.DTO.MarksDTO;
import studentpackage.Entity.MarksEntity;

import java.util.List;

public interface MarksService {
    public MarksEntity markslogic(MarksDTO marksDTO);
    public List<MarksDTO> Displaymarkslogic(String registerid);
    public String updatemarkslogic(MarksDTO getdata);
    public String Deletemarklogic(Long id);
}
