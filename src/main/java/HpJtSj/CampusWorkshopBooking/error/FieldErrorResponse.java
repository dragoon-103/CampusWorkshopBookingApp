package HpJtSj.CampusWorkshopBooking.error;
// One bad field, as the client sees it: {"field": "title", "message": "must
// not be blank"}
public record FieldErrorResponse(String field, String message) {

}
