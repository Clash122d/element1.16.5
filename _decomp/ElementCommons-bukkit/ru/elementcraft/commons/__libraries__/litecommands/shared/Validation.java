// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.shared;

import java.util.Collection;

public final class Validation
{
    private Validation() {
    }
    
    public static void isTrue(final boolean value, final String message) {
        if (!value) {
            throw new IllegalStateException(message);
        }
    }
    
    public static void isFalse(final boolean value, final String message) {
        if (value) {
            throw new IllegalStateException(message);
        }
    }
    
    public static void isNotNull(final Object value, final String message) {
        if (value == null) {
            throw new IllegalStateException(message);
        }
    }
    
    public static void isNull(final Object value, final String message) {
        if (value != null) {
            throw new IllegalStateException(message);
        }
    }
    
    public static void isEmpty(final Collection<?> value, final String message) {
        if (!value.isEmpty()) {
            throw new IllegalStateException(message);
        }
    }
    
    public static void isNotEmpty(final Collection<?> value, final String message) {
        if (value.isEmpty()) {
            throw new IllegalStateException(message);
        }
    }
}
