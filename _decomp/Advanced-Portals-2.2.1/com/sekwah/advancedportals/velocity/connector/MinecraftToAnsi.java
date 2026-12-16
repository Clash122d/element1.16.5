// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.velocity.connector;

import java.util.HashMap;
import java.util.Map;

public class MinecraftToAnsi
{
    private static final Map<Character, String> minecraftToAnsiMap;
    
    public static String convert(final String text) {
        final StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); ++i) {
            if (text.charAt(i) == '§' && i + 1 < text.length()) {
                final char code = Character.toLowerCase(text.charAt(i + 1));
                final String ansiCode = MinecraftToAnsi.minecraftToAnsiMap.getOrDefault(code, "");
                result.append(ansiCode);
                ++i;
            }
            else {
                result.append(text.charAt(i));
            }
        }
        result.append("\u001b[0m");
        return result.toString();
    }
    
    static {
        (minecraftToAnsiMap = new HashMap<Character, String>()).put('0', "\u001b[30m");
        MinecraftToAnsi.minecraftToAnsiMap.put('1', "\u001b[34m");
        MinecraftToAnsi.minecraftToAnsiMap.put('2', "\u001b[32m");
        MinecraftToAnsi.minecraftToAnsiMap.put('3', "\u001b[36m");
        MinecraftToAnsi.minecraftToAnsiMap.put('4', "\u001b[31m");
        MinecraftToAnsi.minecraftToAnsiMap.put('5', "\u001b[35m");
        MinecraftToAnsi.minecraftToAnsiMap.put('6', "\u001b[33m");
        MinecraftToAnsi.minecraftToAnsiMap.put('7', "\u001b[37m");
        MinecraftToAnsi.minecraftToAnsiMap.put('8', "\u001b[90m");
        MinecraftToAnsi.minecraftToAnsiMap.put('9', "\u001b[94m");
        MinecraftToAnsi.minecraftToAnsiMap.put('a', "\u001b[92m");
        MinecraftToAnsi.minecraftToAnsiMap.put('b', "\u001b[96m");
        MinecraftToAnsi.minecraftToAnsiMap.put('c', "\u001b[91m");
        MinecraftToAnsi.minecraftToAnsiMap.put('d', "\u001b[95m");
        MinecraftToAnsi.minecraftToAnsiMap.put('e', "\u001b[93m");
        MinecraftToAnsi.minecraftToAnsiMap.put('f', "\u001b[97m");
        MinecraftToAnsi.minecraftToAnsiMap.put('k', "\u001b[5m");
        MinecraftToAnsi.minecraftToAnsiMap.put('l', "\u001b[1m");
        MinecraftToAnsi.minecraftToAnsiMap.put('m', "\u001b[9m");
        MinecraftToAnsi.minecraftToAnsiMap.put('n', "\u001b[4m");
        MinecraftToAnsi.minecraftToAnsiMap.put('o', "\u001b[3m");
        MinecraftToAnsi.minecraftToAnsiMap.put('r', "\u001b[0m");
    }
}
