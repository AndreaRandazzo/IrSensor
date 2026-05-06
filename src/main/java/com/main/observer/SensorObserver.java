package com.main.observer;

import com.main.State;

/**
 * @author andrearandazzo
 */
public interface SensorObserver {

    void onStateChanged(State state);
}
