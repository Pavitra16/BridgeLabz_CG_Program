/*
11. University Ending Score & Honors Standing Converter
Scenario
At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
1. Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
2. Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
Problem Requirement
Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
Sample Input


Marks: 92, 88, 90
Sample Output


Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction

 */

import java.util.*;

public class score_check {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three subject marks: ");
        System.out.print("Subject 1: ");
        int mark1=sc.nextInt();
        System.out.print("Subject 2: ");
        int mark2=sc.nextInt();
        System.out.print("Subject 3: ");
        int mark3=sc.nextInt();

        double percentage=(mark1+mark2+mark3)/3.0;
        double score=percentage/10.0;

        String curr="Fail";

        if(mark1<40||mark2<40||mark3<40) curr="Fail";
        else if(score>=8.5&&mark1>=50&&mark2>=50&&mark3>=50) curr="First Division with Distinction";
        else if(score>=6.0) curr="First Division";
        else if(score>=4.0) curr="Pass";
        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                          percentage,score,curr);

        sc.close();
    }
}
