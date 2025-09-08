package org.example.app.dto;

public record ClientDtoRequest(
        Long id, String firstName,
        String lastName, String location,
        String nickInstagram, String phone) {
}
