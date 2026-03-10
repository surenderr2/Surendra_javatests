package com.example;

public class RemovingDuplicates {
public static void main(String[] args) {
    String str = "hello world hello java";
    String[] words = str.split(" ");
    StringBuilder result = new StringBuilder();

    for (String word : words) {
        if (result.indexOf(word) == -1) {
            result.append(word).append(" ");
        }
    }

    System.out.println("String after removing duplicates: " + result.toString().trim());
}   
}
