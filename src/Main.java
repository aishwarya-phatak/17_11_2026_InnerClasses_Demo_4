//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Order order = new Order();
    order.placeOrder();

    Order order1 = new Order(12341,
            "Snehal");
    order1.placeOrder();
}