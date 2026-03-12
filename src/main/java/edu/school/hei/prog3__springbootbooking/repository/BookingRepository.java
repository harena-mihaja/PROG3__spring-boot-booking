package edu.school.hei.prog3__springbootbooking.repository;

import edu.school.hei.prog3__springbootbooking.entity.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingRepository {
    private final List<Booking> bookings;

    public BookingRepository() {
        this.bookings = new ArrayList<>();
    }

    public List<Booking> findAllBookings() {
        return (this.bookings);
    }

    public List<Booking> saveBookings(List<Booking> newBookings) {
        List<Booking> savedOrModifiedBooking = new ArrayList<>();
        for (Booking booking : newBookings) {
            checkRoomAvailability(booking);
            if (booking == null)
                throw new IllegalArgumentException("Booking can not be null");
            if (!bookings.contains(booking)) {
                if (booking.getId() == null)
                    booking.setId(getMaxId() + 1);
            } else {
                Booking currentBooking = findBookingById(booking.getId());
                bookings.remove(currentBooking);
            }
            bookings.add(booking);
            savedOrModifiedBooking.add(booking);
        }
        return (savedOrModifiedBooking);
    }

    private Booking findBookingById(Long id) {
        return (bookings.stream().filter(booking -> booking.getId().longValue() == id)).findFirst().orElse(null);
    }

    private Long getMaxId() {
        Optional<Booking> booking = bookings.stream()
                .max(Comparator.comparing(Booking::getId));
        return (booking.isPresent() ? booking.get().getId() : 0);
    }

    private void checkRoomAvailability(Booking newBooking) {
        List<Booking> currentBookings = findAllBookings();
        for (Booking booking : currentBookings) {
            if ((booking.getRoomNumber().equals(newBooking.getRoomNumber()) &&
                    booking.getReservationDate().equals(newBooking.getReservationDate())) &&
                    !booking.getId().equals(newBooking.getId()))
                throw new IllegalArgumentException("The room " + newBooking.getRoomNumber() + " is already reserved for " + newBooking.getReservationDate());
        }
    }
}
