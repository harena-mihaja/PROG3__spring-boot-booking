package edu.school.hei.prog3__springbootbooking.service;

import edu.school.hei.prog3__springbootbooking.entity.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final List<Booking> allBookings;

    public BookingService() {
        this.allBookings = new ArrayList<>();
    }

    public List<Booking> getAllBookings()
    {
        return (this.allBookings);
    }
}
