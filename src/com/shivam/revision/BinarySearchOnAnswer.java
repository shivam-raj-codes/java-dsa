package com.shivam.revision;

public class BinarySearchOnAnswer {
    public static void main(String[] args) {
        BinarySearchOnAnswer obj = new BinarySearchOnAnswer();
        long n = 40;
        System.out.println(obj.floorSqrt(n, 0, n));
    }

    long ans = -1;
    public long floorSqrt(long n, long start, long end) {
        while (start <= end) {
            long mid = start + (end - start) / 2;

            if(mid * mid == n) {
                return mid;
            }

            else if(mid * mid < n) {
                // store best possible closest answer so far
                ans = mid; /// is potential answer, as its closest not too big

                /// search in right
                start = mid + 1;
            }

            else {
                /// too bigger
                end = mid - 1;
            }
        }

        return ans;
    }
}
