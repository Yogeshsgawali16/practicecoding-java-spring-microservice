package com.Executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public interface Executor {

	void execute(Runnable runnable);

	ExecutorService executorService = Executors.newFixedThreadPool(3);

	ScheduledExecutorService executorService2 = Executors.newScheduledThreadPool(1);




scheduler.schedule(() -> {
    System.out.println("Hello after 3 seconds");
}, 3, TimeUnit.SECONDS);
}
