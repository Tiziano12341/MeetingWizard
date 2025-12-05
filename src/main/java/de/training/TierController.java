package de.training;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TierController {

    private final TierService tierService;

    public TierController(TierService tierService) {
        this.tierService = tierService;
    }

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("tierDto", new TierDto());
        return "index"; // loads index.html
    }

    @PostMapping("/saveTier")
    public String saveTier(@ModelAttribute TierDto tierDto) {

        tierService.saveInDatabase(tierDto);

        return "redirect:/";
    }
}
