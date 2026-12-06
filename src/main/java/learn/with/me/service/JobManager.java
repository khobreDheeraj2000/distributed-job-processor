package learn.with.me.service;

import learn.with.me.model.Job;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class JobManager {

    // This version is intentionally single-threaded.
    private final Map<UUID, Job> jobs = new HashMap<>();

    public boolean submitJob(Job job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }

        // With this HashMap-based, single-threaded version, this is sufficient.
        if (jobs.containsKey(job.getId())) {
            return false;
        }

        jobs.put(job.getId(), job);
        return true;
    }

    public Optional<Job> getJob(UUID id) {
        if (id == null) {
            throw new IllegalArgumentException("Job ID cannot be null");
        }

        return Optional.ofNullable(jobs.get(id));
    }

    public List<Job> getAllJobs() {
        // Returns a separate, unmodifiable list.
        // The Job objects themselves are still the same mutable objects.
        return List.copyOf(new ArrayList<>(jobs.values()));
    }
}
