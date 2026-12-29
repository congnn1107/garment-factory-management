package com.nguyenngoccong.garment_factory.worker;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WorkerService {
    private final WorkerRepository workers;

    public WorkerService(WorkerRepository workers) {
        this.workers = workers;
    }

    @Transactional
    public WorkerResponse create(CreateWorkerRequest req) {
        if (workers.existsByCode(req.code())) {
            throw new DuplicateWorkerCodeException(req.code());
        }

        Worker worker = new Worker(req.code(), req.fullName(), req.phone(), req.hiredOn());

        return WorkerResponse.from(workers.save(worker));
    }
}
