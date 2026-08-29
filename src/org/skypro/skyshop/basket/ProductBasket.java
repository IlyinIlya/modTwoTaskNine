package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    // Basket contains a list of products
    private final Map<String, List<Product>> products = new HashMap<>();

    //Method for adding a product to the basket
    public void addProduct(Product product) {
        String nameProduct = product.getName();
        products.computeIfAbsent(nameProduct, k -> new ArrayList<>()).add(product);
    }

    //Method for obtaining the total basket cost
    public int getTotalBasketCost() {
        return products.values()
                .stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice).sum();
    }

    //Method counts special products
    public long countSpecialProducts() {
        return products.values()
                .stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial).count();
    }

    //Method prints the basket contents
    public void printBasketContents() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
        } else {
            products.values()
                    .stream()
                    .flatMap(Collection::stream)
                    .forEach(System.out::println);
            System.out.println("Итого: " + getTotalBasketCost());
            System.out.println("Специальных товаров: " + countSpecialProducts());
        }

    }

    //Method for checking a product in the basket by name
    public boolean checkProductName(String productName) {
        return products.containsKey(productName);
    }

    //Method for clearing the basket
    public void clearBasket() {
        products.clear();
    }

    public List<Product> basketRemoveProductByName(String name) {
        List<Product> basketItemsRemove = products.remove(name);

        if (basketItemsRemove == null) {
            return new ArrayList<>();
        }
        return basketItemsRemove;
    }
}
