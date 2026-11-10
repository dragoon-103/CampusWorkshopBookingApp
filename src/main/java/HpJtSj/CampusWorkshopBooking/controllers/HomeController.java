package HpJtSj.CampusWorkshopBooking.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home(){
        return "Main Menu"+
                "<button><a href='/books'>Book List</a></button>" +
                "<button><a href='/books/create'>Create Book</a></button>";
    }
}
