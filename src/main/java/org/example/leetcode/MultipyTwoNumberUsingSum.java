package org.example.leetcode;

public class MultipyTwoNumberUsingSum {
    public static int multiplyNumber(int number, int times){
        int result = 0;
        if(number == 0 || times == 0){
            return result;
        }
        for(int i=0; i<times; i++){
            result = result + number;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("mutiply " +multiplyNumber(2,3));
    }
}
