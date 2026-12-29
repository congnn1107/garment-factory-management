package com.nguyenngoccong.garment_factory.worker;

import java.time.LocalDate;

public record WorkerResponse(
    Long id, String code, String fullName,
    String phone, LocalDate hiredOn, LocalDate leftOn
) {
    static WorkerResponse from(Worker w) {
        return new WorkerResponse(
            w.getId(), w.getCode(), w.getFullName(),
            w.getPhone(), w.getHiredOn(), w.getLeftOn()
        );
    }
}
