// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.reactive;

public final class ReferenceUtils
{
    private ReferenceUtils() {
    }
    
    public static <T> void setValue(final Reference<T> reference, final T value) {
        reference.set(value);
    }
}
