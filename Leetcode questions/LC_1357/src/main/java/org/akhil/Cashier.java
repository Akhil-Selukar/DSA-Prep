package org.akhil;

import java.util.HashMap;
import java.util.Map;

class Cashier {

    int custNo;
    Map<Integer, Integer> priceForProduct;
    int discount;
    int n;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount = discount;
        this.n = n;
        custNo = 0;

        priceForProduct = new HashMap<>();

        for(int i=0; i<products.length; i++){
            priceForProduct.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        custNo++;
        double bill = 0;

        for(int i=0; i<product.length; i++){
            bill = bill + (amount[i] * priceForProduct.get(product[i]));
        }

        if(custNo % n == 0){
            return (bill * ((100.0 - discount)/100));
        }

        return bill;
    }
}