package agh.po.symulator;

public class Engine extends Component {
    int maxObroty;
    int Obroty;

    public Engine(String producent, String model, int maxObroty){
        this.maxObroty = maxObroty;
        this.Obroty=0;
    }
    public void Start() {
        this.Obroty = Math.min(800, maxObroty);
    }
    public void Stop(){
        this.Obroty=0;

    }
    public void increase(int deltaObroty){
        this.Obroty = Math.min(maxObroty,this.Obroty + deltaObroty);
    }
    public void decrease(int deltaObroty){
        this.Obroty = Math.min(0,this.Obroty - deltaObroty);
    }
    public int getObroty() {
        return Obroty;
    }
    public int getMaxObroty() {
        return maxObroty;
    }
    }


