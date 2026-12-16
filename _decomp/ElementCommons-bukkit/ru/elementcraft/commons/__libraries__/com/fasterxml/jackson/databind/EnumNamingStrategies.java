// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind;

public class EnumNamingStrategies
{
    private EnumNamingStrategies() {
    }
    
    public static class CamelCaseStrategy implements EnumNamingStrategy
    {
        public static final CamelCaseStrategy INSTANCE;
        
        @Override
        public String convertEnumToExternalName(final String enumName) {
            if (enumName == null) {
                return null;
            }
            final String UNDERSCORE = "_";
            StringBuilder out = null;
            int iterationCnt = 0;
            int lastSeparatorIdx = -1;
            do {
                lastSeparatorIdx = indexIn(enumName, lastSeparatorIdx + 1);
                if (lastSeparatorIdx != -1) {
                    if (iterationCnt == 0) {
                        out = new StringBuilder(enumName.length() + 4 * "_".length());
                        out.append(toLowerCase(enumName.substring(iterationCnt, lastSeparatorIdx)));
                    }
                    else {
                        out.append(normalizeWord(enumName.substring(iterationCnt, lastSeparatorIdx)));
                    }
                    iterationCnt = lastSeparatorIdx + "_".length();
                }
            } while (lastSeparatorIdx != -1);
            if (iterationCnt == 0) {
                return toLowerCase(enumName);
            }
            out.append(normalizeWord(enumName.substring(iterationCnt)));
            return out.toString();
        }
        
        private static int indexIn(final CharSequence sequence, final int start) {
            for (int length = sequence.length(), i = start; i < length; ++i) {
                if ('_' == sequence.charAt(i)) {
                    return i;
                }
            }
            return -1;
        }
        
        private static String normalizeWord(final String word) {
            final int length = word.length();
            if (length == 0) {
                return word;
            }
            return new StringBuilder(length).append(charToUpperCaseIfLower(word.charAt(0))).append(toLowerCase(word.substring(1))).toString();
        }
        
        private static String toLowerCase(final String string) {
            final int length = string.length();
            final StringBuilder builder = new StringBuilder(length);
            for (int i = 0; i < length; ++i) {
                builder.append(charToLowerCaseIfUpper(string.charAt(i)));
            }
            return builder.toString();
        }
        
        private static char charToUpperCaseIfLower(final char c) {
            return Character.isLowerCase(c) ? Character.toUpperCase(c) : c;
        }
        
        private static char charToLowerCaseIfUpper(final char c) {
            return Character.isUpperCase(c) ? Character.toLowerCase(c) : c;
        }
        
        static {
            INSTANCE = new CamelCaseStrategy();
        }
    }
}
