// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.multilib.util;

public class StringAddition
{
    public static String add(final String A, final String B) {
        if (A == null) {
            return B;
        }
        try {
            final long a = Long.parseLong(A);
            final long b = Long.parseLong(B);
            return Long.toString(a + b);
        }
        catch (final NumberFormatException ex) {
            try {
                final double a2 = Double.parseDouble(A);
                final double b2 = Double.parseDouble(B);
                return Double.toString(a2 + b2);
            }
            catch (final NumberFormatException ex2) {
                return B;
            }
        }
    }
}
