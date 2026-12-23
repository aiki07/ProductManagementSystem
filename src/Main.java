public class Main{
    public static void main(String[] args){
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Mechanical Keyboard");
        products[0].setCategory("Electronics");
        products[0].setPrice(89.99);

        products[1] = new Product("Desk Lamp", "Lighting", 34.50);

        products[2] = new Product();
        products[2].setName("Sketchbook");
        products[2].setCategory("Stationery");
        products[2].setPrice(14.00);

        products[3] = new Product("Wireless Mouse", "Electronics", 45.00);

        products[4] = new Product("Canvas Tote", "Accessories", 19.75);

        System.out.println("==== PRODUCT MANAGEMENT SYSTEM ====");
        for (int i=0;i < products.length;i++){
            System.out.println(products[i]);
        }

    }
}
