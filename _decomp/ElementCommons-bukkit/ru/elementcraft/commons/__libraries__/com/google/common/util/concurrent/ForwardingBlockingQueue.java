// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import java.util.Queue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtIncompatible;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.J2ktIncompatible;
import java.util.concurrent.BlockingQueue;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ForwardingQueue;

@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
public abstract class ForwardingBlockingQueue<E> extends ForwardingQueue<E> implements BlockingQueue<E>
{
    protected ForwardingBlockingQueue() {
    }
    
    @Override
    protected abstract BlockingQueue<E> delegate();
    
    @CanIgnoreReturnValue
    @Override
    public int drainTo(final Collection<? super E> c, final int maxElements) {
        return this.delegate().drainTo(c, maxElements);
    }
    
    @CanIgnoreReturnValue
    @Override
    public int drainTo(final Collection<? super E> c) {
        return this.delegate().drainTo(c);
    }
    
    @CanIgnoreReturnValue
    @Override
    public boolean offer(final E e, final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate().offer(e, timeout, unit);
    }
    
    @CheckForNull
    @CanIgnoreReturnValue
    @Override
    public E poll(final long timeout, final TimeUnit unit) throws InterruptedException {
        return this.delegate().poll(timeout, unit);
    }
    
    @Override
    public void put(final E e) throws InterruptedException {
        this.delegate().put(e);
    }
    
    @Override
    public int remainingCapacity() {
        return this.delegate().remainingCapacity();
    }
    
    @CanIgnoreReturnValue
    @Override
    public E take() throws InterruptedException {
        return this.delegate().take();
    }
}
