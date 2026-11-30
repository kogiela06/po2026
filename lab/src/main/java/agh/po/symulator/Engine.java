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
