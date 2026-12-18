/*
Clock Angle Between Hour and Minute Hands
Scenario
At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
1. Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
2. Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
Problem Requirement
Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
Sample Input


Time: 3:30
Sample Output


Smaller Hand Angle at 3:30 -> 75.0 degrees
 */
import java.util.*;

public class clock_angle {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.print("Time: ");
        String time=sc.nextLine();

        String[] parts=time.split(":");

        int hour=Integer.parseInt(parts[0]);
        int minute=Integer.parseInt(parts[1]);

        if(hour<0||hour>23||minute<0||minute>59) {
            System.out.println("Invalid Time");
            sc.close();
            return;
        }

        double hourAngle=(hour%12)*30+minute*0.5;
        double minuteAngle=minute*6;

        double angle=Math.abs(hourAngle-minuteAngle);

        if(angle>180) {
            angle=360-angle;
        }

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n",time,angle);

        sc.close();
    }
}
