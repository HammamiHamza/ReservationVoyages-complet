package com.Voyaga.ReservationVoyage.config;

import com.Voyaga.ReservationVoyage.model.Role;
import com.Voyaga.ReservationVoyage.model.User;
import com.Voyaga.ReservationVoyage.model.Voyage;
import com.Voyaga.ReservationVoyage.repository.UserRepository;
import com.Voyaga.ReservationVoyage.repository.VoyageRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Au démarrage : crée un compte ADMIN (si app.admin.email et app.admin.password sont définis)
 * et quelques voyages de démonstration (si app.seed.enabled=true et que la table est vide).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final VoyageRepository voyageRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Value("${app.seed.enabled:false}")
    private boolean seedEnabled;

    public DataInitializer(UserRepository userRepository,
                           VoyageRepository voyageRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.voyageRepository = voyageRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        createAdminIfNeeded();
        if (seedEnabled) {
            seedVoyagesIfEmpty();
        }
    }

    private void createAdminIfNeeded() {
        if (adminEmail.isBlank() || adminPassword.isBlank()) {
            return;
        }
        String email = adminEmail.trim().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            return;
        }
        User admin = new User();
        admin.setFullName("Administrateur");
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setRole(Role.ADMIN);
        userRepository.save(admin);
    }

    private void seedVoyagesIfEmpty() {
        if (voyageRepository.count() > 0) {
            return;
        }
        LocalDate today = LocalDate.now();
        voyageRepository.save(voyage("Paris, France", "Une semaine entre musées, Seine et gastronomie.",
                today.plusDays(30), today.plusDays(37), "1250.00", 20));
        voyageRepository.save(voyage("Istanbul, Turquie", "Bazars, mosquées et croisière sur le Bosphore.",
                today.plusDays(45), today.plusDays(52), "980.00", 15));
        voyageRepository.save(voyage("Rome, Italie", "Colisée, Vatican et cuisine italienne authentique.",
                today.plusDays(60), today.plusDays(66), "1100.00", 12));
        voyageRepository.save(voyage("Djerba, Tunisie", "Plages, médina d'Houmt Souk et détente au soleil.",
                today.plusDays(20), today.plusDays(27), "650.00", 30));
        voyageRepository.save(voyage("Dubaï, Émirats arabes unis", "Gratte-ciel, désert et shopping de luxe.",
                today.plusDays(90), today.plusDays(97), "2100.00", 10));
    }

    private Voyage voyage(String destination, String description, LocalDate departure,
                          LocalDate returnDate, String price, int seats) {
        Voyage v = new Voyage();
        v.setDestination(destination);
        v.setDescription(description);
        v.setDepartureDate(departure);
        v.setReturnDate(returnDate);
        v.setPrice(new BigDecimal(price));
        v.setAvailableSeats(seats);
        return v;
    }
}
