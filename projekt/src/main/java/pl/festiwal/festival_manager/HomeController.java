package pl.festiwal.festival_manager;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Spring Boot + Thymeleaf + Tailwind działają!");
        return "index"; // odwołuje się do templates/index.html
    }
}
