public class TopDownMatrixchain {
    public static void main(String[] args) {
        //...
    }

    public int matrixchain(int p[], int i, int j, int r[][], int s[][]){
        if(i==j){
            return 0;
        }
        if(r[i][j] > 0){
            return r[i][j];
        }
        int min = Integer.MAX_VALUE;
        for(int k = i; k < j; ++k){
            int q = matrixchain(p, i, k, r, s) + matrixchain(p,k+1, j, r, s) + p[i]*p[k+1]*p[j+1];
            if(q < min){
                min = q;
                s[i][j] = k;
            }
        }
        r[i][j] = min;
        return min;
    }
}
