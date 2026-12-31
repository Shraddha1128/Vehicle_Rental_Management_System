package com.assign.RentalService.Client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.assign.RentalService.DTO.BookingDTO;

@Component
public class BookingClient {

    private final RestClient restClient;

    public BookingClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public BookingDTO getBookingById(Long bookingId) {

        return restClient.get()
                .uri("/api/bookings/{bookingId}", bookingId)
                .retrieve()
                .body(BookingDTO.class);
    }

    public BookingDTO updateBookingStatus(Long bookingId, String status) {

        return restClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/bookings/updatestatus/{bookingId}/status")
                        .queryParam("status", status)
                        .build(bookingId))
                .retrieve()
                .body(BookingDTO.class);
    }
}