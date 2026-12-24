package InventorySystem;

public class Demo {

    public static void main(String[] args) {
        InventoryService inventory = new InventoryService();
        inventory.addProduct(new Electronics(1, "Charger", 10, 5, 18));
        inventory.addProduct(new Electronics(2, "AC", 500, 5, 24));
        inventory.addProduct(new Clothing(3, "Shirt", 2, 20, "S"));


        try {
            inventory.purchaseProduct(1, 5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            inventory.purchaseProduct(2, 5);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        inventory.restockProduct(1, 1);

       try {
            inventory.purchaseProduct(1, 50);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } 

        inventory.getProducts().forEach(System.out::println);


        inventory.getProducts().stream()
            .filter(p -> p.getStockQuantity()==0)
            .forEach(System.out::println);

        inventory.getProducts().stream()
            .filter(p -> p instanceof Electronics)
            .map(e -> (Electronics) e)
            .filter(p -> p.getWarrantyMonths()>12)
            .forEach(System.out::println);

    }
}
