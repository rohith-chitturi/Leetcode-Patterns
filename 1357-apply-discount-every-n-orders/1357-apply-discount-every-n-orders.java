class Cashier {
    int n;
    int discount;
    Map<Integer,Integer> pricemap;
    int customercount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.customercount=0;
        this.pricemap=new HashMap<>(products.length*2);
        for(int i=0;i<products.length;i++){
            pricemap.put(products[i],prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
       customercount++;
       long subtotal=0;
       for(int j=0;j<product.length;j++){
        int up=pricemap.get(product[j]);
        subtotal+=(long) up*amount[j];
       }
       double total=subtotal;
       if(customercount%n==0){
        total=subtotal*((100.0-discount)/100.0);
       }
       return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */