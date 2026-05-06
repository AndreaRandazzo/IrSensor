package com.main.observer;

import com.main.State;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

import static java.util.concurrent.TimeUnit.SECONDS;

/**
 * @author andrearandazzo
 */
public class AlarmSystem implements SensorObserver {

    private final ScheduledExecutorService scheduledExecutorService =  Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> scheduledFuture = null;

    @Override
    public void onStateChanged(State state) {
        if (state.equals(State.BEAM_CLEAR)) {
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                scheduledFuture = null;
                System.out.println("Allarme disinserito: chiamata alla sicurezza annullata");
            } else {
                System.out.println("Tutto tranquillo, nessun allarme attivo");
            }
        } else if (state.equals(State.BEAM_BLOCKED)) {
            scheduledFuture = scheduledExecutorService.schedule(
                    () -> System.out.println("Sicurezza allertata!"),
                    5, SECONDS
            );
            System.out.println("Intruso rilevato! Chiamo la sicurezza tra 5 secondi");
        }
    }

    public void shutdown() {
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        scheduledExecutorService.shutdown();
    }
}
