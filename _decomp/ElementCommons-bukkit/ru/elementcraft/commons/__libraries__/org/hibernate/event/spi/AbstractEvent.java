// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import java.io.Serializable;

public abstract class AbstractEvent implements Serializable
{
    private final EventSource session;
    
    public AbstractEvent(final EventSource source) {
        this.session = source;
    }
    
    public final EventSource getSession() {
        return this.session;
    }
    
    public SessionFactoryImplementor getFactory() {
        return this.session.getFactory();
    }
}
