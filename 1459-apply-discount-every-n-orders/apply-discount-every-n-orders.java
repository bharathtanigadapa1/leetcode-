import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private int customerCount;
    private final Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>(products.length * 2);

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        long subtotal = 0;

        for (int j = 0; j < product.length; j++) {
            int price = priceMap.get(product[j]);
            subtotal += (long) price * amount[j];
        }

        double total = subtotal;
        if (customerCount % n == 0) {
            total = subtotal * ((100.0 - discount) / 100.0);
        }

        return total;
    }
}