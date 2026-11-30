package agh.po.symulator;

public class Position {
    private double x;
    private double y;

    void aktualizujPozycje(double deltaX, double deltaY) {

    }
    public String getPozycje(){

    }

    public void positionUpdate(double deltaX,double deltaY){
        this.x += deltaX;
        this.y += deltaY;
    }
    public void move(double dt, double V, Position target) {

        if (target != null) {
            double distance = Math.sqrt(Math.pow(target.x - x, 2) + Math.pow(target.y - y, 2));


            double dx = V * dt * (target.x - x) / distance;
            double dy = V * dt * (target.y - y) / distance;

        }
    }


    public String getPosition(){
        return "("+x+ "," +y+ ")";
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
