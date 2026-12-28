public class Exception3 {
    public static void main(String[] args) {
        int totalAmount = 5000;
        int quantity = 5;

        try {
            System.out.println("Order process started");

            try {
                int pricePerItem = totalAmount / quantity;
                System.out.println("Price per item: " + pricePerItem);
            } catch (ArithmeticException e) {
                System.out.println("Error: Quantity cannot be zero");
            }

            System.out.println("Order details checked");
            int[] orderIds = {101, 102, 103};
            System.out.println("Order ID: " + orderIds[2]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid order ID index");
        } catch (java.lang.Exception e){
            System.out.println("Error: Unable to process the order");
        }

        System.out.println("Application completed");
    }
}