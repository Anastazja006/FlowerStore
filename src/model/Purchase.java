package model;

import java.util.ArrayList;
import java.util.List;

public class Purchase {
    private int purchaseId;
    private List<Product> products = new ArrayList<>();
    private String customerName;
    private boolean isDelivery;
    private double discountPercent;
    private boolean isPaid = false;

    public Purchase(int purchaseId, List<Product> products, String customerName,
                    boolean isDelivery, double discountPercent, boolean isPaid) {
        this.purchaseId = purchaseId;
        this.products = products;
        this.customerName = customerName;
        this.isDelivery = isDelivery;
        this.discountPercent = discountPercent;
        this.isPaid = isPaid;
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public boolean isDelivery() {
        return isDelivery;
    }

    public void setDelivery(boolean delivery) {
        isDelivery = delivery;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public void addProduct(Product product) {
        if (product != null && product.getPrice() > 0) {
            products.add(product);
        }
    }

    public void pay() {
        if (products.isEmpty()) {
            System.out.println("Неможливо оплатити порожнє замовлення.");
            return;
        }
        isPaid = true;
        System.out.println("Замовлення №" + purchaseId + " успішно оплачено.");
    }

    public boolean isValid() {
        if (customerName == null || customerName.isEmpty()) {
            System.out.println("ПОМИЛКА: Не вказано ім'я клієнта.");
            return false;
        }

        if (products.isEmpty()) {
            System.out.println("ПОМИЛКА: Замовлення порожнє.");
            return false;
        }

        if (discountPercent > 0.25) {
            System.out.println("ПОМИЛКА: Неприпустима знижка.");
            return false;
        }

        return true;
    }
}