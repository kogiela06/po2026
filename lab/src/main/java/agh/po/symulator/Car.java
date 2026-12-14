package agh.po.symulator;

public class Car {
    private String model;
    private String nrRejestracyjny;
    private double waga;
    private double predkosc;
    private boolean wlaczony;

    private Engine engine;
    private Gearbox gearbox;
    private Clutch clutch;

    public Car(String model, String nrRejestracyjny, double waga,
               Engine engine, Gearbox gearbox, Clutch clutch) {
        this.model = model;
        this.nrRejestracyjny = nrRejestracyjny;
        this.waga = waga;
        this.predkosc = 0.0;
        this.wlaczony = false;
        this.engine = engine;
        this.gearbox = gearbox;
        this.clutch = clutch;
    }

    public void start() {
        wlaczony = true;
        if (engine != null) {
            engine.wlacz(); // dopasuj do metod w swojej klasie Engine
        }
    }

    public void stop() {
        wlaczony = false;
        predkosc = 0.0;
        if (engine != null) {
            engine.wylacz(); // dopasuj do metod w swojej klasie Engine
        }
    }

    }
    void stop(){

    }
}
