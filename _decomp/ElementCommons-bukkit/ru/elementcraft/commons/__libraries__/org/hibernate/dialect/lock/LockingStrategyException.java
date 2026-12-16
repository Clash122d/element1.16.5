// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.lock;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public abstract class LockingStrategyException extends HibernateException
{
    private final Object entity;
    
    public LockingStrategyException(final Object entity, final String message) {
        super(message);
        this.entity = entity;
    }
    
    public LockingStrategyException(final Object entity, final String message, final Throwable cause) {
        super(message, cause);
        this.entity = entity;
    }
    
    public Object getEntity() {
        return this.entity;
    }
}
