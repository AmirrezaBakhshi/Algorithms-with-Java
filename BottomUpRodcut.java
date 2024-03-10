public class BottomUpRodcut{
    public static void main(String[] args) {
        //
    }

    public int rodcut(int p[], int n, int s[]){
        int r[] = new int[n+1];
        r[0] = 0;
        r[1] = p[1];
        for(int i = 2; i <= n; ++i){
            int max = -1;
            for(int k = 1; k <= i; ++k){
                int q = p[k] + r[i-k];
                if(q>max){
                    max = q;
                    s[i] = k;
                }
            }
            r[i] = max;

        }
        return r[n];
    }
}