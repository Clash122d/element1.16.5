// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jndi.spi;

import javax.naming.event.NamespaceChangeListener;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface JndiService extends Service
{
    Object locate(final String p0);
    
    void bind(final String p0, final Object p1);
    
    void unbind(final String p0);
    
    void addListener(final String p0, final NamespaceChangeListener p1);
}
