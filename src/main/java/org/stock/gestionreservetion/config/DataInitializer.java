package org.stock.gestionreservetion.config;

import org.stock.gestionreservetion.model.Utilisateur;
import org.stock.gestionreservetion.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Creer admin si n'existe pas
        if (utilisateurRepository.findByEmail("admin@hotel.com").isEmpty()) {
            Utilisateur admin = new Utilisateur();
            admin.setNom("Admin");
            admin.setPrenom("System");
            admin.setEmail("admin@hotel.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setTelephone("0600000000");
            admin.setRole("ROLE_ADMIN");
            utilisateurRepository.save(admin);
            System.out.println("Admin cree avec succes!");
        }
    }
}