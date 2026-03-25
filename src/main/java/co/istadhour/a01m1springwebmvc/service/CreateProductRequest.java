package co.istadhour.a01m1springwebmvc.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 150)
        String name,

        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @Size(max = 255)
        String picture,

        @NotBlank
        @Size(max = 255)
        String c
) {
    public String categor() {
        return null;
    }
}
