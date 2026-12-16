// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

public final class PessimisticNumberParser
{
    private PessimisticNumberParser() {
    }
    
    public static Integer toNumberOrNull(final String parameterName) {
        if (isValidNumber(parameterName)) {
            try {
                return Integer.valueOf(parameterName);
            }
            catch (final NumberFormatException ex) {}
        }
        return null;
    }
    
    private static boolean isValidNumber(final String parameterName) {
        if (parameterName.length() == 0) {
            return false;
        }
        final char firstDigit = parameterName.charAt(0);
        if (Character.isDigit(firstDigit) || '-' == firstDigit || '+' == firstDigit) {
            for (int i = 1; i < parameterName.length(); ++i) {
                if (!Character.isDigit(parameterName.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
