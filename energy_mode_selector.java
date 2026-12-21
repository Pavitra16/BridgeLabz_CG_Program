/*
9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input


Season: 'S' (Summer) | Room Temp: 26 C
Sample Output


Season: Summer | Temp: 26 C -> Mode: Eco Cool
 */
import java.util.*;

public class energy_mode_selector {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter season (S/W): ");
        char season=sc.next().toUpperCase().charAt(0);
        System.out.print("Enter room temperature: ");
        double temp=sc.nextDouble();

        String mode="";

        if(season=='S') {
            if(temp>28) {
                mode="High Cool";
            } else if(temp>=23) {
                mode="Eco Cool";
            } else {
                mode="Fan Only";
            }
        } else if(season=='W') {
            if(temp<16) {
                mode="High Heat";
            } else if(temp<=22) {
                mode="Eco Heat";
            } else {
                mode="Fan Only";
            }
        } else {
            System.out.println("Invalid Season");
            sc.close();
            return;
        }

        String seasonName=(season=='S')?"Summer":"Winter";
        System.out.println("Season: "+seasonName+" | Temp: "+temp+" C -> Mode: "+mode);

    }
}

