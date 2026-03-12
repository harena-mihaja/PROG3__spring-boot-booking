package edu.school.hei.prog3__springbootbooking.service;

import edu.school.hei.prog3__springbootbooking.entity.Booking;
import edu.school.hei.prog3__springbootbooking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookingService {
    private final AtomicLong counterId = new AtomicLong(0);
    private final BookingRepository repository;
    private final List<Booking> allBookings;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
        this.allBookings = new ArrayList<>();
    }

    public List<Booking> getAllBookings()
    {
        return (repository.findAllBookings());
    }

    public List<Booking> saveBookings(List<Booking> newBookings) {
        if (newBookings == null || newBookings.isEmpty())
            throw new IllegalArgumentException("New booking list can not be null or empty");
        return (repository.saveBookings(newBookings));
    }
}
