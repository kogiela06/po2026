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
            engine.start();
        }
    }

    public void stop() {
        wlaczony = false;
        predkosc = 0.0;
        if (engine != null) {
            engine.stop();
        }
    }

    public void dodajGazu() {
        if (!wlaczony || engine == null) {
            return;
        }
        engine.increase();
    }

    public void ujmijGazu() {
        if (engine == null) {
            return;
        }
        engine.decrease(); // lub zmniejszenie obrotów w Engine
    }

    public void zwiekszBieg() {
        if (gearbox != null) {
            gearbox.gearUp(); // dopasuj do swojej klasy Gearbox
        }
    }

    public void zmniejszBieg() {
        if (gearbox != null) {
            gearbox.gearDown(); // dopasuj do swojej klasy Gearbox
        }
    }

    public void wcisnijSprzeglo() {
        if (clutch != null) {
            clutch.wcisnij();
        }
    }

    public void zwolnijSprzeglo() {
        if (clutch != null) {
            clutch.zwolnij();
        }
    }

    public String getModel() {
        return model;
    }

    public String getNrRejestracyjny() {
        return nrRejestracyjny;
    }

    public double getWaga() {
        return waga;
    }

    public double getPredkosc() {
        return predkosc;
    }

    public boolean isWlaczony() {
        return wlaczony;
    }

    public Engine getEngine() {
        return engine;
    }

    public Gearbox getGearbox() {
        return gearbox;
    }

    public Clutch getClutch() {
        return clutch;
    }
}