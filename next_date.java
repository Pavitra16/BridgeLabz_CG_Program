/* 
Calendar Next-Day Date Rollover Calculator
Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.Year Rollover: December 31 moves to 01-01 of (year + 1).
Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
Sample Input

Current Date: 28-02-2024
Sample Output

Next Date: 29-02-2024
*/

import java.util.*;
public class next_date{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the current date (dd-mm-yyyy): ");
        String date=sc.nextLine();
        String[] dateFormat = date.split("-");
        int day = Integer.parseInt(dateFormat[0]);
        int month = Integer.parseInt(dateFormat[1]);        
        int year = Integer.parseInt(dateFormat[2]);

        HashMap<Integer, Integer> monthDays = new HashMap<>();
        monthDays.put(1, 31);
        monthDays.put(2, 28);       
        monthDays.put(3, 31);
        monthDays.put(4, 30);
        monthDays.put(5, 31);
        monthDays.put(6, 30);
        monthDays.put(7, 31);
        monthDays.put(8, 31);
        monthDays.put(9, 30);
        monthDays.put(10, 31);
        monthDays.put(11, 30);
        monthDays.put(12, 31);

        if (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) {
            monthDays.put(2, 29);
        }

        day++;
        int maxDays = monthDays.get(month);
        if(day>maxDays){
            day=1;
            month++;
            if(month>12){
                month=1;
                year++;
            }
        }

        System.out.printf("Next date is: %02d-%02d-%04d%n", day, month, year);



    }
}