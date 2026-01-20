package com.example;

// [B]02.10
public class Task0210 {
    public static int count11(byte x) {
        int v = x & 0xFF;
        String b = Integer.toBinaryString(v);
        int count = 0;
        for (int i = 0; i < b.length() - 1; i++) {
            if (b.charAt(i) == '1' && b.charAt(i + 1) == '1') count++;
        }
        return count;
    }
}

