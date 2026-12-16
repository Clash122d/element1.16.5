// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import java.util.concurrent.Executor;
import com.sekwah.advancedportals.shadowed.errorprone.annotations.DoNotMock;
import java.util.concurrent.Future;

@DoNotMock("Use the methods in Futures (like immediateFuture) or SettableFuture")
@ElementTypesAreNonnullByDefault
public interface ListenableFuture<V> extends Future<V>
{
    void addListener(final Runnable listener, final Executor executor);
}
