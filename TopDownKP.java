public class TopDownKP {
    public static void main(String[] args) {
        //...
    }

    int kp(int w[], int v[], int kw, int k, int r[][], int s[][]){
        if(kw == 0 || k == 0){
            return 0;
        }
        if(r[k][kw] > 0){
            return r[k][kw];
        }
        if(w[k] > kw){
            int p = kp(w, v, kw, k-1, r, s);
            r[k][kw] = p; //s[k][kw] = s[k-1][kw]
            return p;
        }
        int p = kp(w, v, kw, k-1, r, s);
        int q = kp(w, v, kw-w[k], k-1, r, s) + v[k];
        if(p > q){
            r[k][kw] = p; //s[k][kw] = s[k-1][kw]
            return p; 
        }else{
            r[k][kw] = q; //s[k][kw] = k
            return q;
        }
    }
}