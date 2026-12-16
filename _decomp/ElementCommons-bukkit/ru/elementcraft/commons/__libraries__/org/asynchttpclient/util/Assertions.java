// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.util;

public final class Assertions
{
    private Assertions() {
    }
    
    public static <T> T assertNotNull(final T value, final String name) {
        if (value == null) {
            throw new NullPointerException(name);
        }
        return value;
    }
    
    public static String assertNotEmpty(final String value, final String name) {
        assertNotNull(value, name);
        if (value.length() == 0) {
            throw new IllegalArgumentException("empty " + name);
        }
        return value;
    }
}
