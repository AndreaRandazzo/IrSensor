package com.main.observer;

import com.main.State;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

import static java.util.concurrent.TimeUnit.SECONDS;

/**
 * @author andrearandazzo
 */
public class Gate implements SensorObserver {

    private final ScheduledExecutorService scheduledExecutorService =  Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> scheduledFuture = null;

    @Override
    public void onStateChanged(State state) {
        if (state.equals(State.BEAM_CLEAR)) {
            System.out.println("Tra 5 secondi il cancella si chiuderà");
            scheduledFuture = scheduledExecutorService.schedule(() -> System.out.println("Cancello: fascio libero, mi chiudo")
                    , 5, SECONDS);
        } else if (state.equals(State.BEAM_BLOCKED)) {
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                scheduledFuture = null;
            }
            System.out.println("Cancello: fascio bloccato, timer annullato, rimango aperto");
        }
    }

    public void shutdown() {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        scheduledExecutorService.shutdown();
    }
}
