package sn.flux.springwebflux;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScans;
import sn.flux.springwebflux.DAO.SocieteRepository;
import sn.flux.springwebflux.DAO.TransactionRepository;
import sn.flux.springwebflux.entity.Societe;
import sn.flux.springwebflux.entity.Transaction;

import java.time.Instant;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringWebFluxApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringWebFluxApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(SocieteRepository societeRepository, TransactionRepository transactionRepository) {
        return args -> {
            Stream.of("SG", "BMC", "BPM", "AXA").forEach(s -> {
                societeRepository.save(new Societe(s, s, 100 + Math.random() * 900))/// multiplie le nombre aleatoire par 900,On obtient donc un nombre entre 100 et 1000 (1000 exclu).
                        .subscribe(soc -> {
                            System.out.println(soc.toString());
                        });
            });
            transactionRepository.deleteAll().subscribe(null, null, () -> {
                Stream.of("SG", "BPM", "BMCI", "AXA").forEach(s -> {
                    societeRepository.findById(s).subscribe(soc -> {
                        for (int i = 0; i < 10; i++) {
                            Transaction transaction = new Transaction();
                            transaction.setInstant(Instant.now());
                            transaction.setSociete(soc);
                            transaction.setPrice(soc.getPrice() * (1 + (Math.random() * 12 - 6) / 100));
                            transactionRepository.save(transaction).subscribe(t -> {
                                System.out.println(t.toString());
                            });
                        }
                    });


                });
            });
        };
    }
}