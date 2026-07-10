
    public class Atm{
        public static void main(String[]args){
            double balance=2000;
            double withdraw=500;
            if (withdraw<=balance){
                balance-=withdraw;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance:$" +balance);
            }else{
                System.out.println("Insufficient Balance");
            }
        }
    }

