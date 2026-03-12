package edu.school.hei.prog3__springbootbooking.controller;

import edu.school.hei.prog3__springbootbooking.entity.Booking;
import edu.school.hei.prog3__springbootbooking.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/booking")
    public ResponseEntity<List<Booking>> getAllBookings()
    {
        return (ResponseEntity.ok(bookingService.getAllBookings()));
    }

    @PostMapping("/booking")
    public ResponseEntity<?> saveBookings (@RequestBody List<Booking> newBookings)
    {
        try {
            return (ResponseEntity.ok(bookingService.saveBookings(newBookings)));
        }catch (IllegalArgumentException e)
        {
            return (ResponseEntity.badRequest().body(e.getMessage()));
        }
    }
}
