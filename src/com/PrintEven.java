package com;

public class PrintEven {
    public static void main(String[] args) {
        for(int i=0;i<=50;i++){
            if(i%2==0){
                System.out.println("Print Even:" +i);
            } else if (i%2!=0) {
                System.out.println("Print Odd:" +i);
            }
        }
    }
}
