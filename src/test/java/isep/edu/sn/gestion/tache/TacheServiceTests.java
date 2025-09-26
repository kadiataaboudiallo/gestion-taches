package isep.edu.sn.gestion.tache;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import java.util.List;

import isep.edu.sn.gestion.tache.service.TacheService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import isep.edu.sn.gestion.tache.model.Tache;

@SpringBootTest
public class TacheServiceTests {

    @Autowired
    private TacheService tacheService;

    @Test
    public void testCreateTache() {
        Tache tache = new Tache();
        tache.setTitre("Nouvelle tâche");
        tache.setDescription("Description de la nouvelle tâche");
        tache.setDateCreation(LocalDate.now());
        Tache saved = tacheService.createTache(tache);
        assertNotNull(saved.getId());
        assertEquals("Nouvelle tâche", saved.getTitre());
    }

    @Test
    public void testGetAllTaches() {
        List<Tache> taches = tacheService.getAllTaches();
        assertNotNull(taches);
    }

    @Test
    public void testDeleteTache() {
        Tache tache = new Tache();
        tache.setTitre("Tâche à supprimer");
        tache.setDescription("Description de la tâche à supprimer");
        tache.setDateCreation(LocalDate.now());
        tache = tacheService.createTache(tache);
        tacheService.deleteTache(tache.getId());
        List<Tache> taches = tacheService.getAllTaches();
        assertFalse(taches.contains(tache));
    }
}