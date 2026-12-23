/*
Number Triangle Pascal Rows Builder (5 Rows)
Scenario
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is [1], Row 2 is [1, 1], Row 3 is [1, 2, 1], and every inner entry equals the sum of the two entries directly above it.
Construct all 5 rows neatly and display each row.
Outer Edges: Every row starts and ends with 1.
Inner Rule: Entry (r, c) equals (r-1, c-1) plus (r-1, c).
Problem Requirement
Generate and print the first 5 rows of Pascal's number triangle.
Sample Input
Rows: 5
Sample Output
1 1 1 1 2 1 1 3 3 1 1 4 6 4 1
 */

import java.util.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class pascal_triangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Rows: ");
        int n = sc.nextInt();

        List<Integer> previous = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            List<Integer> current = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    current.add(1);
                }
                else {
                    int sum = previous.get(j - 1) + previous.get(j);
                    current.add(sum);
                }
            }

            for (int j = 0; j < current.size(); j++) {
                System.out.print(current.get(j) + " ");
            }

            System.out.println();

            previous = current;
        }

    }
}
