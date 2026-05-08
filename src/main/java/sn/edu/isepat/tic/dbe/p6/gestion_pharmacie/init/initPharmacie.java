package sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.init;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.Entities.Pharmacie;
import sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.repository.PharmacieRepository;

@RequiredArgsConstructor
@Component
@Slf4j
@Profile("dev")
public class initPharmacie implements CommandLineRunner {
    private final PharmacieRepository repositoryPharmacie;
    @Override
    public void run(String... args) throws Exception {
        log.info("Bienvenu a la pharmacie ");
        // Pharmacie 1
        Pharmacie pharmacie = new Pharmacie();
        pharmacie.setNom("laye");
        pharmacie.setLocalite("diamniadio");
        pharmacie.setAdresse("diamniadio");
        pharmacie.setTel("334567899");
        pharmacie.setEmail("L@cisse.com");

        // Pharmacie 1
        Pharmacie pharmacie1 = new Pharmacie();
        pharmacie1.setNom("daouda diop");
        pharmacie1.setLocalite("diamniadio");
        pharmacie1.setAdresse("dakar");
        pharmacie1.setTel("334568999");
        pharmacie1.setEmail("daouda@gmail.com");

        // Pharmacie 2
        Pharmacie pharmacie2 = new Pharmacie();
        pharmacie2.setNom("fann");
        pharmacie2.setLocalite("Dakar");
        pharmacie2.setAdresse("Dakar");
        pharmacie2.setTel("334446677");
        pharmacie2.setEmail("fann@gmail.com");
        if (!repositoryPharmacie.existsByNomAndLocalite(pharmacie1.getNom(), pharmacie1.getLocalite())) {
            repositoryPharmacie.save(pharmacie1);
            log.info("Pharmacie insérée");
        } else {
            log.warn("Pharmacie déjà existante");
        }
        if (!repositoryPharmacie.existsByNomAndLocalite(pharmacie1.getNom(), pharmacie1.getLocalite())) {
            repositoryPharmacie.save(pharmacie1);
            log.info("Pharmacie insérée");
        } else {
            log.warn("Pharmacie déjà existante");
        }
        if (!repositoryPharmacie.existsByNomAndLocalite(pharmacie2.getNom(), pharmacie2.getLocalite())) {
            repositoryPharmacie.save(pharmacie2);
            log.info("Pharmacie insérée");
        } else {
            log.warn("Pharmacie déjà existante");
        }
        if (!repositoryPharmacie.existsByNomAndLocalite(pharmacie.getNom(), pharmacie.getLocalite())) {
            repositoryPharmacie.save(pharmacie);
            log.info("Pharmacie insérée");
        } else {
            log.warn("Pharmacie déjà existante");
        }
    }
}
