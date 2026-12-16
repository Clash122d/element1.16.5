// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.action.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public final class OrphanRemovalAction extends EntityDeleteAction
{
    public OrphanRemovalAction(final Object id, final Object[] state, final Object version, final Object instance, final EntityPersister persister, final boolean isCascadeDeleteEnabled, final EventSource session) {
        super(id, state, version, instance, persister, isCascadeDeleteEnabled, session);
    }
}
