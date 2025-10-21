public class CoffeeOrder {

    //defines variables to be changed later.
    String size;
    String type;
    private String orderID;
    static int totalOrders;

    CoffeeOrder(){//Default Constructor
        size = "medium";
        type = "black";
        totalOrders++;
    }


    CoffeeOrder(String size){ //Runs if only one String given.
        this.size = size;//Sets string given to size.
        type = "black";
        totalOrders++;
    }


    CoffeeOrder(String size, String type){ //Runs if two Strings given
        //Sets strings given.
        this.size = size;
        this.type = type;
        totalOrders++;
    }

    public String describeOrder(){
        return "Order: "+size+" "+type;
    }


    // TODO 8: Add a static method getTotalOrders() to return totalOrders
    public static int getTotalOrders(){
        return totalOrders;
    }
}
