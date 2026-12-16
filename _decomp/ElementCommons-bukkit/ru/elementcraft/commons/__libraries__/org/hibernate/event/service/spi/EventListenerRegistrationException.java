// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class EventListenerRegistrationException extends HibernateException
{
    public EventListenerRegistrationException(final String s) {
        super(s);
    }
    
    public EventListenerRegistrationException(final String string, final Throwable root) {
        super(string, root);
    }
}
