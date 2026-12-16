// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text;

import java.util.function.Supplier;

@Deprecated
public interface Builder<T> extends Supplier<T>
{
    T build();
}
