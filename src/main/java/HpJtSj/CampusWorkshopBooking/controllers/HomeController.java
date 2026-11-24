package HpJtSj.CampusWorkshopBooking.controllers;

import HpJtSj.CampusWorkshopBooking.workshop.WorkshopResponse;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {
    private final WorkshopService workshopService;

    public HomeController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("libraryname", "Workshop Booking Library");
        int workshopServiceCount = workshopService.findAll().size();

        model.addAttribute("workshopcount", workshopServiceCount );

        return "home";
    }
}
