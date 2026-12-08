package com.shivam.revision;

public class FirstOccurrenceInSortedArray {
    public static void main(String[] args) {
        int[] arr = {3, 3, 3, 4, 4, 4, 7, 9, 12};
        int target = 3;
        firstOccurrence(arr, target, 0, arr.length - 1);

        lastOccurrence(arr, target, 0, arr.length - 1);
    }

    public static void firstOccurrence(int[] arr, int target, int s, int e) {
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if(arr[mid] == target) {
                // check for first Occurrence
                if(mid == s || arr[mid - 1] != target) {
                    /// we got first occurrence
                    System.out.println("First occurrence index: " + mid);
                    return;
                }
                else {
                    e = mid - 1;
                }
            }
            else if (arr[mid] > target) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        System.out.println("Target element does not exist in array");
    }

    public static void lastOccurrence(int[] arr, int target, int s, int e) {
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if(arr[mid] == target) {
                // check for first Occurrence
                if(mid == e || arr[mid + 1] != target) {
                    /// we got first occurrence
                    System.out.println("Last occurrence index: " + mid);
                    return;
                }
                else {
                    s = mid + 1;
                }
            }
            else if (arr[mid] > target) {
                e = mid - 1;
            }
            else {
                s = mid + 1;
            }
        }

        System.out.println("Target element does not exist in array");
    }
}
