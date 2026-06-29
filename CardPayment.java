public class CardPayment implements PaymentMethod {
    private String cardNumber;

    public CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount) {
        String maskedCard = cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Processing Card payment of ₹" + amount + " using card " + maskedCard);
        System.out.println("Payment Successful!");
    }
}