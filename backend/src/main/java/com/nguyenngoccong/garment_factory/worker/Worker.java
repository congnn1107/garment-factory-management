package com.nguyenngoccong.garment_factory.worker;

import java.time.Instant;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GenerationType;

@Entity
@Table(name = "workers")
public class Worker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String code;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(length = 20)
    private String phone;
    
    @Column(nullable = false)
    private LocalDate hiredOn;

    private LocalDate leftOn;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;

    protected Worker() {}

    public Worker(String code, String fullName, String phone, LocalDate hiredOn) {
        this.code = code;
        this.fullName = fullName;
        this.phone = phone;
        this.hiredOn = hiredOn;
    }

    public void leave(LocalDate date) {
        if (date.isBefore(this.hiredOn)) {
            throw new IllegalArgumentException("Ngày ghi không được trước ngày vào làm!");
        }

        this.leftOn = date;
    }

    public Boolean isActive() {
        return this.leftOn != null;
    }

    public Long getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getPhone() {
        return this.phone;
    }

    public LocalDate getHiredOn() {
        return this.hiredOn;
    }

    public LocalDate getLeftOn() {
        return this.leftOn;
    }
}
