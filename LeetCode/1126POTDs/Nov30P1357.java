public class Nov30P1357 {
    class Cashier {
        int n;
        int discount;
        int cnt;
        Map<Integer, Integer> map;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            cnt = 0;
            map = new HashMap<>();
            for (int i = 0; i < products.length; i++) {
                map.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            cnt++;
            double bill = 0;
            for (int i = 0; i < product.length; i++) {
                bill += (double) amount[i] * map.get(product[i]);
            }
            if (cnt % n == 0) {
                bill = bill * (100 - discount) / 100.0;
            }
            return bill;
        }
    }

    /**
     * Your Cashier object will be instantiated and called as such:
     * Cashier obj = new Cashier(n, discount, products, prices);
     * double param_1 = obj.getBill(product,amount);
     */
}
