public class BottomUpMatrixchain {
    public static void main(String[] args) {
        //...
    }

    int matrixchain(int p[], int r[][], int s[][]){
        int n = p.length - 1;
        for(int l=1; l < n; ++l){
            // l is the length of the problem
            for(int i = 0; i < n-l; ++i){
                int j = i + l;
                int min = Integer.MAX_VALUE;
                for (int k = i; k < j; ++k){
                    int q = r[i][k] + r[k+1][j] + p[i]*p[k+1]*p[j];
                    if(q < min){
                        min = q;
                        s[i][j] = k;
                    }
                }
                r[i][j] = min;
            }
        }
        return r[0][n-1];
    }
}
