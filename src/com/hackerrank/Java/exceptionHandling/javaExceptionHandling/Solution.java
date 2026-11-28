package com.hackerrank.Java.exceptionHandling.javaExceptionHandling;

import java.io.*;
import java.util.*;

public class Solution {

    private static int n;
    private static int p;
    private static Exception e;

    public static void main(String[] args) throws Exception {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scan = new Scanner(System.in);
        while (scan.hasNext()) {
            String line = scan.nextLine();
            n = Integer.valueOf(line.split(" ")[0]);
            p = Integer.valueOf(line.split(" ")[1]);
            if (n < 0 || p < 0) {
                e = new Exception("n or p should not be negative.");
                System.out.println(e);
            } else if (n == 0 && p == 0) {
                e =  new Exception("n and p should not be zero.");
                System.out.println(e);
            } else {
                System.out.println((int) Math.pow(n, p));
            }
        }

        scan.close();

    }
}
