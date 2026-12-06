package learn.with.me.model;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class Job {

    private final UUID id;
    private final String name;
    private final LocalDateTime createdAt;
    private JobStatus status;

    // Normal application constructor: generate a new ID automatically.
    public Job(String name) {
        this(UUID.randomUUID(), name);
    }

    // Explicit-ID constructor: useful for controlled tests and duplicate-ID scenarios.
    public Job(UUID id, String name) {
        if (id == null) {
            throw new IllegalArgumentException("Job ID cannot be null");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Job name cannot be null or blank");
        }

        this.id = id;
        this.name = name;
        this.status = JobStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public JobStatus getStatus() {
        return status;
    }

    public void setStatus(JobStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Job status cannot be null");
        }
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Job other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Job{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}
