package HpJtSj.CampusWorkshopBooking.controllers;


import HpJtSj.CampusWorkshopBooking.workshop.WorkshopRequest;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopService;

import java.util.List;

@RestController
@RequestMapping("/api/workshops")
public class WorkshopApiController {
    //routes
    private WorkshopService workshopService;

    public WorkshopApiController(WorkshopService workshopService) { this.workshopService = workshopService; }

    // default get all workshops, searching by category is optional
    @GetMapping
    public List<WorkshopResponse> getWorkshops(@RequestParam(required = false) String category) {
        if (category != null) {
            return workshopService.findByCategory(category);
        } else {
            return workshopService.findAll();
        }
    }

    //search workshops with a certain title keyword
    @GetMapping("by-title")
    public List<WorkshopResponse> search(@RequestParam String title){
        List<WorkshopResponse> workshops = workshopService.findByTitle(title);
        return workshops;
    }

    //search workshops with a certain presenter
    @GetMapping("by-presenter")
    public List<WorkshopResponse> presenter(@RequestParam String presenter){
        List<WorkshopResponse> workshops = workshopService.findByPresenter(presenter);
        return workshops;
    }

    //get workshop using id
    @GetMapping("/{id}")
    public ResponseEntity<WorkshopResponse> getWorkshop(@PathVariable long id) {
        WorkshopResponse workshop = workshopService.findById(id);
        if (workshop == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(workshop);
        }
        return ResponseEntity.status(HttpStatus.OK).body(workshop);
    }


    //create a workshop
    @PostMapping
    public ResponseEntity<WorkshopResponse> createWorkshop(@RequestBody WorkshopRequest request) {
        WorkshopResponse workshopsaved = workshopService.add(request);
        if (workshopsaved == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(workshopsaved);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(workshopsaved);
    }

    //update a workshop
    @PutMapping("/{id}")
    public ResponseEntity<WorkshopResponse> updateWorkshop(@PathVariable long id, @RequestBody WorkshopRequest request) {
        WorkshopResponse updated = workshopService.update(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(updated);
        }
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    //delete a workshop
    @DeleteMapping("/{id}")
    public ResponseEntity<WorkshopResponse> deleteWorkshop(@PathVariable long id) {
        boolean deleted = workshopService.delete(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.noContent().build();
    }

}
