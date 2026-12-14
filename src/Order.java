public class Order {
    private int orderId;
    private String customerName;

    Order(){
        this.orderId = 1002;
        this.customerName = "Siddhesh";
    }

    Order(int orderId, String customerName){
        this.orderId = orderId;
        this.customerName = customerName;
    }

    void placeOrder(){
        IO.println("Order id is : " + orderId +
                " for the customer : " + customerName);

        //anonymous inner class -  no name id defined for this class, directly object creation
        Notification notification = new Notification() {
            @Override
            public void sendNotification() {
                IO.println("Send Notification method called");
                IO.println("Order for " + customerName + " is placed successfully!");
            }
        };
        notification.sendNotification();
    }
}