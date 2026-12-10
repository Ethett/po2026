package pl.festiwal.festival_manager;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.festiwal.festival_manager.accreditation.AccessLogRepository;
import pl.festiwal.festival_manager.accreditation.AccessZoneRepository;
import pl.festiwal.festival_manager.accreditation.AccreditationBadgeRepository;
import pl.festiwal.festival_manager.lineup.ArtistRepository;
import pl.festiwal.festival_manager.lineup.FestivalRepository;
import pl.festiwal.festival_manager.lineup.PerformanceSlotRepository;
import pl.festiwal.festival_manager.lineup.StageRepository;
import pl.festiwal.festival_manager.user.UserAccountRepository;

@Controller
public class HomeController {

    private final FestivalRepository festivalRepository;
    private final StageRepository stageRepository;
    private final ArtistRepository artistRepository;
    private final PerformanceSlotRepository slotRepository;
    private final AccessZoneRepository zoneRepository;
    private final AccreditationBadgeRepository badgeRepository;
    private final AccessLogRepository accessLogRepository;
    private final UserAccountRepository userAccountRepository;

    public HomeController(
            FestivalRepository festivalRepository,
            StageRepository stageRepository,
            ArtistRepository artistRepository,
            PerformanceSlotRepository slotRepository,
            AccessZoneRepository zoneRepository,
            AccreditationBadgeRepository badgeRepository,
            AccessLogRepository accessLogRepository,
            UserAccountRepository userAccountRepository
    ) {
        this.festivalRepository = festivalRepository;
        this.stageRepository = stageRepository;
        this.artistRepository = artistRepository;
        this.slotRepository = slotRepository;
        this.zoneRepository = zoneRepository;
        this.badgeRepository = badgeRepository;
        this.accessLogRepository = accessLogRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Połączenie z PostgreSQL i encje JPA działają poprawnie!");
        model.addAttribute("festivals", festivalRepository.findAll());
        model.addAttribute("stageCount", stageRepository.count());
        model.addAttribute("artistCount", artistRepository.count());
        model.addAttribute("slotCount", slotRepository.count());
        model.addAttribute("zoneCount", zoneRepository.count());
        model.addAttribute("badgeCount", badgeRepository.count());
        model.addAttribute("logCount", accessLogRepository.count());
        model.addAttribute("userCount", userAccountRepository.count());
        return "index";
    }
}
