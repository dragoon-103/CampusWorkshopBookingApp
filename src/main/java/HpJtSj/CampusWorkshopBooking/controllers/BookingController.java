package HpJtSj.CampusWorkshopBooking.controllers;

import HpJtSj.CampusWorkshopBooking.booking.BookingDto;
import HpJtSj.CampusWorkshopBooking.booking.BookingService;
import HpJtSj.CampusWorkshopBooking.error.BookingException;
import HpJtSj.CampusWorkshopBooking.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String myBookings(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        List<BookingDto> bookings = bookingService.getStudentBookings(userDetails.getId());
        model.addAttribute("bookings", bookings);
        return "bookings/list";
    }

    @PostMapping("/{id}/cancel")
    public String cancelBooking(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails,
            RedirectAttributes redirectAttributes) {

        if (userDetails == null) {
            return "redirect:/login";
        }

        try {
            bookingService.cancelBooking(id, userDetails.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Booking cancelled successfully.");
        } catch (BookingException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }

        return "redirect:/bookings";
    }
}
