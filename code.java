//326. Power of Three in java...

// https://leetcode.com/problems/power-of-three/
// Given an integer n, return true if it is a power of three. Otherwise, return false.

class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<=0)  return false;
        while(n%3==0){
            n /= 3;
        }
        return n==1;
    }
}

// Alternative solution using logarithm


class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<0) return false;
        for(int i = 0;i<20;i++){
            if(Math.pow(3,i) == n) return true;
        }
        return false;
    }
}