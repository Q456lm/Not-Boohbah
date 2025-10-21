public class ChangeThisName {
    // TODO 1: Change the class name to CoffeeShop

    public static void main(String[] args) {
        CoffeeOrder dave_order = new CoffeeOrder(); //What we give dave when he says i'll take the usual
        CoffeeOrder bob_order = new CoffeeOrder("Large"); //Bob walks inside a says he just wants a large coffee.
        CoffeeOrder james_order = new CoffeeOrder("Venti", "Macchiato"); //Even the emplyees don't know what he's saying


        //Prints each order.
        System.out.println(dave_order.describeOrder());
        System.out.println(bob_order.describeOrder());
        System.out.println(james_order.describeOrder());

        //Prints the total number of orders.
        System.out.println(CoffeeOrder.getTotalOrders());
    }
}
