package edu.school.hei.prog3__springbootbooking.service;

import edu.school.hei.prog3__springbootbooking.entity.Booking;
import edu.school.hei.prog3__springbootbooking.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {
    private final BookingRepository repository;

    public BookingService(BookingRepository repository) {
        this.repository = repository;
    }

    public List<Booking> getAllBookings() {
        return (repository.findAllBookings());
    }

    public List<Booking> saveBookings(List<Booking> newBookings) {
        if (newBookings == null || newBookings.isEmpty())
            throw new IllegalArgumentException("New booking list can not be null or empty");
        validateRoomNumber(newBookings);
        return (repository.saveBookings(newBookings));
    }

    private void validateRoomNumber(List<Booking> newBooking)
    {
        for (Booking booking : newBooking)
        {
            if (booking.getRoomNumber() < 1 || booking.getRoomNumber() > 9)
                throw new IllegalArgumentException("The room number " + booking.getRoomNumber() + " does not exist. Please select a room number between 1 to 9.");
        }
    }
}
