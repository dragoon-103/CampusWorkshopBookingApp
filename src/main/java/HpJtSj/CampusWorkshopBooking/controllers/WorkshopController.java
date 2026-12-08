package HpJtSj.CampusWorkshopBooking.controllers;

import HpJtSj.CampusWorkshopBooking.booking.BookingService;
import HpJtSj.CampusWorkshopBooking.error.BookingException;
import HpJtSj.CampusWorkshopBooking.error.WorkshopNotFoundException;
import HpJtSj.CampusWorkshopBooking.security.CustomUserDetails;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopService;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopViewDto;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/workshops")
public class WorkshopController {

    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public WorkshopController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String listWorkshops(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String presenter,
            @RequestParam(required = false) String title,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            Model model) {

        Long studentId = (userDetails != null) ? userDetails.getId() : null;

        boolean hasFilters = (category != null && !category.isBlank())
                || (presenter != null && !presenter.isBlank())
                || (title != null && !title.isBlank());

        List<WorkshopViewDto> workshops;
        if (hasFilters) {
            workshops = workshopService.getFilteredUpcomingWorkshops(category, presenter, title, studentId);
        } else {
            workshops = workshopService.getUpcomingWorkshops(studentId);
        }

        model.addAttribute("workshops", workshops);
        model.addAttribute("categories", workshopService.getCategories());
        model.addAttribute("presenters", workshopService.getPresenters());
        model.addAttribute("selectedCategory", category != null ? category : "");
        model.addAttribute("selectedPresenter", presenter != null ? presenter : "");
        model.addAttribute("selectedTitle", title != null ? title : "");
        model.addAttribute("hasFilters", hasFilters);

        return "workshops/list";
    }

    @GetMapping("/{id}")
    public String workshopDetails(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            Model model) {

        Long studentId = (userDetails != null) ? userDetails.getId() : null;
        WorkshopViewDto workshop = workshopService.getWorkshopDetails(id, studentId)
                .orElseThrow(() -> new WorkshopNotFoundException("The workshop you requested does not exist."));

        model.addAttribute("workshop", workshop);
        return "workshops/detail";
    }

    @PostMapping("/{id}/book")
    public String bookWorkshop(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        if (userDetails == null) {
            return "redirect:/login";
        }

        try {
            bookingService.bookWorkshop(id, userDetails.getId());
            WorkshopViewDto workshop = workshopService.getWorkshopDetails(id, userDetails.getId()).orElse(null);
            String title = (workshop != null) ? workshop.title() : "workshop";
            redirectAttributes.addFlashAttribute("successMessage", "You booked " + title + ".");
            return "redirect:/bookings";
        } catch (BookingException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/workshops/" + id;
        } catch (WorkshopNotFoundException ex) {
            return "error/404";
        }
    }
}
