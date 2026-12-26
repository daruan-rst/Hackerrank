package com.hackerrank.java.datastructures.javadequeue;

import java.util.*;
import java.util.stream.Collectors;

public class Solution {
    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner in = new Scanner(System.in);
        Deque deque = new ArrayDeque<Integer>();
        int n = in.nextInt();
        int m = in.nextInt();

        for (int i = 0; i < n; i++) {
            int num = in.nextInt();
            deque.add(num);
        }

        int distinct = 0;
        for (int i = 0; i < n-m + 1; i++) {
            List crrArray = deque.stream()
                    .toList()
                    .stream()
                    .distinct()
                    .toList();

            distinct = Math.max(distinct, crrArray.size());
        }

        System.out.println(distinct);
    }
}




