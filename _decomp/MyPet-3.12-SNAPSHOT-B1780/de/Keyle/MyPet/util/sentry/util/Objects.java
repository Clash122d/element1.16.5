// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.util;

public final class Objects
{
    private Objects() {
    }
    
    public static <T> T requireNonNull(final T obj, final String message) {
        if (obj == null) {
            throw new NullPointerException(message);
        }
        return obj;
    }
    
    public static <T> T requireNonNull(final T obj) {
        if (obj == null) {
            throw new NullPointerException();
        }
        return obj;
    }
}
