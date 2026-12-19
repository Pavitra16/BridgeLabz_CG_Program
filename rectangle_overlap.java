/*
Warehouse Four-Corner Overlap Rectangle Checker
Scenario
At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
Check both zones and also report the overlapping area in square meters if they collide.
Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
Verdict: Overlap exists when width > 0 AND height > 0.
Problem Requirement
Detect whether two axis-aligned rectangles overlap and compute the overlap area.
Sample Input


Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
Sample Output


Zones Overlap: Yes | Overlap Area: 4 sq.m
 */
import java.util.*;

public class rectangle_overlap {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Zone 1 Coordinates:");
        System.out.println("Bottom-left(x1,y1):");
        System.out.print("x1: ");
        int x1=sc.nextInt();
        System.out.print("y1: ");
        int y1=sc.nextInt();
        System.out.println("Top-right(x2,y2):");
        System.out.print("x2: ");
        int x2=sc.nextInt();
        System.out.print("y2: ");
        int y2=sc.nextInt();

        System.out.println("Zone 2 Coordinates:");
        System.out.println("Bottom-left(x3,y3):");
        System.out.print("x3: ");
        int x3=sc.nextInt();
        System.out.print("y3: ");
        int y3=sc.nextInt();
        System.out.println("Top-right(x4,y4):");
        System.out.print("x4: ");
        int x4=sc.nextInt();
        System.out.print("y4: ");
        int y4=sc.nextInt();

        int width = Math.min(x2,x4) - Math.max(x1,x3);
        int ht = Math.min(y2,y4) - Math.max(y1,y3);

        if(width>0 && ht>0){
            int area = width*ht;
            System.out.println("Zone Overlap: Yes");
            System.out.println("Overlap Area: "+area+" sq.m");
            return;
        }
        System.out.println("Zone Overlap: No");
        

    }
}
