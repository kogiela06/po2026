package agh.po.symulator;

public class Clutch extends Component {
    private boolean stanSprzegla;

    public Clutch(String name, double weight, double price) {
        
        this.stanSprzegla = false;
    }

    public void wcisnij() {
        stanSprzegla = true;
    }

    public void zwolnij() {
        stanSprzegla = false;
    }

    public boolean isStanSprzegla() {
        return stanSprzegla;
    }

    public String getStanOpis() {
        return stanSprzegla ? "Naciśnięte" : "Zwolnione";
    }
}

