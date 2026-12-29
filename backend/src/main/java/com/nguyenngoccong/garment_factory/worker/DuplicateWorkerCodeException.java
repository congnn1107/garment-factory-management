package com.nguyenngoccong.garment_factory.worker;

public class DuplicateWorkerCodeException extends RuntimeException {
    public DuplicateWorkerCodeException(String code) {
        super("Mã công nhân đã tồn tại: " + code);
    }
}
