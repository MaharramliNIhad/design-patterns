package structual;

public class Decarator {
}
interface coffe{
    String coffeName();
    double coffePrice();
}
class SimpleCoffe implements coffe{

    @Override
    public String coffeName() {
        return "SimpleCoffe";
    }

    @Override
    public double coffePrice() {
        return 4.5;
    }
}
class MilkDecorator implements coffe{
private final coffe coffe;
public MilkDecorator(coffe coffe) {
    this.coffe = coffe;
}
    @Override
    public String coffeName() {
        return coffe.coffeName()+"Milk";
    }

    @Override
    public double coffePrice() {
        return coffe.coffePrice()+1;
    }
}
