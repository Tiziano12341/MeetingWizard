package de.training;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class TierController {

    @Autowired
    private final TierService tierService;

    public TierController(TierService tierService) {
        this.tierService = tierService;
    }

    // Diese Methode wird aufgerufen, wenn ein Formular per POST an /saveTier sendet
    @PostMapping("/saveTier")
    public String saveTier(TierDto tierDto) {
        if(tierDto != null ) {
            tierService.saveInDatabase(tierDto);
        }
        return "redirect:/";
    }
}
