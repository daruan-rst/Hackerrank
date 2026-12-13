package com.hackerrank.java.datastructures.javahashset;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Solution {
    //FIX ME: Evaluate the pairs later

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        List<String> lines = new ArrayList<>();
        for (int i = 0; i < t; i++) {
            String line = sc.next();
            lines.add(line);
        }

        sc.close();

        HashSet<String> verifiedLines = new HashSet<>();

        int uniquePairs = 0;
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!verifiedLines.contains(line)){
                uniquePairs++;
                verifiedLines.add(line);
            }
            System.out.println(uniquePairs);
        }
    }
}
