package com.novalabs.travelservice.infrastructure.adapters.in.rest.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private T data;        // Contiendra ton objet ou ta liste
    private PaginationMetadata metadata; // Pour la pagination (page, size, total) ou null
}