// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.transaction;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class NullSynchronizationException extends HibernateException
{
    public NullSynchronizationException() {
        this("Synchronization to register cannot be null");
    }
    
    public NullSynchronizationException(final String s) {
        super(s);
    }
}
