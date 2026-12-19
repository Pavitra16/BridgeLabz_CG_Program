/*
Hotel Room Tariff With Season, Weekend & Breakfast Rules
Scenario
At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.
1. Base & Season: Apply 25% peak uplift directly onto the base nightly rate.
2. Per-Night Extras: Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.
Problem Requirement
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.
Sample Input


Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
Sample Output


Nightly Rate : Rs 5850.003-Night Total: Rs 17550.00
 */
import java.util.*;

public class hotel_tariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season? (Y/N): ");
        char peak = sc.next().charAt(0);

        System.out.print("Weekend? (Y/N): ");
        char weekend = sc.next().charAt(0);

        System.out.print("Breakfast? (Y/N): ");
        char breakfast = sc.next().charAt(0);

        double baseRate;
        if (room == 'S') {
            baseRate = 2500;
        }
        else if (room == 'D') {
            baseRate = 4000;
        }
        else if (room == 'U') {
            baseRate = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            sc.close();
            return;
        }
        if (peak == 'Y') {
            baseRate = baseRate * 1.25;
        }
        double nightlyRate = baseRate;
        if (weekend == 'Y') {
            nightlyRate += 500;
        }
        if (breakfast == 'Y') {
            nightlyRate += 350;
        }
        double total = nightlyRate * nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, total);
    }
}

