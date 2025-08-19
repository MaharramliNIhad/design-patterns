package creational;

public class Factory {
}
interface Calculator{
    void calculate(int a, int b);
}
class Add implements Calculator{
    public void calculate(int a, int b) {
        System.out.println(a + b);;
    }
}
class Subtract implements Calculator{
    public void calculate(int a, int b) {
        System.out.println(a - b);;
    }
}
class CalculatorFactory {
    public Calculator createCalculator(String type, int a, int b) {
        if (type.equals("add")) {
            new Add().calculate(a, b);
            return new Add();
        } else if (type.equals("subtract")) {
            new Subtract().calculate(a, b);
            return new Subtract();
        }
        return null;
    }

    public static void main(String[] args) {
        CalculatorFactory factory = new CalculatorFactory();
        Calculator calculator = factory.createCalculator("add", 2, 3);
    }
}