package flowerstore;

import model.AccessoryProduct;
import model.FlowerProduct;
import model.PremiumProduct;
import model.Product;
import model.Purchase;
import service.PurchaseManager;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Product roses = new FlowerProduct("Троянди", 500);
        Product postcard = new AccessoryProduct("Листівка", 70);
        Product premiumBox = new PremiumProduct("Преміум коробка", 300);

        Purchase purchase = new Purchase(
                1,
                new ArrayList<>(),
                "Олена",
                true,
                0.10,
                false
        );

        purchase.addProduct(roses);
        purchase.addProduct(postcard);
        purchase.addProduct(premiumBox);

        PurchaseManager manager = new PurchaseManager();

        if (purchase.isValid()) {
            manager.printReceipt(purchase);

            System.out.println("\n--- Оплата ---");
            purchase.pay();

            manager.printReceipt(purchase);
        }
    }
}