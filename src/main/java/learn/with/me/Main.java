package learn.with.me;

import learn.with.me.model.Job;
import learn.with.me.service.JobManager;
import learn.with.me.service.JobProcessor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class Main {

    public static void main(String[] args) {
        Job job1 = new Job("python");
        Job job2 = new Job("java");
        Job job3 = new Job("react");
        Job job4 = null;

        JobManager jobManager = new JobManager();

        List<Job> jobsToSubmit = List.of(job1, job2, job3, job1);

        System.out.println("Initially created jobs: " + jobsToSubmit);

        for (Job job : jobsToSubmit) {
            boolean submitted = jobManager.submitJob(job);
            System.out.println(
                    "Job ID: " + job.getId()
                            + " | Submitted: " + submitted
                            + " | Status: " + job.getStatus()
            );
        }

        Optional<Job> foundJob = jobManager.getJob(job1.getId());
        System.out.println("Retrieved job: " + foundJob.orElse(null));

        UUID unknownId = UUID.randomUUID();
        Optional<Job> unknownJob = jobManager.getJob(unknownId);
        System.out.println("Unknown job found: " + unknownJob.isPresent());

        System.out.println("All registered jobs: " + jobManager.getAllJobs());

        // Two different Job objects with the same ID.
        UUID duplicateId = UUID.randomUUID();
        Job duplicateA = new Job(duplicateId, "duplicate-A");
        Job duplicateB = new Job(duplicateId, "duplicate-B");

        System.out.println("First object submitted: " + jobManager.submitJob(duplicateA));
        System.out.println("Second object submitted: " + jobManager.submitJob(duplicateB));

        System.out.println("Stored object for duplicate ID: "
                + jobManager.getJob(duplicateId).orElse(null));

        JobProcessor jobProcessor = new JobProcessor();

        List<Future<String>> submittedJobs = new ArrayList<>();
        for(Job job: jobsToSubmit){
            Future<String> future = jobProcessor.submitJob(job);
            submittedJobs.add(future);
        }

        for(Future<String> future : submittedJobs){
            if (Thread.currentThread().isInterrupted()) {
                break;
            }
            process(future);
        }


        Future<String> future = jobProcessor.submitJob(job4);
        process(future);

        jobProcessor.stopProcess();
    }

    static void process(Future<String> future){
        try {
            String status = future.get();
            System.out.println("Job status: " + status);
        } catch (InterruptedException e) {
            System.out.println("Error class: " + e.getClass() + " Message :" + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            System.out.println("Error class: " + cause.getClass() + " Message :" + cause.getMessage());
        }
    }
}
