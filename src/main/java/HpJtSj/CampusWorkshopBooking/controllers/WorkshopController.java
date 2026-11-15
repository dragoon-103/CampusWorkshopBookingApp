package HpJtSj.CampusWorkshopBooking.controllers;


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

    //get all workshops or sort workshops by category and presenter
    @GetMapping
    public List<WorkshopResponse> getWorkshops(
            @RequestParam(required = false) String presenter,
            @RequestParam(required = false) String category) { //get all workshops if no presenter is provided

        if (presenter != null && category != null) {
            return workshopService.findByPresenterAndCategory(presenter, category);
        } else if (category != null){
            return workshopService.findByCategory(category);
        } else if (presenter != null){
            return workshopService.findByPresenter(presenter);
        } else {
            return workshopService.findAll();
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

    //search workshops with a certain title keyword
    @GetMapping("/{name}")
    public WorkshopResponse nameSearch(@PathVariable string name){
        WorkshopResponse workshop = workshopService.nameSearch(name);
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
