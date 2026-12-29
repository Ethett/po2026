package pl.festiwal.festival_manager.config;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import pl.festiwal.festival_manager.accreditation.AccessDecision;
import pl.festiwal.festival_manager.accreditation.AccessLog;
import pl.festiwal.festival_manager.accreditation.AccessLogRepository;
import pl.festiwal.festival_manager.accreditation.AccessZone;
import pl.festiwal.festival_manager.accreditation.AccessZoneRepository;
import pl.festiwal.festival_manager.accreditation.AccreditationBadge;
import pl.festiwal.festival_manager.accreditation.AccreditationBadgeRepository;
import pl.festiwal.festival_manager.accreditation.ZoneType;
import pl.festiwal.festival_manager.lineup.Artist;
import pl.festiwal.festival_manager.lineup.ArtistRepository;
import pl.festiwal.festival_manager.lineup.Festival;
import pl.festiwal.festival_manager.lineup.FestivalRepository;
import pl.festiwal.festival_manager.lineup.PerformanceSlot;
import pl.festiwal.festival_manager.lineup.PerformanceSlotRepository;
import pl.festiwal.festival_manager.lineup.SlotStatus;
import pl.festiwal.festival_manager.lineup.Stage;
import pl.festiwal.festival_manager.lineup.StageRepository;
import pl.festiwal.festival_manager.lineup.TechnicalRider;
import pl.festiwal.festival_manager.user.Person;
import pl.festiwal.festival_manager.user.PersonCategory;
import pl.festiwal.festival_manager.user.PersonRepository;
import pl.festiwal.festival_manager.user.Role;
import pl.festiwal.festival_manager.user.UserAccount;
import pl.festiwal.festival_manager.user.UserAccountRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final PersonRepository personRepository;
    private final UserAccountRepository userAccountRepository;
    private final FestivalRepository festivalRepository;
    private final StageRepository stageRepository;
    private final ArtistRepository artistRepository;
    private final PerformanceSlotRepository performanceSlotRepository;
    private final AccessZoneRepository accessZoneRepository;
    private final AccreditationBadgeRepository badgeRepository;
    private final AccessLogRepository accessLogRepository;

    public DataInitializer(
            PersonRepository personRepository,
            UserAccountRepository userAccountRepository,
            FestivalRepository festivalRepository,
            StageRepository stageRepository,
            ArtistRepository artistRepository,
            PerformanceSlotRepository performanceSlotRepository,
            AccessZoneRepository accessZoneRepository,
            AccreditationBadgeRepository badgeRepository,
            AccessLogRepository accessLogRepository
    ) {
        this.personRepository = personRepository;
        this.userAccountRepository = userAccountRepository;
        this.festivalRepository = festivalRepository;
        this.stageRepository = stageRepository;
        this.artistRepository = artistRepository;
        this.performanceSlotRepository = performanceSlotRepository;
        this.accessZoneRepository = accessZoneRepository;
        this.badgeRepository = badgeRepository;
        this.accessLogRepository = accessLogRepository;
    }

    @Override
    public void run(String... args) {
        if (festivalRepository.count() > 0) {
            return;
        }

        log.info("Ładowanie danych startowych w pamięci...");
        String defaultPassword = "haslo123";

        // 1. Osoby i konta dla 6 ról w systemie
        Person bookerPerson = personRepository.save(new Person("Anna", "Nowak", "+48 501 100 100", PersonCategory.MANAGER));
        Person managerPerson = personRepository.save(new Person("Marek", "Kowalski", "+48 501 200 200", PersonCategory.MANAGER));
        Person soundEngineer = personRepository.save(new Person("Piotr", "Zieliński", "+48 501 300 300", PersonCategory.SOUND_ENGINEER));
        Person photographerPerson = personRepository.save(new Person("Karolina", "Wiśniewska", "+48 501 400 400", PersonCategory.PHOTOGRAPHER));
        Person accredPerson = personRepository.save(new Person("Tomasz", "Wójcik", "+48 501 500 500", PersonCategory.MANAGER));
        Person securityPerson = personRepository.save(new Person("Robert", "Lewandowski", "+48 501 600 600", PersonCategory.STAGE_TECH));

        // Dodatkowi muzycy (w tym muzyk grający w dwóch projektach — do testowania konfliktów!)
        Person sharedDrummer = personRepository.save(new Person("Jakub", "Kamiński", "+48 502 111 111", PersonCategory.MUSICIAN));
        Person vocalist = personRepository.save(new Person("Zofia", "Kaczmarek", "+48 502 222 222", PersonCategory.MUSICIAN));
        Person guitarist = personRepository.save(new Person("Michał", "Mazur", "+48 502 333 333", PersonCategory.MUSICIAN));

        userAccountRepository.save(new UserAccount("lineup@festiwal.pl", defaultPassword, Role.LINEUP_COORDINATOR, bookerPerson));
        UserAccount artistManagerAccount = userAccountRepository.save(
                new UserAccount("manager@festiwal.pl", defaultPassword, Role.ARTIST_MANAGER, managerPerson)
        );
        userAccountRepository.save(new UserAccount("technika@festiwal.pl", defaultPassword, Role.STAGE_CREW, soundEngineer));
        userAccountRepository.save(new UserAccount("foto@festiwal.pl", defaultPassword, Role.PHOTOGRAPHER, photographerPerson));
        userAccountRepository.save(new UserAccount("akredytacje@festiwal.pl", defaultPassword, Role.ACCREDITATION_COORDINATOR, accredPerson));
        UserAccount securityAccount = userAccountRepository.save(
                new UserAccount("ochrona@festiwal.pl", defaultPassword, Role.SECURITY, securityPerson)
        );

        // 2. Festiwal i sceny
        LocalDate day1 = LocalDate.of(2026, 7, 17);
        LocalDate day3 = LocalDate.of(2026, 7, 19);
        Festival festival = festivalRepository.save(
                new Festival("Summer Sound Festival 2026", day1, day3, "Gdańsk — Stocznia")
        );

        Stage mainStage = stageRepository.save(new Stage("Scena Główna", 5000, 20, festival));
        Stage altStage = stageRepository.save(new Stage("Scena Alternatywna", 1500, 15, festival));
        festival.addStage(mainStage);
        festival.addStage(altStage);

        // 3. Strefy dostępu
        AccessZone mainStageZone = accessZoneRepository.save(
                new AccessZone("Scena Główna — Płyta Sceny", ZoneType.STAGE, 25, festival, mainStage)
        );
        AccessZone fohZone = accessZoneRepository.save(
                new AccessZone("Reżyserka Dźwięku (FOH)", ZoneType.FOH, 10, festival, mainStage)
        );
        AccessZone photoPitZone = accessZoneRepository.save(
                new AccessZone("Fosa Foto — Scena Główna", ZoneType.PHOTO_PIT, 15, festival, mainStage)
        );
        AccessZone backstageZone = accessZoneRepository.save(
                new AccessZone("Backstage Ogólny", ZoneType.BACKSTAGE, 80, festival, null)
        );

        // 4. Artyści, składy i ridery techniczne
        Artist neonWaves = new Artist(
                "Neon Waves",
                "Synth-Pop / Indie",
                "Energetyczne trio łączące analogowe syntezatory z gitarą i żywą perkusją.",
                artistManagerAccount
        );
        neonWaves.addMember(vocalist);
        neonWaves.addMember(sharedDrummer);
        neonWaves.setTechnicalRider(new TechnicalRider(
                "https://example.com/riders/neon-waves-stageplot.pdf",
                "Konsoleta cyfrowa 32ch, 4x monitor douszny IEM, zestaw mikrofonów do perkusji.",
                "Chłodne barwy neonowe (fiolet/cyjan), wytwornica hazer, 2x stroboskop.",
                neonWaves
        ));

        Artist midnightEcho = new Artist(
                "Midnight Echo",
                "Post-Rock / Alternative",
                "Instrumentalno-gitarowy projekt dzielący perkusistę z Neon Waves.",
                artistManagerAccount
        );
        midnightEcho.addMember(guitarist);
        midnightEcho.addMember(sharedDrummer);
        midnightEcho.setTechnicalRider(new TechnicalRider(
                "https://example.com/riders/midnight-echo-stageplot.pdf",
                "2x wzmacniacz lampowy, DI-box stereo, odsłuch perkusyjny + sub.",
                "Ciepłe światło kontrowe, minimalizm na froncie.",
                midnightEcho
        ));

        artistRepository.saveAll(List.of(neonWaves, midnightEcho));

        // 5. Przykładowe sloty występów
        PerformanceSlot slot1 = new PerformanceSlot(
                mainStage,
                neonWaves,
                LocalDateTime.of(2026, 7, 17, 19, 0),
                LocalDateTime.of(2026, 7, 17, 20, 0),
                30,
                20,
                SlotStatus.CONFIRMED
        );
        PerformanceSlot slot2 = new PerformanceSlot(
                altStage,
                midnightEcho,
                LocalDateTime.of(2026, 7, 17, 21, 0),
                LocalDateTime.of(2026, 7, 17, 22, 0),
                20,
                15,
                SlotStatus.DRAFT
        );
        performanceSlotRepository.saveAll(List.of(slot1, slot2));

        // 6. Przykładowe akredytacje QR z uprawnieniami czasowymi do stref
        AccreditationBadge techBadge = new AccreditationBadge(soundEngineer, "QR-TECH-001");
        techBadge.addZonePermission(mainStageZone, LocalDateTime.of(2026, 7, 17, 12, 0), LocalDateTime.of(2026, 7, 19, 23, 59));
        techBadge.addZonePermission(fohZone, LocalDateTime.of(2026, 7, 17, 12, 0), LocalDateTime.of(2026, 7, 19, 23, 59));
        techBadge.addZonePermission(backstageZone, LocalDateTime.of(2026, 7, 17, 12, 0), LocalDateTime.of(2026, 7, 19, 23, 59));

        AccreditationBadge photoBadge = new AccreditationBadge(photographerPerson, "QR-PHOTO-001");
        photoBadge.addZonePermission(photoPitZone, LocalDateTime.of(2026, 7, 17, 18, 30), LocalDateTime.of(2026, 7, 17, 23, 0));
        photoBadge.addZonePermission(mainStageZone, LocalDateTime.of(2026, 7, 17, 19, 0), LocalDateTime.of(2026, 7, 17, 19, 20));

        badgeRepository.saveAll(List.of(techBadge, photoBadge));

        // 7. Przykładowy log wejścia
        accessLogRepository.save(new AccessLog(
                techBadge,
                fohZone,
                securityAccount,
                LocalDateTime.of(2026, 7, 17, 17, 45),
                AccessDecision.GRANTED,
                "Wejście na próbę dźwięku (soundcheck)"
        ));

        log.info("Dane startowe zostały załadowane do repozytoriów w pamięci.");
    }
}
