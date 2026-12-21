package ch.escalade.inscriptions.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ch.escalade.inscriptions.service.InscriptionService;
import ch.escalade.inscriptions.web.dto.InscriptionDto;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    @Autowired
    private InscriptionService inscriptionService;

    @GetMapping("/{id}")
    public InscriptionDto detail(@PathVariable("id") Long id) {
        return DtoMapper.toDto(inscriptionService.trouver(id));
    }

    @PostMapping("/{id}/confirmation")
    public InscriptionDto confirmerPaiement(@PathVariable("id") Long id) {
        return DtoMapper.toDto(inscriptionService.confirmerPaiement(id));
    }

    @DeleteMapping("/{id}")
    public InscriptionDto annuler(@PathVariable("id") Long id) {
        return DtoMapper.toDto(inscriptionService.annuler(id));
    }
}
