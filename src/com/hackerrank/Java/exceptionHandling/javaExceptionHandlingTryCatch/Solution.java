package com.hackerrank.Java.exceptionHandling.javaExceptionHandlingTryCatch;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan = new Scanner(System.in);

        try {
            int x = scan.nextInt();
            int y = scan.nextInt();
            int z = x / y;
            System.out.println(z);
        }catch (InputMismatchException e){
            System.out.println(e.getClass().toString().replace("class ",""));
        } catch (Exception e){
            System.out.println(e);
        }

        scan.close();
    }
}
