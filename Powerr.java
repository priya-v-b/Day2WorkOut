public class Powerr {
    public static int power(int base,int exponent){
int res=1;
for(int i=1;i<=exponent;i++){
    res=res*base;
}
System.out.println(res);
return res;
    }
    public static void main(String[] args) {
        int result=power(2,4);
        System.out.println("The Result is: "+result);
    }
}