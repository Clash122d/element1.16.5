// 
// Decompiled by Procyon v0.6.0
// 

package me.main__.util.SerializationConfig;

public interface Validator<T>
{
    T validateChange(final String p0, final T p1, final T p2) throws ChangeDeniedException;
}
