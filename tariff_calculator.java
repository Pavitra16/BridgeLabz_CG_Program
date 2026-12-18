
import java.util.Scanner;

public class tariff_calculator {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.print("Enter zone (N/S/E/W): ");
        char zone=sc.next().toUpperCase().charAt(0);

        System.out.print("Enter weight (kg): ");
        double weight=sc.nextDouble();

        System.out.print("Is cargo hazardous? (Y/N): ");
        char hazardous=sc.next().toUpperCase().charAt(0);

        System.out.print("Is priority overnight? (Y/N): ");
        char priority=sc.next().toUpperCase().charAt(0);

        double rate=0;

        switch(zone) {
            case 'N': rate=12; break;
            case 'S': rate=15; break;
            case 'E': rate=18; break;
            case 'W': rate=14; break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        double baseCharge=weight*rate;

        double heavyFee=0;
        if(weight>50) {
            heavyFee=baseCharge*0.10;
        }

        double hazardFee=0;
        if(hazardous=='Y') {
            hazardFee=500;
        }

        double total=baseCharge+heavyFee+hazardFee;

        if(priority=='Y') {
            total*=1.25;
        }

        System.out.printf("%nZone Base Charge   : Rs %.2f%n",baseCharge);
        System.out.printf("Heavy Fee (10%%)    : Rs %.2f%n",heavyFee);
        System.out.printf("Hazard Escort Fee  : Rs %.2f%n",hazardFee);
        System.out.printf("Priority Total     : Rs %.2f%n",total);

        sc.close();
    }
}
