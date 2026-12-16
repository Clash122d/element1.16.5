// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.placeholders;

public interface PlaceholderType<T>
{
    boolean isSupports(final Object p0);
    
    T convert(final String p0, final Object p1);
}
