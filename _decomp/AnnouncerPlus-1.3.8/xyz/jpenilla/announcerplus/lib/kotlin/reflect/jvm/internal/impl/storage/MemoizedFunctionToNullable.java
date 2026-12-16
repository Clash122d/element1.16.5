// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

public interface MemoizedFunctionToNullable<P, R> extends Function1<P, R>
{
    boolean isComputed(final P p0);
}
