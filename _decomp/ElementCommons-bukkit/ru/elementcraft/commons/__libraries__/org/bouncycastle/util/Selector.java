// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.util;

public interface Selector<T> extends Cloneable
{
    boolean match(final T p0);
    
    Object clone();
}
