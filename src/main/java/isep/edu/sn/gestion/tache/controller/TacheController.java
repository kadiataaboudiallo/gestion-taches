package isep.edu.sn.gestion.tache.controller;

import isep.edu.sn.gestion.tache.model.Tache;
import isep.edu.sn.gestion.tache.service.TacheService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/taches")
public class TacheController {

    private final TacheService tacheService;

    public TacheController(TacheService tacheService) {
        this.tacheService = tacheService;
    }

    @GetMapping
    public List<Tache> getAllTaches() {
        return tacheService.getAllTaches();
    }

    @GetMapping("/{id}")
    public Tache getTache(@PathVariable Long id) {
        return tacheService.getTacheById(id);
    }

    @PostMapping
    public Tache createTache(@RequestBody Tache tache) {
        if (tache.getDateCreation() == null) {
            tache.setDateCreation(LocalDate.now());
        }
        return tacheService.createTache(tache);
    }
    @PutMapping("/{id}")
    public Tache updateTache(@PathVariable Long id, @RequestBody Tache tacheDetails) {
        Tache tache = tacheService.getTacheById(id);
        if (tache != null) {
            tache.setTitre(tacheDetails.getTitre());
            tache.setDescription(tacheDetails.getDescription());
            tache.setDateCreation(tacheDetails.getDateCreation() != null ?
                    tacheDetails.getDateCreation() : tache.getDateCreation());
            return tacheService.createTache(tache);
        }
        return null; 
    }
    @DeleteMapping("/{id}")
    public void deleteTache(@PathVariable Long id) {
        tacheService.deleteTache(id);
    }
}