package com.main.environment;

import com.main.sensor.IrSensor;

import java.util.Scanner;

/**
 * @author andrearandazzo
 */
public class SimulatedEnvironment {

    private final IrSensor sensor;
    private final Scanner scanner = new Scanner(System.in);

    public SimulatedEnvironment(IrSensor sensor) {
        this.sensor = sensor;
    }

    public void handle(String command) {
        switch (command) {
            case "b":
                sensor.setState(true);
                break;
            case "c":
                sensor.setState(false);
                break;
            case "q":
                sensor.stop();
                break;
        }
    }

    public void run() {
        while (true) {
            try {
                String command = scanner.nextLine();
                handle(command);
                if (!sensor.isRunning()) {
                    break;
                }
            }  catch (Exception e) {
                System.out.println(e.getMessage());
                break;
            }
        }
    }

}
