package isep.edu.sn.gestion.tache.repository;


import isep.edu.sn.gestion.tache.model.Tache;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TacheRepository extends JpaRepository<Tache, Long> {
}
