/**
 * 1. Two Sum (Easy)
 * Link: https://leetcode.com/problems/two-sum/
 * Recognized by: "find a pair that adds up to target"

 * This file: brute force with Scanner input (for local testing).
 *            Time O(n^2), Space O(1)
 */

import java.util.Scanner;
public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(i + " " + j);
                    return;
                }
            }
        }
    }
}
    

