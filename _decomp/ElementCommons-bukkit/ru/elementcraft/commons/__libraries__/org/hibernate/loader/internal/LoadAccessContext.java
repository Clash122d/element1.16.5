// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEventListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.LoadEvent;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@Internal
public interface LoadAccessContext
{
    SessionImplementor getSession();
    
    void checkOpenOrWaitingForAutoClose();
    
    void pulseTransactionCoordinator();
    
    void delayedAfterCompletion();
    
    void afterOperation(final boolean p0);
    
    void fireLoad(final LoadEvent p0, final LoadEventListener.LoadType p1);
}
