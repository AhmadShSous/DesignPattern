public class Main {
    public static void main(String[] args) {
        PaymentService service = new PaymentService(new PayPal());
        service.pay(100);
    }
    // if you want add another way u can do it without edit on the another class now just adding the new class and
    //this class implements to interface ok then just make this:
    //PaymentService service = new PaymentService(new newClass());
    //        service.pay(100);
}
