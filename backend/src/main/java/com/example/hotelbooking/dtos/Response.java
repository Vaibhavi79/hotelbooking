package com.example.hotelbooking.dtos;

import com.example.hotelbooking.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)

public class Response {
    //generic
    private int status;
    private String message;

    //login
    private String  token;
    private UserRole role;
    private Boolean isActive;
    private String expirationTime;

    //user data output
    private UserDTO user;
    private List<UserDTO> users;


    //booking data output
    private BookingDTO booking;
    private List<BookingDTO> bookings;

    //room data output
    private RoomDTO room;
    private List<RoomDTO> rooms;

    //payment data output
    private PaymentDTO payment;
    private List<PaymentDTO> payments;


    private NotificationDTO notification;
    private List<NotificationDTO> notifications;

    private final LocalDateTime timestamp = LocalDateTime.now();



}
