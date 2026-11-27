package sn.flux.springwebflux.web;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import sn.flux.springwebflux.DAO.SocieteRepository;
import sn.flux.springwebflux.entity.Societe;

@RestController
public class SocieteReactiveRestcontroller {

    private SocieteRepository societeRepository;

    public SocieteReactiveRestcontroller(SocieteRepository societeRepository) {
        this.societeRepository = societeRepository;
    }

    @GetMapping(value = "/societes")
    public Flux<Societe> findAll() {
        return societeRepository.findAll();
////      flux c'est du spring reactive pour retourner
///       en ensemble des resultat

    }

    @GetMapping(value = "/societes/{id}")
    public Mono<Societe> getOne(@PathVariable String id) {
        return societeRepository.findById(id);
        //// mono pour un seul element

    }
    @PostMapping("/societes")
    public Mono<Societe> save(@RequestBody Societe societe) {
        return societeRepository.save(societe);

    }

    @DeleteMapping("/societes/{id}")
    public Mono<Void> delete(@PathVariable String id) {
         return societeRepository.deleteById(id);

    }

    @PutMapping("/societes/{id}")
    public Mono<Societe> Update(@RequestBody Societe societe, @PathVariable String id) {
      societe.setId(id);
        return societeRepository.save(societe);

    }




}
