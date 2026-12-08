package HpJtSj.CampusWorkshopBooking.error;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class WorkshopNotFoundException extends RuntimeException {
    public WorkshopNotFoundException(String message) {
        super(message);
    }
}
