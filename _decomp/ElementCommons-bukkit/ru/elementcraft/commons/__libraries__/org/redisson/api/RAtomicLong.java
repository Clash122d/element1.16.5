// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RAtomicLong extends RExpirable, RAtomicLongAsync
{
    long getAndDecrement();
    
    long addAndGet(final long p0);
    
    boolean compareAndSet(final long p0, final long p1);
    
    long decrementAndGet();
    
    long get();
    
    long getAndDelete();
    
    long getAndAdd(final long p0);
    
    long getAndSet(final long p0);
    
    long incrementAndGet();
    
    long getAndIncrement();
    
    void set(final long p0);
    
    boolean setIfLess(final long p0, final long p1);
    
    boolean setIfGreater(final long p0, final long p1);
    
    int addListener(final ObjectListener p0);
}
