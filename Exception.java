public class Exception {
    public static void main(String[] args){
        int totalAmount = 5000;
        int quantity = 0;
        try{
            System.out.println("Order process started");
            try{
                int pricePerItem = totalAmount / quantity;
                System.out.println("Price for item :"+pricePerItem);
            }
            catch(ArithmeticException e){
                System.out.println("Error: Quantity cannot be zero");
            }
            System.out.println("Order details checked");
            int[] orderIds = {101, 102, 103};
            System.out.println("order id:"+orderIds[5]);
        }catch(Exception e){
            System.out.println("Error: unable to process the order");
        }
        System.out.println("Application completed");
    }
}
