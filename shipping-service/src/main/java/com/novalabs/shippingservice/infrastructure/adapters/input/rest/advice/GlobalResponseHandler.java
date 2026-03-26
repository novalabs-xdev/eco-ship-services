package com.novalabs.shippingservice.infrastructure.adapters.input.rest.advice;

import com.novalabs.shippingservice.infrastructure.adapters.input.rest.responses.ApiError;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.responses.ApiResponse;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.responses.PaginationMetadata;
import org.jspecify.annotations.NonNull;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice(basePackages = "com.novalabs.shippingservice.infrastructure.adapters.input.rest")
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(@NonNull MethodParameter returnType,
                            @NonNull Class converterType) {
        return true; // Intercepte tout
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  @NonNull MethodParameter returnType,
                                  @NonNull MediaType selectedContentType,
                                  @NonNull Class selectedConverterType,
                                  @NonNull ServerHttpRequest request,
                                  @NonNull ServerHttpResponse response) {

        // Si c'est déjà une ApiResponse ou une ApiError, on ne touche à rien
        if (body instanceof ApiResponse || body instanceof ApiError) {
            return body;
        }

        ResponseStatus responseStatusAnnotation = returnType.getMethod() != null
                ? AnnotatedElementUtils.findMergedAnnotation(returnType.getMethod(), ResponseStatus.class)
                : null;
        int responseStatus = responseStatusAnnotation != null
                ? responseStatusAnnotation.value().value()
                : HttpStatus.OK.value();

        if (responseStatus == HttpStatus.NO_CONTENT.value() || body == null) {
            return null;
        }

        // CAS 1 : C'est une page Spring Data
        if (body instanceof org.springframework.data.domain.Page<?> page) {
            PaginationMetadata meta = PaginationMetadata.builder()
                    .currentPage(page.getNumber())
                    .pageSize(page.getSize())
                    .totalElements(page.getTotalElements())
                    .totalPages(page.getTotalPages())
                    .hasNext(page.hasNext())
                    .hasPrevious(page.hasPrevious())
                    .build();

            return ApiResponse.builder()
                    .timestamp(LocalDateTime.now())
                    .status(responseStatus)
                    .message("Liste récupérée avec succès")
                    .data(page.getContent()) // On ne met que la LISTE dans data
                    .metadata(meta)          // On met INFOS de page dans metadata
                    .build();
        }

        // CAS 2 : C'est un objet simple (ton workflow de création actuel)
        return ApiResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(responseStatus)
                .message("Opération réussie")
                .data(body)
                .metadata(null)
                .build();
    }
}
