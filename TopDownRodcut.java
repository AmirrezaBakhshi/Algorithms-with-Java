public class TopDownRodcut{
    public static void main(String[] args) {
        int[] price = {1, 12, 14, 15, 10, 3, 11, 2};
        int[] revenue = new int[price.length];
        TopDownRodcut rodcut1 = new TopDownRodcut();
        int res = rodcut1.rodcut(price, 5, revenue);
        System.out.println(res);
    }


    public int rodcut(int p[], int i, int r[]){
        if(i <= 1){
            return p[i];
        }

        if(r[i] > 0){
            return r[i];
        }

        int max = -1;
        for(int k=1; k<=i; ++k){
            int q = p[k] + rodcut(p, i-k, r);
            if(q>max){
                max = q;
            }
        }
        r[i] = max;
        return max;
    }
}