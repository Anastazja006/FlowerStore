package service;

import model.Product;
import model.Purchase;

public class PurchaseManager {

    public double calculateTotal(Purchase purchase) {
        double total = 0;

        if (purchase == null || purchase.getProducts() == null ||
                purchase.getProducts().isEmpty()) {
            return 0;
        }

        for (Product product : purchase.getProducts()) {
            total += product.getCalculatedPrice(purchase.isDelivery());
        }

        if (purchase.getDiscountPercent() > 0) {
            total = total * (1 - purchase.getDiscountPercent());
        }

        if (purchase.isDelivery()) {
            total += 80;
        }

        return Math.round(total * 100.0) / 100.0;
    }

    public void printReceipt(Purchase purchase) {
        System.out.println("--- RECEIPT No" + purchase.getPurchaseId() + " ---");
        System.out.println("Customer: " + purchase.getCustomerName());

        for (Product product : purchase.getProducts()) {
            System.out.println(product.getReceiptLabel() + " "
                    + product.getName() + " = "
                    + product.getCalculatedPrice(purchase.isDelivery()));
        }

        double total = calculateTotal(purchase);
        System.out.println("----------------------");
        System.out.println("TOTAL: " + total);

        if (purchase.isPaid()) {
            System.out.println("STATUS: PAID");
        } else {
            System.out.println("STATUS: NOT PAID");
        }
    }
}