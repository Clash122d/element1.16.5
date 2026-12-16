// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi;

public interface BatchObserver
{
    void batchExplicitlyExecuted();
    
    void batchImplicitlyExecuted();
}
