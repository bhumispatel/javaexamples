package org.example.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
Given a pattern and a string s, find if s follows the same pattern.

        Here follow means a full match, such that there is a bijection between a letter in pattern and a non-empty word in s. Specifically:

        Each letter in pattern maps to exactly one unique word in s.
        Each unique word in s maps to exactly one letter in pattern.
        No two letters map to the same word, and no two words map to the same letter.


        Example 1:

        Input: pattern = "abba", s = "dog cat cat dog"

        Output: true

        Explanation:

        The bijection can be established as:

        'a' maps to "dog".
        'b' maps to "cat".
        Example 2:

        Input: pattern = "abba", s = "dog cat cat fish"

        Output: false

        Example 3:

        Input: pattern = "aaaa", s = "dog cat cat dog"

        Output: false
*/
public class WordPatternSame {
    private boolean checkPattern(String pattern, String inputStr){
        String[] tokens = inputStr.split("\\s+");
        System.out.println(Arrays.toString(tokens));

        if(pattern.length() != tokens.length) return false;
        Map<Character, String> c2w = new HashMap<>();
        Map<String, Character> w2c = new HashMap<>();
        for(int i = 0 ; i < pattern.length(); i++)
        {
            char c = pattern.charAt(i);
            String s = tokens[i];
            if(c2w.containsKey(c)){
                if(!c2w.get(c).equals(s)) return false;
            } else {
                c2w.put(c, s);
            }
            if(w2c.containsKey(s)){
                if(w2c.get(s) != c) return false;
            } else {
                w2c.put(s, c);
            }
        }
        for(char arr : c2w.keySet()) {
            System.out.println("keyset " + arr);
        }
        for(String s : c2w.values()) {
            System.out.println("valueset " + s);
        }

        return true;
    }
    public static void main(String[] args) {
        WordPatternSame pattern = new WordPatternSame();
        System.out.println(pattern.checkPattern("abba", "dog cat cat dog"));
    }
}
