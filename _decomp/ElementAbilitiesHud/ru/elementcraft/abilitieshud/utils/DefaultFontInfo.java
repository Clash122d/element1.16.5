// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import java.util.HashMap;
import lombok.Generated;
import java.util.Map;

public final class DefaultFontInfo
{
    private static Map<Character, Integer> charLength;
    
    public static int getWidth(final char character) {
        return DefaultFontInfo.charLength.getOrDefault(character, 0) + 1;
    }
    
    public static int getWidth(final String text) {
        return text.replaceAll("[§,&].", "").chars().reduce(0, (a, x) -> a + getWidth((char)x));
    }
    
    @Generated
    private DefaultFontInfo() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DefaultFontInfo.charLength = new HashMap<Character, Integer>() {
            {
                this.put('A', 5);
                this.put('a', 5);
                this.put('B', 5);
                this.put('b', 5);
                this.put('C', 5);
                this.put('c', 5);
                this.put('D', 5);
                this.put('d', 5);
                this.put('E', 5);
                this.put('e', 5);
                this.put('F', 5);
                this.put('f', 4);
                this.put('G', 5);
                this.put('g', 5);
                this.put('H', 5);
                this.put('h', 5);
                this.put('I', 3);
                this.put('i', 1);
                this.put('J', 5);
                this.put('j', 5);
                this.put('K', 5);
                this.put('k', 4);
                this.put('L', 5);
                this.put('l', 2);
                this.put('M', 5);
                this.put('m', 5);
                this.put('N', 5);
                this.put('n', 5);
                this.put('O', 5);
                this.put('o', 5);
                this.put('P', 5);
                this.put('p', 5);
                this.put('Q', 5);
                this.put('q', 5);
                this.put('R', 5);
                this.put('r', 5);
                this.put('S', 5);
                this.put('s', 5);
                this.put('T', 5);
                this.put('t', 3);
                this.put('U', 5);
                this.put('u', 5);
                this.put('V', 5);
                this.put('v', 5);
                this.put('W', 5);
                this.put('w', 5);
                this.put('X', 5);
                this.put('x', 5);
                this.put('Y', 5);
                this.put('y', 5);
                this.put('Z', 5);
                this.put('z', 5);
                this.put('1', 5);
                this.put('2', 5);
                this.put('3', 5);
                this.put('4', 5);
                this.put('5', 5);
                this.put('6', 5);
                this.put('7', 5);
                this.put('8', 5);
                this.put('9', 5);
                this.put('0', 5);
                this.put('!', 1);
                this.put('@', 6);
                this.put('#', 5);
                this.put('$', 5);
                this.put('%', 5);
                this.put('^', 5);
                this.put('&', 5);
                this.put('*', 3);
                this.put('(', 3);
                this.put(')', 3);
                this.put('-', 5);
                this.put('_', 5);
                this.put('+', 5);
                this.put('=', 5);
                this.put('{', 4);
                this.put('}', 4);
                this.put('[', 3);
                this.put(']', 3);
                this.put(':', 1);
                this.put(';', 2);
                this.put('\"', 4);
                this.put('\'', 2);
                this.put('<', 4);
                this.put('>', 4);
                this.put('?', 5);
                this.put('/', 5);
                this.put('\\', 5);
                this.put('|', 1);
                this.put('~', 6);
                this.put('`', 2);
                this.put('.', 1);
                this.put(',', 2);
                this.put(' ', 3);
                this.put('\u0410', 5);
                this.put('\u0411', 5);
                this.put('\u0412', 5);
                this.put('\u0413', 5);
                this.put('\u0415', 5);
                this.put('\u0423', 5);
                this.put('\u0417', 5);
                this.put('\u0418', 5);
                this.put('\u0419', 5);
                this.put('\u041a', 5);
                this.put('\u041b', 5);
                this.put('\u041c', 5);
                this.put('\u041d', 5);
                this.put('\u041e', 5);
                this.put('\u041f', 5);
                this.put('\u0420', 5);
                this.put('\u0421', 5);
                this.put('\u0422', 5);
                this.put('\u0425', 5);
                this.put('\u0427', 5);
                this.put('\u042c', 5);
                this.put('\u042d', 5);
                this.put('\u042f', 5);
                this.put('\u0430', 5);
                this.put('\u0431', 5);
                this.put('\u0432', 5);
                this.put('\u0436', 5);
                this.put('\u0437', 5);
                this.put('\u0438', 5);
                this.put('\u0439', 5);
                this.put('\u043b', 5);
                this.put('\u043c', 5);
                this.put('\u043d', 5);
                this.put('\u043e', 5);
                this.put('\u043f', 5);
                this.put('\u0440', 5);
                this.put('\u0441', 5);
                this.put('\u0442', 5);
                this.put('\u0443', 5);
                this.put('\u0444', 5);
                this.put('\u0445', 5);
                this.put('\u0446', 5);
                this.put('\u0447', 5);
                this.put('\u0448', 5);
                this.put('\u044c', 5);
                this.put('\u044d', 5);
                this.put('\u0435', 5);
                this.put('\u044f', 5);
                this.put('\u0433', 4);
                this.put('\u043a', 4);
                this.put('\u0449', 6);
                this.put('\u044a', 6);
                this.put('\u044b', 6);
                this.put('\u0434', 6);
                this.put('\u042a', 6);
                this.put('\u0426', 6);
                this.put('\u0414', 6);
                this.put('\u0416', 7);
                this.put('\u0424', 7);
                this.put('\u0428', 7);
                this.put('\u042b', 7);
                this.put('\u042e', 7);
                this.put('\u044e', 7);
                this.put('\u0429', 8);
            }
        };
    }
}
