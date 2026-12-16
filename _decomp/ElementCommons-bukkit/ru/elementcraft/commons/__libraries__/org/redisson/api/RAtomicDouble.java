// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RAtomicDouble extends RExpirable, RAtomicDoubleAsync
{
    double getAndDecrement();
    
    double addAndGet(final double p0);
    
    boolean compareAndSet(final double p0, final double p1);
    
    double decrementAndGet();
    
    double get();
    
    double getAndDelete();
    
    double getAndAdd(final double p0);
    
    double getAndSet(final double p0);
    
    double incrementAndGet();
    
    double getAndIncrement();
    
    void set(final double p0);
    
    boolean setIfLess(final double p0, final double p1);
    
    boolean setIfGreater(final double p0, final double p1);
    
    int addListener(final ObjectListener p0);
}
