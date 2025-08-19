package behavioral;

public interface Strategy {
    void pay(int amount);
}
class CreditCard implements Strategy {
    public void pay(int amount) {
        System.out.println("credit card payed " + amount);
    }
}
class DebitCard implements Strategy {
    public void pay(int amount) {
        System.out.println("debit card payed " + amount);
    }
}
class PaymentStrategy{
    Strategy strategy;
    void setStrategy(Strategy strategy){
        this.strategy = strategy;
    }
    void pay(int amount){
        strategy.pay(amount);
    }

    public static void main(String[] args) {
        PaymentStrategy paymentStrategy = new PaymentStrategy();
        paymentStrategy.setStrategy(new CreditCard());
        paymentStrategy.pay(33);
        paymentStrategy.setStrategy(new DebitCard());
        paymentStrategy.pay(20);
    }
}