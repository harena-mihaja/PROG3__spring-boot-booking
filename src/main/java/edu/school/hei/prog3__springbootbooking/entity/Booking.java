package edu.school.hei.prog3__springbootbooking.entity;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Objects;

@Component
public class Booking {
    private Long id;
    private String clientName;
    private String clientEmail;
    private String clientPhoneNumber;
    private Integer roomNumber;
    private String roomDescription;
    private LocalDate reservationDate;

    public Booking() {
    }

    public Booking(String clientName, String clientEmail, String clientPhoneNumber, Integer roomNumber, String roomDescription, LocalDate reservationDate) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.clientPhoneNumber = clientPhoneNumber;
        this.roomNumber = roomNumber;
        this.roomDescription = roomDescription;
        this.reservationDate = reservationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public String getClientPhoneNumber() {
        return clientPhoneNumber;
    }

    public void setClientPhoneNumber(String clientPhoneNumber) {
        this.clientPhoneNumber = clientPhoneNumber;
    }

    public Integer getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(Integer roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public void setRoomDescription(String roomDescription) {
        this.roomDescription = roomDescription;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(getId(), booking.getId()) && Objects.equals(getClientName(), booking.getClientName()) && Objects.equals(getClientEmail(), booking.getClientEmail()) && Objects.equals(getClientPhoneNumber(), booking.getClientPhoneNumber()) && Objects.equals(getRoomNumber(), booking.getRoomNumber()) && Objects.equals(getRoomDescription(), booking.getRoomDescription()) && Objects.equals(getReservationDate(), booking.getReservationDate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getClientName(), getClientEmail(), getClientPhoneNumber(), getRoomNumber(), getRoomDescription(), getReservationDate());
    }
}
