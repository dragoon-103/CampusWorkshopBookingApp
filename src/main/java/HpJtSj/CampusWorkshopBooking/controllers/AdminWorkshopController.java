package HpJtSj.CampusWorkshopBooking.controllers;

import HpJtSj.CampusWorkshopBooking.booking.BookingService;
import HpJtSj.CampusWorkshopBooking.booking.RegistrationDto;
import HpJtSj.CampusWorkshopBooking.error.WorkshopNotFoundException;
import HpJtSj.CampusWorkshopBooking.workshop.Workshop;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopForm;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopService;
import HpJtSj.CampusWorkshopBooking.workshop.WorkshopViewDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminWorkshopController {

    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public AdminWorkshopController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping("/workshops")
    public String manageWorkshops(Model model) {
        List<WorkshopViewDto> workshops = workshopService.getAllWorkshopsForAdmin();
        model.addAttribute("workshops", workshops);
        return "admin/workshops/list";
    }

    @GetMapping("/workshops/new")
    public String newWorkshopForm(Model model) {
        if (!model.containsAttribute("workshopForm")) {
            WorkshopForm form = new WorkshopForm();
            form.setDurationMinutes(60);
            form.setCapacity(25);
            model.addAttribute("workshopForm", form);
        }
        model.addAttribute("isEdit", false);
        model.addAttribute("formTitle", "New Workshop");
        model.addAttribute("buttonText", "Create Workshop");
        model.addAttribute("formAction", "/admin/workshops");
        return "admin/workshops/form";
    }

    @PostMapping("/workshops")
    public String createWorkshop(
            @Valid @ModelAttribute("workshopForm") WorkshopForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        
        if (form.getStartTime() != null && !form.getStartTime().isAfter(LocalDateTime.now())) {
            bindingResult.rejectValue("startTime", "error.workshopForm", "A new workshop must start in the future.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("isEdit", false);
            model.addAttribute("formTitle", "New Workshop");
            model.addAttribute("buttonText", "Create Workshop");
            model.addAttribute("formAction", "/admin/workshops");
            return "admin/workshops/form";
        }

        workshopService.createWorkshop(form);
        redirectAttributes.addFlashAttribute("successMessage", "Workshop created successfully.");
        return "redirect:/admin/workshops";
    }

    @GetMapping("/workshops/{id}/edit")
    public String editWorkshopForm(@PathVariable Long id, Model model) {
        Workshop workshop = workshopService.findEntityById(id)
                .orElseThrow(() -> new WorkshopNotFoundException("The workshop you requested does not exist."));

        if (!model.containsAttribute("workshopForm")) {
            model.addAttribute("workshopForm", new WorkshopForm(workshop));
        }

        int bookedCount = bookingService.getBookingCount(id);
        model.addAttribute("bookedCount", bookedCount);
        model.addAttribute("isEdit", true);
        model.addAttribute("formTitle", "Edit Workshop");
        model.addAttribute("buttonText", "Save Changes");
        model.addAttribute("formAction", "/admin/workshops/" + id);
        return "admin/workshops/form";
    }

    @PostMapping("/workshops/{id}")
    public String updateWorkshop(
            @PathVariable Long id,
            @Valid @ModelAttribute("workshopForm") WorkshopForm form,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        int bookedCount = bookingService.getBookingCount(id);

      
        if (form.getCapacity() != null && form.getCapacity() < bookedCount) {
            bindingResult.rejectValue("capacity", "error.workshopForm",
                    "Capacity cannot be lower than the " + bookedCount + " seats already booked.");
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("bookedCount", bookedCount);
            model.addAttribute("isEdit", true);
            model.addAttribute("formTitle", "Edit Workshop");
            model.addAttribute("buttonText", "Save Changes");
            model.addAttribute("formAction", "/admin/workshops/" + id);
            return "admin/workshops/form";
        }

        try {
            workshopService.updateWorkshop(id, form);
            redirectAttributes.addFlashAttribute("successMessage", "Workshop updated successfully.");
            return "redirect:/admin/workshops";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("bookedCount", bookedCount);
            model.addAttribute("isEdit", true);
            model.addAttribute("formTitle", "Edit Workshop");
            model.addAttribute("buttonText", "Save Changes");
            model.addAttribute("formAction", "/admin/workshops/" + id);
            return "admin/workshops/form";
        }
    }

    @PostMapping("/workshops/{id}/delete")
    public String deleteWorkshop(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            workshopService.deleteWorkshop(id);
            redirectAttributes.addFlashAttribute("successMessage", "Workshop deleted successfully.");
        } catch (IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/workshops";
    }

    @GetMapping("/workshops/{id}/registrations")
    public String viewRegistrations(@PathVariable Long id, Model model) {
        Workshop workshop = workshopService.findEntityById(id)
                .orElseThrow(() -> new WorkshopNotFoundException("The workshop you requested does not exist."));

        List<RegistrationDto> registrations = bookingService.getWorkshopRegistrations(id);
        int bookedCount = registrations.size();
        int seatsLeft = Math.max(0, workshop.getCapacity() - bookedCount);

        model.addAttribute("workshop", workshop);
        model.addAttribute("registrations", registrations);
        model.addAttribute("bookedCount", bookedCount);
        model.addAttribute("seatsLeft", seatsLeft);
        return "admin/workshops/registrations";
    }

    
    @PostMapping("/bookings/{id}/remove")
    public String removeBooking(@PathVariable Long id,
                                @RequestParam Long workshopId,
                                RedirectAttributes redirectAttributes) {
        try {
            bookingService.removeBookingByAdmin(id);
            redirectAttributes.addFlashAttribute("successMessage", "Registration removed successfully.");
        } catch (Exception ex) {
            redirectAttributes.addFlashAttribute("errorMessage", "Failed to remove registration: " + ex.getMessage());
        }
        return "redirect:/admin/workshops/" + workshopId + "/registrations";
    }
}
