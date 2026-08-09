public class ApplePay implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("processing ApplePay payment of $"+amount);
    }
}
