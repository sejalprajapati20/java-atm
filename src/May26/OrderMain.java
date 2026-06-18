package May26;

public class OrderMain {
    public static void main(String[] args) {
        Order order = new Order();

        order=new RegularOrder();
        System.out.println("Regular order amount is: "+order.CalculateFinalAmount(1000));


        order=new PrimeOrder();
        System.out.println("Prime order amount is: "+order.CalculateFinalAmount(1000));


        order=new FestivalOrder();
        System.out.println("Festival order amount is: "+order.CalculateFinalAmount(1000));




    }
}
