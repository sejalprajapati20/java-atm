package May26;

public class FestivalOrder extends Order {
    double CalculateFinalAmount(double amount) {
        return amount - (amount * 0.20);
    }
}



