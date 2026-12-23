/*
Stock Price Single Buy-Then-Sell Best Profit
Scenario
Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
1. Buy Before Sell: Always update minimum price seen strictly up to today.
2. Output: Print best profit and buy/sell prices.
Problem Requirement
Find the maximum profit from one buy followed by one later sell across 6 daily prices.
Sample Input


Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
Sample Output


Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
 */
import java.util.*;
public class stockPrice{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
        }
        int min=arr[0];
        int profit=0;
        int buy=0;
        int sell=0;
        for(int i=1;i<arr.length;i++){
            if(arr[i]-min>profit){
                profit=arr[i]-min;
                buy=min;
                sell=arr[i];
            }
            if(arr[i]<min) min=arr[i];
        }
        System.out.println("Profit: "+profit);
        System.out.println("Buy price: "+buy);
        System.out.println("Sell price:"+sell);
    }
}