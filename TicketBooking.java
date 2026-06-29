public class TicketBooking {
    private static final double TICKET_PRICE = 500.0;

    public static void bookTicket(String customerName, int quantity, PaymentMethod paymentProcessor) {
        double totalCost = TICKET_PRICE * quantity;
        System.out.println("\n TICKET BOOKING");
        System.out.println("Customer: " + customerName);
        System.out.println("Tickets: " + quantity + " | Total Bill: ₹" + totalCost);
        paymentProcessor.processPayment(totalCost);
    }
}