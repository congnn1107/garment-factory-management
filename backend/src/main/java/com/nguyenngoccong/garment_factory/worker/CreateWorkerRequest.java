package com.nguyenngoccong.garment_factory.worker;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateWorkerRequest(
    @NotBlank @Size(max = 20) String code,
    @NotBlank @Size(max = 100) String fullName,
    @Size(max = 20) String phone,
    @NotNull LocalDate hiredOn
) {}
