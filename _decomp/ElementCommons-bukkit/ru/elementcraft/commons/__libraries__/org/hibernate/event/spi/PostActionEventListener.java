// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

interface PostActionEventListener
{
    boolean requiresPostCommitHandling(final EntityPersister p0);
}
