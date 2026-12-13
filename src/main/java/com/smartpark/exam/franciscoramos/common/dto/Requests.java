package com.smartpark.exam.franciscoramos.common.dto;

import com.smartpark.exam.franciscoramos.common.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class Requests {

    private static final String PLATE_PATTERN = "^[A-Za-z0-9-]+$";
    private static final String PLATE_MESSAGE = "must contain only letters, numbers and dashes";
    private static final String OWNER_PATTERN = "^[A-Za-z ]+$";
    private static final String OWNER_MESSAGE = "must contain only letters and spaces";

    public record CreateParkingLot(
            @NotBlank(message = "is required")
            @Size(max = 255, message = "must be at most 255 characters")
            String location,

            @NotNull(message = "is required")
            @Positive(message = "must be greater than 0")
            Integer capacity
    ){}

    public record CreateVehicle(
            @NotBlank(message = "is required")
            @Size(max = 20, message = "must be at most 20 characters")
            @Pattern(regexp = PLATE_PATTERN, message = PLATE_MESSAGE)
            String plateNo,

            @NotNull(message = "is required")
            VehicleType type,

            @NotBlank(message = "is required")
            @Size(max = 100, message = "must be at most 100 characters")
            @Pattern(regexp = OWNER_PATTERN, message = OWNER_MESSAGE)
            String ownerName
    ){}

    public record Park(
            @NotBlank(message = "is required")
            String lotId,

            @NotBlank(message = "is required")
            String plateNo
    ){}
}
