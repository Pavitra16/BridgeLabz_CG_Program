import java.util.*;
public class primeFactors {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer>lst = new ArrayList<>();
        for(int i=2;i<=(Math.sqrt(n));i++){
            if(n%i == 0){
                while(n%i==0){
                    lst.add(i);
                    n/=i;
                }
            }
        }
        if(n>1) lst.add(n);
        System.out.print(lst);
    }
}
