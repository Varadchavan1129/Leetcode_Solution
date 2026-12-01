class Cashier {
    int n , dis , cust = 0;
    int[] pro , pri;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.dis = discount;
        this.pro = products;
        this.pri = prices;
    }
    
    public double getBill(int[] prod, int[] amt) {
        cust++;
        long bill = 0;

        for(int i=0;i<prod.length;i++){
            for(int j=0;j<pro.length;j++){
                if(pro[j]==prod[i]){
                    bill += (long) pri[j]*amt[i];
                    break;
                }
            }
        }

        if(cust % n ==0) return bill * (100-dis) / 100.0;
        return bill;

    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */