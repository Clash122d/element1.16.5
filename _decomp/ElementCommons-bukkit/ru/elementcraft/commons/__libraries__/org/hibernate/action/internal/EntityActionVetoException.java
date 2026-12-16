// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;

public class EntityActionVetoException extends HibernateException
{
    private final EntityAction entityAction;
    
    public EntityActionVetoException(final String message, final EntityAction entityAction) {
        super(message);
        this.entityAction = entityAction;
    }
    
    public EntityAction getEntityAction() {
        return this.entityAction;
    }
}
