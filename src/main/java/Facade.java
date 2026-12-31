class PaymentService {
    public void makePayment(Integer accountId,Integer amount){
        System.out.println("Payment of " + amount +  "    is done by  " + accountId) ;
    }
}
class SeatReservationService{
    public void reserveSeat(Integer movieId,Integer seatNo ){
        System.out.println("Seat no" + seatNo + "reserved for movie " + movieId);
    }
}
class TicketGenerationServie{
    public void printTicket(Integer movieId,Integer seatNo){
        System.out.println("Ticket is printed");
    }
}

class NotificationService{
    public void notify(String email){
        System.out.println("Email is sent to customer on id given as" + email);
    }
}

class TicketBookingFacade {
   private PaymentService paymentService;
   private SeatReservationService seatReservationService;
   private TicketGenerationServie ticketGenerationServie;
   private NotificationService  notificationService;

   public TicketBookingFacade(){
       this.paymentService= new PaymentService();
       this.seatReservationService= new SeatReservationService();
       this.ticketGenerationServie= new TicketGenerationServie();
       this.notificationService= new NotificationService();
   }
   public void  bookticket(Integer accountId,Integer movieId, Integer amount ,Integer seatno, String gmail){
       paymentService.makePayment(accountId,amount);
       seatReservationService.reserveSeat(movieId,seatno);
       ticketGenerationServie.printTicket(movieId,seatno);
       notificationService.notify(gmail);

       System.out.println("Process done succesfully");
   }


}



public class Facade {
    public static void main(String[] args){
        TicketBookingFacade mv= new TicketBookingFacade();
        mv.bookticket(10,20,200,45,"dp@123.com");
    }
}
