class AmazonProduct {

    public static void main(String[] args) {

        String productName = args[0];
        String productPrice = args[1];
        String productReview = args[2];
        String deliveryDate = args[3];

        System.out.println("Product Name   : " + productName);
        System.out.println("Product Price  : " + productPrice);
        System.out.println("Product Review : " + productReview);
        System.out.println("Delivery Date  : " + deliveryDate);

        orderConfirmed();
    }

    static void orderConfirmed() {
        System.out.println("Your Amazon order is confirmed!");
    }
}