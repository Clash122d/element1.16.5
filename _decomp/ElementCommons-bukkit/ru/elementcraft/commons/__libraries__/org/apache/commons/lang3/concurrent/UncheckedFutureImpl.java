// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutionException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.exception.UncheckedInterruptedException;
import java.util.concurrent.Future;

final class UncheckedFutureImpl<V> extends AbstractFutureProxy<V> implements UncheckedFuture<V>
{
    UncheckedFutureImpl(final Future<V> future) {
        super(future);
    }
    
    @Override
    public V get() {
        try {
            return super.get();
        }
        catch (final InterruptedException e) {
            throw new UncheckedInterruptedException(e);
        }
        catch (final ExecutionException e2) {
            throw new UncheckedExecutionException(e2);
        }
    }
    
    @Override
    public V get(final long timeout, final TimeUnit unit) {
        try {
            return super.get(timeout, unit);
        }
        catch (final InterruptedException e) {
            throw new UncheckedInterruptedException(e);
        }
        catch (final ExecutionException e2) {
            throw new UncheckedExecutionException(e2);
        }
        catch (final TimeoutException e3) {
            throw new UncheckedTimeoutException(e3);
        }
    }
}
