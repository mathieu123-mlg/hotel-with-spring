package Controller;

import Entity.Booking;
import Service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookingController {
    private final BookingService bookingService = new BookingService();

    /**
     * Récupère tous les bookings
     */
    @GetMapping("/bookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.findBooking();

        if (bookings.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .build();
        }

        return ResponseEntity
                .ok(bookings);
    }

    /**
     * Crée un ou plusieurs bookings
     */
    @PostMapping("/booking")
    public ResponseEntity<List<Booking>> createBookings(
            @RequestBody List<Booking> bookings) {

        if (bookings == null || bookings.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }

        try {
            List<Booking> createdBookings = bookingService.createBookings(bookings);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(createdBookings);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not available") || e.getMessage().contains("Invalid room number(choose one number between 1 to 9)") || e.getMessage().contains("Booking must be after")) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(null);
            }
            if (e.getMessage().contains("not found") ) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(null);
            }
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }/*
    * [
    {
        "client": {
            "name": "Melissa",
            "phone_number": "038 11 111 11",
            "email": "melissa@gmail.com"
        },
        "room": {
            "number": 7,
            "description": null
        },
        "date": "2026-03-13T19:28:21.826000Z"
    },
    {
        "client": {
            "name": "Lucka",
            "phone_number": "038 22 222 22",
            "email": "lucka@gmail.com"
        },
        "room": {
            "number": 2,
            "description": null
        },
        "date": "2026-03-13T19:28:21.826000Z"
    }
]*/
}