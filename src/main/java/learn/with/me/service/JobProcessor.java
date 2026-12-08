package learn.with.me.service;

import learn.with.me.model.Job;
import learn.with.me.model.JobStatus;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class JobProcessor implements Runnable {
    public JobProcessor(JobManager jobManager) {
        this.jobManager = jobManager;
    }
    private final JobManager jobManager;
    ExecutorService executor = Executors.newFixedThreadPool(3);

    private void processJob(Job job){
        job.setStatus(JobStatus.RUNNING);
        System.out.println("executed on thread" + " Thread.currentThread().getName()");
        try {
            Thread.sleep(2000);
            job.setStatus(JobStatus.COMPLETED);
        } catch (InterruptedException e) {
            job.setStatus(JobStatus.COMPLETED);
            throw new RuntimeException(e);
        }
    }

    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()){
            Job job = null;
            try {
                job = jobManager.jobQueue.take();
                Job finalJob = job;
                executor.submit(() ->processJob(finalJob));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }
    }
}
