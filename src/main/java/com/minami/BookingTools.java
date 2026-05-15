package com.minami;

import dev.langchain4j.agent.tool.Tool;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class BookingTools {

    @Inject
    BookingService bookingService;

    @Tool("Obtains the complete details of a reservation based on its identification number (bookingId).")
    public String getBookingDetails(long bookingId) {
        return bookingService.getBookingDetails(bookingId)
                .map(Booking::toString)
                .orElse("Booking with ID " + bookingId + " not found.");
    }

    @Tool("""
            Cancels an existing reservation using the reservation ID (bookingId).
            The user must be authenticated.
            """)
    public String cancelBooking(long bookingId, String customerLastName) {
        return bookingService.cancelBooking(bookingId)
                .map(booking -> "Booking " + bookingId + " cancelled with success. Actual status: " +
                        booking.status())
                .orElse("It was not possible to cancel the reservation. Please check if the reservation ID is correct and if you have permission.");
    }

    @Tool("List all travel packages available for a specific category (for example ADVENTURE, TREASURES")
    public String listPackagesByCategory(Category category) {
        List<Booking> packages = bookingService.findPackageByCategory(category);
        if (packages.isEmpty()) {
            return "No packages found for category: " + category;
        }
        return " Packages found for category " + category + ": " + packages.stream()
                .map(Booking::destination)
                .toList().toString();
    }
}
