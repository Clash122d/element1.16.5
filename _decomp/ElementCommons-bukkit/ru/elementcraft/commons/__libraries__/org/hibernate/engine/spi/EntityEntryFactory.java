// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.io.Serializable;

public interface EntityEntryFactory extends Serializable
{
    EntityEntry createEntityEntry(final Status p0, final Object[] p1, final Object p2, final Object p3, final Object p4, final LockMode p5, final boolean p6, final EntityPersister p7, final boolean p8, final PersistenceContext p9);
}
