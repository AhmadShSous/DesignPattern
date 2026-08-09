public class CreditCard implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("processing CreditCard payment of $"+amount);

    }
}
