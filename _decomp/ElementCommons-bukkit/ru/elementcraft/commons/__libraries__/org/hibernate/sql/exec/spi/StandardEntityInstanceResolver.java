// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;

public class StandardEntityInstanceResolver
{
    private StandardEntityInstanceResolver() {
    }
    
    public static Object resolveEntityInstance(final EntityKey entityKey, final boolean eager, final SharedSessionContractImplementor session) {
        final EntityHolder holder = session.getPersistenceContext().getEntityHolder(entityKey);
        if (holder != null && holder.isEventuallyInitialized()) {
            return holder.getEntity();
        }
        return session.internalLoad(entityKey.getEntityName(), entityKey.getIdentifier(), eager, false);
    }
}
