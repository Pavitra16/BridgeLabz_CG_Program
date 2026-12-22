 /*
 Terrain Map Saddle-Point Lookout Spotter
Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
1. Dual Condition: Cell must be minimum in its row and maximum in its column.
2. Output: Print the value and 1-based row/column position.
Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
Sample Input


Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
Sample Output



Saddle Point: 15 at (Row 3, Col 1)
  */

import java.util.*;
public class saddle_point{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int a[][] = new int[n][n];
        System.out.println("Enter elements: ");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int min = a[i][0];
            int mincol = 0;
            for(int j=1;j<n;j++){
                if(a[i][j]<min){
                    min = a[i][j];
                    mincol = j;
                }
            }
            boolean found = true;
            for(int k=0;k<n;k++){
                if(a[k][mincol]>min){
                    found = false;
                }
            }
            if(found){
                System.out.println("Saddle Point: "+min);
                System.out.println("Row:"+(i+1)+" Col:"+(mincol+1));
            }
        }
    }
}