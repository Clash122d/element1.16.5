// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction.spi;

public interface TransactionObserver
{
    void afterBegin();
    
    void beforeCompletion();
    
    void afterCompletion(final boolean p0, final boolean p1);
}
