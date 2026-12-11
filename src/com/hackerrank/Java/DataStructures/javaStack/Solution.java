package com.hackerrank.Java.DataStructures.javaStack;

import java.util.Scanner;
import java.util.Stack;

class Solution {

    public static void main(String[] argh) {
        Scanner sc = new Scanner(System.in);

        Stack<String[]> lines = new Stack<>();

        while (sc.hasNext()) {
            String input = sc.next();
            lines.push(input.split(""));
            //Complete the code
        }

        for (String[] line : lines) {
            System.out.println(balancedString(line));
        }

        sc.close();

    }

    static boolean balancedString(String[] line) {

        if (line.length == 0) {
            return true;
        }


        boolean isOpenBracker = false;
        boolean isOpenSquareBracker = false;
        boolean isOpenBraces = false;

        int brackerCounter = 0; //(
        int squareBrackerCounter = 0; //[
        int bracesCounter = 0; //{
        for (String element : line) {
            switch (element) {
                case "(":
                    brackerCounter++;
                    isOpenBracker = true;
                    break;
                case ")":
                    brackerCounter--;
                    isOpenBracker = false;
                    break;
                case "[":
                    squareBrackerCounter++;
                    isOpenSquareBracker = true;
                    break;
                case "]":
                    squareBrackerCounter--;
                    isOpenSquareBracker = false;
                    break;
                case "{":
                    bracesCounter++;
                    isOpenBraces = true;
                    break;
                case "}":
                    bracesCounter--;
                    isOpenBraces = false;
                    break;
                default:
                    //
            }

        }

        boolean isEverythingClosed = !(isOpenBracker ||
                                        isOpenSquareBracker ||
                                        isOpenBraces);

        return isEverythingClosed &&
                bracesCounter == 0 &&
                squareBrackerCounter == 0 &&
                brackerCounter == 0;
    }
}






