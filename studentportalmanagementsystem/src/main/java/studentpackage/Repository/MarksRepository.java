package studentpackage.Repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import studentpackage.Entity.MarksEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface MarksRepository extends JpaRepository<MarksEntity,Long> {
    List<MarksEntity> findByRegisterno(String registerno);
   // Optional<MarksEntity> findById(Long id);
    @Transactional
    void  deleteById(Long id);
}
