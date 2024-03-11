public class ButtomUpKP {
    public static void main(String[] args) {
        //...
    }

    int kp(int w[], int v[], int n, int kw, int r[][], int s[][]){

        for(int k=1; k<=n; ++k){
            for(int w_k = 1; w_k <= kw; ++w_k){
                //r[k, w_k]
                if(w[k] > w_k){
                    r[k][w_k] = r[k-1][w_k]; // s[k][w_k] = s[k-1][w_k];
                }else{
                    int p = r[k-1][w_k];
                    int q = r[k-1][w_k - w[k]] + v[k];
                    if (p > q){
                        r[k][w_k] = p; //s[k][w_k] = s[k-1][w_k];
                    }else{
                        r[k][w_k] = q; //s[k][w_k] = k;
                    }
                }
            }
        }
        return r[n][kw];
    }
}
