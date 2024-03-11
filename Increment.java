public class Increment {
    public static void main(String[] args) {
        //...
    }
    public static void increment1(int a[]){
        int k = a.length;
        for(int i = k - 1; i >= 0; i--){
            if(a[i] == 1){
                a[i] = 0;
            }else{
                a[i] = 1;
                return;
            }
        }
    }

    public static void increment2(int a[]){
        int i = a.length - 1;
        while(i >= 0 && a[i] == 1){
            a[i] = 0;
            i--;
        }
        if (i>=0){
            a[i] = 1;
        }
    }
}