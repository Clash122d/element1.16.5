// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.kyori;

public interface Key extends Comparable<Key>
{
    public static final String MINECRAFT_NAMESPACE = "minecraft";
    
    default Key of(final String string) {
        return of(string, ':');
    }
    
    default Key of(final String string, final char character) {
        final int index = string.indexOf(character);
        final String namespace = (index >= 1) ? string.substring(0, index) : "minecraft";
        final String value = (index >= 0) ? string.substring(index + 1) : string;
        return of(namespace, value);
    }
    
    default Key of(final String namespace, final String value) {
        return new KeyImpl(namespace, value);
    }
    
    String namespace();
    
    String value();
    
    String asString();
    
    public static final class ParseException extends RuntimeException
    {
        ParseException(final String message) {
            super(message);
        }
    }
}
