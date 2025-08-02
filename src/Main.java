//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();

        double heightMeter1 = 1.87;
        double weightKilo1 = 98;
        System.out.println("Индекс массы тела: " + service.calculate(heightMeter1,weightKilo1));

        double heightMeter2 = 2;
        double weightKilo2 = 120;
        System.out.println("Индекс массы тела: " + service.calculate(heightMeter2,weightKilo2));

        double heightMeter3 = 1.55;
        double weightKilo3 = 55;
        System.out.println("Индекс массы тела: " + service.calculate(heightMeter3,weightKilo3));
    }
}