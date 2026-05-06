package com.main;

import com.main.environment.SimulatedEnvironment;
import com.main.observer.AlarmSystem;
import com.main.observer.Gate;
import com.main.sensor.IrSensor;

public class Main {
    public static void main(String[] args) {
        System.out.println("""
                Comandi:\s
                Premi 'b' per bloccare il sensore
                Premi 'c' per liberare \
                il sensore
                Premi 'q' per uscire""");
        Gate gate = new Gate();
        AlarmSystem alarmSystem = new AlarmSystem();
        IrSensor irSensor = new IrSensor();
        irSensor.addObserver(gate);
        irSensor.addObserver(alarmSystem);
        SimulatedEnvironment environment = new SimulatedEnvironment(irSensor);
        Thread irSensorThread = new Thread(irSensor);
        irSensorThread.start();
        environment.run();
        gate.shutdown();
        alarmSystem.shutdown();
    }
}