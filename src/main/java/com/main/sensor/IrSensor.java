package com.main.sensor;

import com.main.State;
import com.main.observer.SensorObserver;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author andrearandazzo
 */
public class IrSensor implements Runnable {

    private final CopyOnWriteArrayList<SensorObserver> observers = new CopyOnWriteArrayList<>();
    private final AtomicBoolean state = new AtomicBoolean(false);
    private final AtomicBoolean running = new AtomicBoolean(false);

    @Override
    public void run() {
        start();
        boolean lastState = false;
        while (running.get()) {
            boolean currentState = state.get();
            if (currentState != lastState) {
                lastState = currentState;
                notifyObservers();
            }
            try {
                // Intentional polling: the sensor checks beam state every second
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                stop();
            }
        }
    }

    public void addObserver(SensorObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(SensorObserver observer) {
        observers.remove(observer);
    }

    public boolean getState() {
        return state.get();
    }

    public void setState(boolean state) {
        this.state.set(state);
    }

    public boolean isRunning() {
        return running.get();
    }

    public void start() {
        running.set(true);
    }

    public void stop() {
        running.set(false);
    }

    private void notifyObservers() {
        for (SensorObserver observer : observers) {
            observer.onStateChanged(mapState(this.getState()));
        }
    }

    private State mapState(boolean state) {
        return state ? State.BEAM_BLOCKED : State.BEAM_CLEAR;
    }
}
