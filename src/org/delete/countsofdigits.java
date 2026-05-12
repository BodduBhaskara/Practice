package org.delete;


class Engine {
	
	
	
	
    public void start() {
        System.out.println("Engine started.");
    }
    public void stop() {
        System.out.println("Engine stopped.");
    }
}

class Car {
    // Car "has an" Engine
      Engine engine; 

    public Car() {
        this.engine = new Engine(); // Engine is created when Car is created
    }

    public void startCar() {
    	
        engine.start(); // Car uses the functionality of Engine
        System.out.println("Car is running.");
    }
}

public class countsofdigits {
    public static void main(String[] args) {
        Car myCar = new Car();
        
        
        myCar.startCar();
    }
}
