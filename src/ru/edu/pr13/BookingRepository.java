package ru.edu.pr13;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BookingRepository {
    private final List<Booking> bookings = new ArrayList<>();

    public void save(Booking booking) {
        bookings.add(booking);
    }

    public List<Booking> findByRoom(String roomId) {
        return bookings.stream()
                .filter(b -> b.getRoomId().equals(roomId))
                .collect(Collectors.toList());
    }
}