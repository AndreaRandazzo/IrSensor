package com.main.sensor;

import com.main.State;
import com.main.observer.SensorObserver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author andrearandazzo
 */
public class IrSensor implements Runnable {

    private List<SensorObserver> observers =  new ArrayList<>();
    private AtomicBoolean state = new AtomicBoolean(false);
    private AtomicBoolean running = new AtomicBoolean(false);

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
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
                stop();
            }
        }
    }

    public List<SensorObserver> getObservers() {
        return observers;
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
    public void setRunning(boolean running) {}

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
        if (state) {
            return State.BEAM_BLOCKED;
        } else {
            return State.BEAM_CLEAR;
        }
    }
}
