class Cashier {
    // Kasadan geçen n. müşteriye % discount kadar indirim yapılır
    // Bundan sonra sıfırlanır ve tekrar n. müşteride indşirim yapılır
    // Kısacası mod n == 0'ı arayacağız
        private int n;
        private int discount;
        private int sayac;
        // products sıralı ancak barkodnumaraları sırasaız ve gerçek hayatta milyarlar olduğu için HashMap kullandık. O(1) hızda :)
        private HashMap<Integer, Integer> price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.sayac = 0;
        this.price = new HashMap<>();

        for(int i=0; i< products.length; i++){
            price.put(products[i], prices[i]);
        }

    }
    
    public double getBill(int[] product, int[] amount) {
        sayac++; // Başka bir yerde kullanmadığımız için tek bu satırda arttırdık ve müşteriler 1'den başladığı için yuakruda 0'dan başlattık
        double ödenecek = 0.0;

        for(int i=0; i< product.length; i++){
            ödenecek += price.get(product[i]) * amount[i];
        }
        
        return sayac % n == 0 ? ödenecek *= (100-discount)/100.0 : ödenecek;
        // 100.0 demeseydik İNT KONTROLÜ YAPARDI
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
