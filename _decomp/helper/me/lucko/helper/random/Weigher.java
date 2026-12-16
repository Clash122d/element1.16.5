// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.random;

import javax.annotation.Nonnegative;

public interface Weigher<E>
{
    @Nonnegative
    double weigh(final E p0);
}
