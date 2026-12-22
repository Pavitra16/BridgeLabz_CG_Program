/*
Spiral Clockwise 3x3 Warehouse Shelf Walk
Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
1. Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. Output: Print all 9 visited bin numbers in spiral order.
Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
Sample Input


3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Sample Output


Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
 */
import java.util.*;

public class spiral_matrix {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter n: ");
        int n=sc.nextInt();
        int[][] arr=new int[n][n];
        System.out.println("Enter matrix elements:");
        for(int i=0;i<n;i++) {
            for(int j=0;j<n;j++) {
                arr[i][j]=sc.nextInt();
            }
        }
        int top=0;
        int bottom=n-1;
        int lt=0;
        int rgt=n-1;
        boolean first=true;

        while(top<=bottom&&lt<=rgt) {

            for(int i=lt;i<=rgt;i++) {
                if(!first) {
                    System.out.print(", ");
                }
                System.out.print(arr[top][i]);
                first=false;
            }
            top++;

            for(int i=top;i<=bottom;i++) {
                if(!first) {
                    System.out.print(", ");
                }
                System.out.print(arr[i][rgt]);
                first=false;
            }
            rgt--;

            if(top<=bottom) {
                for(int i=rgt;i>=lt;i--) {
                    if(!first) {
                        System.out.print(", ");
                    }
                    System.out.print(arr[bottom][i]);
                    first=false;
                }
                bottom--;
            }
            if(lt<=rgt) {
                for(int i=bottom;i>=top;i--) {
                    if(!first) {
                        System.out.print(", ");
                    }
                    System.out.print(arr[i][lt]);
                    first=false;
                }
                lt++;
            }
        }


    }
}