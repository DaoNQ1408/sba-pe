package com.daonq.sbafe.conponent;

import com.daonq.sbafe.entity.Flower;
import com.daonq.sbafe.entity.FlowerFamily;
import com.daonq.sbafe.entity.SystemAccount;
import com.daonq.sbafe.enums.Role;
import com.daonq.sbafe.enums.WateringNeeds;
import com.daonq.sbafe.repository.FlowerFamilyRepository;
import com.daonq.sbafe.repository.FlowerRepository;
import com.daonq.sbafe.repository.SystemAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SystemAccountRepository systemAccountRepository;
    private final FlowerFamilyRepository flowerFamilyRepository;
    private final FlowerRepository flowerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Seed System Accounts if table is empty
        if (systemAccountRepository.count() == 0) {
            SystemAccount admin = SystemAccount.builder()
                    .username("admin")
                    .email("admin@globalflower.com")
                    .password(passwordEncoder.encode("@311"))
                    .role(Role.ADMINISTRATOR) // 1 in spec
                    .isActive(true)
                    .build();

            SystemAccount moderator = SystemAccount.builder()
                    .username("modjose")
                    .email("joae@globalflower.com")
                    .password(passwordEncoder.encode("@321"))
                    .role(Role.MODERATOR) // 2 in spec
                    .isActive(true)
                    .build();

            SystemAccount member = SystemAccount.builder()
                    .username("dev_ops")
                    .email("dev@globalflower.com")
                    .password(passwordEncoder.encode("@331"))
                    .role(Role.MEMBER) // 3 in spec
                    .isActive(true)
                    .build();
            systemAccountRepository.saveAll(List.of(admin, moderator, member));
        }

        // Seed Flower Families if table is empty
        if (flowerFamilyRepository.count() == 0) {
            FlowerFamily rosaceae = FlowerFamily.builder()
                    .familyName("Rosaceae")
                    .description("The rose family, includes roses, strawberries, and apples.")
                    .numberOfSpecies(2830)
                    .build();

            FlowerFamily asteraceae = FlowerFamily.builder()
                    .familyName("Asteraceae")
                    .description("The aster family, includes sunflowers, daisies, and chrysanthemums.")
                    .numberOfSpecies(32000)
                    .build();

            FlowerFamily lamiaceae = FlowerFamily.builder()
                    .familyName("Lamiaceae")
                    .description("The mint family, includes lavender, basil, and rosemary.")
                    .numberOfSpecies(7800)
                    .build();
            flowerFamilyRepository.saveAll(List.of(rosaceae, asteraceae, lamiaceae));

            // Seed Flowers (depends on families)
            if (flowerRepository.count() == 0) {
                Flower rose = Flower.builder()
                        .commonName("Rose")
                        .scientificName("Rosa indica")
                        .flowerFamily(rosaceae)
                        .color("Red")
                        .bloomSeason("Spring, Summer")
                        .wateringNeeds(WateringNeeds.Medium)
                        .medicinalUses("Used in skincare and relaxation therapies.")
                        .build();

                Flower sunflower = Flower.builder()
                        .commonName("Sunflower")
                        .scientificName("Helianthus annuus")
                        .flowerFamily(asteraceae)
                        .color("Yellow")
                        .bloomSeason("Summer")
                        .wateringNeeds(WateringNeeds.Low)
                        .medicinalUses("Produces sunflower oil, beneficial for heart health.")
                        .build();

                flowerRepository.saveAll(List.of(rose, sunflower));
            }
        }
    }
}
