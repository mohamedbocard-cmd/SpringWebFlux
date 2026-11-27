package sn.flux.springwebflux.DAO;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.stereotype.Repository;
import sn.flux.springwebflux.entity.Societe;
@Repository
public interface SocieteRepository extends ReactiveMongoRepository<Societe,String> {
}
