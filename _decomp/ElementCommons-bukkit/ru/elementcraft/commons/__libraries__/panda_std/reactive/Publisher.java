// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std.reactive;

@FunctionalInterface
public interface Publisher<TYPE, VALUE>
{
    TYPE subscribe(final Subscriber<? super VALUE> p0);
}
