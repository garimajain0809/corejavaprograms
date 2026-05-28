package solidprinciples.singleresponsibility;

public class Theory {

/**
 * Single Responsibility means a module should have functionlity realted to one actor only
 * It should have single reason to change.
 * A module should be responsible to one, and only one, actor
 *A module should have one, and only one, reason to change.
 * Agar hamare application mein tight coupling hogi toh changes krne mein bht problem hogi
 *
 *
 * Problems if I will not use SOLID Principles
 * -> Maintainability (humko kuch add krna hai toh dikkat hogi tight coupling ki wajha se)
 * -> Readibility(kl doosra developer agar mera code pade toh usko dikkat ni ho tightly coupled)
 * -> Bugs agar hamare program m aate hai toh usko fix krne m issues bht hote hai yadi hum code proper likhte hai toh wo issues kam ho jate hai
 *
 *
 *
 * class BookingController {
 *
 *     public void bookTicket() {
 *         // 1. Validate user
 *         // 2. Check seat availability
 *         // 3. Calculate price
 *         // 4. Process payment
 *         // 5. Send email confirmation
 *         // 6. Update booking status
 *     }
 * }
 *
 * 1. Controller → Only handles request/response
 * class BookingController {
 *
 *     BookingService bookingService;
 *
 *     public BookingResponse bookTicket(BookingRequest request) {
 *         return bookingService.bookTicket(request);
 *     }
 * }
 * 2. Booking Service → Only booking logic
 * class BookingService {
 *
 *     SeatService seatService;
 *     PaymentService paymentService;
 *     NotificationService notificationService;
 *
 *     public BookingResponse bookTicket(BookingRequest request) {
 *
 *         seatService.checkAvailability(request);
 *
 *         paymentService.processPayment(request);
 *
 *         Booking booking = createBooking(request);
 *
 *         notificationService.sendConfirmation(booking);
 *
 *         return new BookingResponse("SUCCESS");
 *     }
 * }
 * 3. Separate Responsibilities
 * 🎟 Seat Service
 * class SeatService {
 *     public void checkAvailability(BookingRequest request) {
 *         // only seat logic
 *     }
 * }
 * 💳 Payment Service
 * class PaymentService {
 *     public void processPayment(BookingRequest request) {
 *         // only payment logic
 *     }
 * }
 * 📧 Notification Service
 * class NotificationService {
 *     public void sendConfirmation(Booking booking) {
 *         // only email/SMS logic
 *     }
 *
* */




}
