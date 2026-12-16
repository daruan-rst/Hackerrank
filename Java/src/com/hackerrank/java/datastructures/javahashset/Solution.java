package com.hackerrank.java.datastructures.javahashset;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    /**
     * If you solve the exercise based on the instructions that say (a,b) != (b,a), it will fail on test case 5.
     * Test case 5 has around 15 duplicate entries in the form of (ae ec) and (ec ae) which it considers
     * to be the same entry (a,b) = (b,a). Thus contradicting the instructions. Sooo, you have to sort your pairs
     * before concatenating them and putting them in the hashmap as others have already shown:
     * if (pair_left[i].compareTo(pair_right[i]) < 0)
     * input6.txt are the input for the Test Case 5
     */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        List<String> lines = new ArrayList<>();
        for (int i = 0; i < t; i++) {
            String line = sc.next() + " " + sc.next();
            lines.add(line);
        }

        sc.close();

        HashSet<String> verifiedLines = new HashSet<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (!verifiedLines.contains(line)){
                verifiedLines.add(line);
            }
            System.out.println(verifiedLines.size());
        }
    }
}
