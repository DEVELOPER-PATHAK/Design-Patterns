interface PaymentGateway {
    void pay(Integer orderId, Integer amount);
}
class PayU implements PaymentGateway {
    @Override
    public void pay(Integer orderId, Integer amount){
        System.out.println("Amount  " + amount +"   having  " + orderId + "  is done using PAYU");
    }
}
class RazorpayAPI{
    public void  makePayment(Integer orderId,Integer amount){
        System.out.println("Amount  " + amount +"   having  " + orderId + "  is done using RazorPay");
    }
}
class RazorpayAdapter implements PaymentGateway{
    private RazorpayAPI razor;

    public RazorpayAdapter() {
        this.razor= new RazorpayAPI();
    }

    @Override
    public void pay(Integer orderId,Integer amount){
        razor.makePayment(orderId,amount);
    }

}
class CheckoutService {
    private PaymentGateway ps;
    CheckoutService(PaymentGateway ps){
        this.ps=ps;
    }
    public void checkout(Integer orderId,Integer amount){
        ps.pay(orderId,amount);
    }

}
public class Adapter {
    public static void main(String[] args){

        CheckoutService pg= new CheckoutService(new PayU());
        pg.checkout(10,100);

        CheckoutService pg2= new CheckoutService(new RazorpayAdapter());
        pg2.checkout(15,200);

    }
}
