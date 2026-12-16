// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.StaleObjectStateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;

public interface LockingStrategy
{
    void lock(final Object p0, final Object p1, final Object p2, final int p3, final EventSource p4) throws StaleObjectStateException, LockingStrategyException;
}
