// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionEventListener;

public interface SessionEventListenerManager extends SessionEventListener
{
    void addListener(final SessionEventListener... p0);
}
