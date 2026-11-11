package HpJtSj.CampusWorkshopBooking.controllers;
/*

import HpJtSj.CampusWorkshopBooking.workshop.WorkshopRequest;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class WorkshopController {
    //routes
    private WorkshopService workshopservice;

    public WorkshopController(WorkshopService workshopService) { this.workshopService = workshopService; }

    //get all workshops or get all workshops with a certain presenter
    @GetMapping
    public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String presenter) { //get all workshops if no presenter is provided
        if (presenter == null) {
            return workshopService.findAll();
        } else {
            return workshopService.findbyPresenter(presenter);
        }
    }

    //create a workshop
    @PostMapping
    public ResponseEntity<WorkshopResponse> createWorkshop(@RequestBody WorkshopRequest request) {
        WorkshopResponse workshopsaved = workshopService.add(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(workshopsaved);
    }

    //get workshop using id
    @GetMapping("/{id}")
    public WorkshopResponse getWorkshop(@PathVariable long id) {
        WorkshopResponse workshop = workshopService.findById(id);
        return workshop;
    }

    //update a workshop
    @PutMapping("/{id}")
    public WorkshopResponse updateWorkshop(@PathVariable long id, @RequestBody WorkshopRequest request) {
        WorkshopResponse updated = workshopService.update(id, request);
        return updated;
    }

    //delete a workshop
    @DeleteMapping("/{id}")
    public void deleteWorkshop(@PathVariable long id) {
        workshopService.delete(id);
    }
}
*/
