public class BmiService {
    public int calculate(double heightMeter, double weightKilo){
        int index;
        index = (int)(weightKilo / (heightMeter *heightMeter));
        return index;
    }
}
