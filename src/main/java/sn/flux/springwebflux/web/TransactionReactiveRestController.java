package sn.flux.springwebflux.web;

import org.springframework.aop.framework.ProxyConfig;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import sn.flux.springwebflux.DAO.SocieteRepository;
import sn.flux.springwebflux.DAO.TransactionRepository;
import sn.flux.springwebflux.entity.Societe;
import sn.flux.springwebflux.entity.Transaction;

import java.awt.*;

@RestController
public class TransactionReactiveRestController {

    private TransactionRepository transactionRepository;

    private SocieteRepository societeRepository;


    public TransactionReactiveRestController(TransactionRepository transactionRepository, SocieteRepository societeRepository) {
        this.transactionRepository = transactionRepository;
        this.societeRepository = societeRepository;
    }

    @GetMapping(value = "/transactions")
    public Flux<Transaction> findAll(){
        return transactionRepository.findAll();
    }

    @GetMapping(value = "/transactions/{id}")
    public Mono<Transaction> getOne(@PathVariable String id){
        return transactionRepository.findById(id);
    }

    @PostMapping("/transactions")
    public Mono<Transaction> save(@RequestBody Transaction transaction){
        return transactionRepository.save(transaction);
    }


    @DeleteMapping(value = "/transactions/{id}")
    public Mono<Void> delete(@PathVariable String id){
        return transactionRepository.deleteById(id);
    }


    @PutMapping("/transactions/{id}")
    public Mono<Transaction> update(@RequestBody Transaction transaction, @PathVariable String id){
        transaction.setId(id);
        return transactionRepository.save(transaction);
    }


    @GetMapping(value = "/streamTransactions",produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
    public Flux<Transaction> streamTransaction(){
        return transactionRepository.findAll(); /// au lieu de List c'est flux pour retourner une liste de resultat.
    }


    @GetMapping(value = "/transactionsBySociete/{id}")
    public Flux<Transaction> transactionBySoc(@PathVariable String id){
        Societe societe = new Societe();
        societe.setId(id);
        return transactionRepository.findBySociete(societe);
    }
}
