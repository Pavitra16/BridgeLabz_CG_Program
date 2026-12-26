import java.util.*;
public class bankDeposit {
    public static void main(String[] args){
        int lst [] = {500,0,1200,99999,300};
        int sum = 0;
        boolean skip = false;
        boolean freeze = false;
        for(int i=0;i<lst.length;i++){
            if(lst[i] == 0){
                skip = true;
                continue;
            }
            if(lst[i]==99999){
                freeze=true;
                break;
            }
            sum+=lst[i];
        }
        if(skip) System.out.println("Skipped canceled slip");
        if(freeze) System.out.println("Emergency freeze triggered!");
        System.out.println("Audited Valid Total: Rs"+sum);
    }
}
