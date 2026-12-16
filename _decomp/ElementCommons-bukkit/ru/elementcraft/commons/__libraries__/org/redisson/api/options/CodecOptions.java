// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

public interface CodecOptions<T extends InvocationOptions<T>, C> extends InvocationOptions<T>
{
    T codec(final C p0);
}
