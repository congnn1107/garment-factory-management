package com.nguyenngoccong.garment_factory.worker;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("api/workers")
public class WorkerController {
    private final WorkerService service;

    public WorkerController(WorkerService service) {
        this.service = service;
    }

    @PostMapping    
    public ResponseEntity<WorkerResponse> create(
        @Valid 
        @RequestBody
        CreateWorkerRequest req
    ) {
        WorkerResponse created = service.create(req);

        return ResponseEntity.created(URI.create("api/workers" + created.id())).body(created);
    }
}
