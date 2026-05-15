package com.minami;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class BookingService {
    private final Map<Long, Booking> bookings = new HashMap<>();

    public BookingService() {
        bookings.put(12345L, new Booking(12345L, "John Doe", "Treasures of Egypt Package",
                LocalDate.now().plusMonths(2), LocalDate.now().plusMonths(2).plusDays(7),
                BookingStatus.CONFIRMED, Category.TREASURES));
        bookings.put(67898L, new Booking(67898L, "Jane Smith", "Amazon Adventure Package",
                LocalDate.now().plusMonths(3), LocalDate.now().plusMonths(3).plusDays(7),
                BookingStatus.PENDING, Category.ADVENTURE));
        bookings.put(67871L, new Booking(67871L, "Peter Jones", "Inca Trail",
                LocalDate.now().plusMonths(4), LocalDate.now().plusMonths(4).plusDays(7),
                BookingStatus.PENDING, Category.ADVENTURE));
    }

    public Optional<Booking> getBookingDetails(long bookingId) {
        return Optional.ofNullable(bookings.get(bookingId));
    }

    public Optional<Booking> cancelBooking(long bookingId) {
        String currentUser = SecurityContext.getCurrentUser();
        if (bookings.containsKey(bookingId)) {
            Booking booking = bookings.get(bookingId);
            if (booking.customerName().equals(currentUser)) {
                Booking cancelledBooking = new Booking(booking.id(), booking.customerName(),
                        booking.destination(), booking.startDate(), booking.endDate(),
                        BookingStatus.CANCELLED, booking.category());
                this.bookings.replace(bookingId, cancelledBooking);
                return Optional.of(cancelledBooking);
            }
        }
        return Optional.empty();
    }

    public List<Booking> findPackageByCategory(Category category) {
        return bookings.values().stream()
                .filter(booking -> category.equals(booking.category()))
                .toList();
    }
}
