// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.ObjectNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.EntityNotFoundDelegate;

public class StandardEntityNotFoundDelegate implements EntityNotFoundDelegate
{
    public static final StandardEntityNotFoundDelegate INSTANCE;
    
    @Override
    public void handleEntityNotFound(final String entityName, final Object id) {
        throw new ObjectNotFoundException(entityName, id);
    }
    
    static {
        INSTANCE = new StandardEntityNotFoundDelegate();
    }
}
