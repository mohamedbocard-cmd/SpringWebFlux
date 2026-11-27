package sn.flux.springwebflux.DAO;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;
import sn.flux.springwebflux.entity.Societe;
import sn.flux.springwebflux.entity.Transaction;
@Repository
public interface TransactionRepository extends ReactiveMongoRepository<Transaction,String> {
    public Flux<Transaction> findBySociete(@RequestBody Societe societe);
}

