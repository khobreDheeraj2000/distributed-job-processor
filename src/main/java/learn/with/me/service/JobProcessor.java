package learn.with.me.service;

import learn.with.me.model.Job;
import learn.with.me.model.JobStatus;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class JobProcessor {

    private final ExecutorService executor = Executors.newFixedThreadPool(3);

    private String processJob(Job job){
        if(job.getName().equals("python")) {
            job.setStatus(JobStatus.FAILED);
            throw new RuntimeException("Something went wrong");
        }
        job.setStatus(JobStatus.RUNNING);
        System.out.println("Job Id " + job.getId() + " processed on thread " +  Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
            if(job.getName().equals("java")){
                job.setStatus(JobStatus.FAILED);
                return "Job " + job.getId() + " Failed.";
            }

            job.setStatus(JobStatus.COMPLETED);
            return "Job " + job.getId() + " completed successfully.";
        } catch (InterruptedException e) {
            job.setStatus(JobStatus.FAILED);
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    public Future<String> submitJob(Job job) {
        if(job == null) throw new IllegalArgumentException("Job can not be null");
        return executor.submit(()->processJob(job));
    }

    public void stopProcess(){
        executor.shutdown();
        boolean terminated = false;
        try {
            terminated = executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        if(!terminated){
            executor.shutdownNow();
        }
    }
}
