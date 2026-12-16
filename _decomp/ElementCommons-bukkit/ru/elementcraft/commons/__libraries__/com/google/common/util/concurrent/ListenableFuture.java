// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Future;

@DoNotMock("Use the methods in Futures (like immediateFuture) or SettableFuture")
@ElementTypesAreNonnullByDefault
public interface ListenableFuture<V> extends Future<V>
{
    void addListener(final Runnable listener, final Executor executor);
}
