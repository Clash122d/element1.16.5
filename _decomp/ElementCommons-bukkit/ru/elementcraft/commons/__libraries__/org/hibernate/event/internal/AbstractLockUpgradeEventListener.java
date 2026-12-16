// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal.LoaderHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;

public abstract class AbstractLockUpgradeEventListener extends AbstractReassociateEventListener
{
    protected void upgradeLock(final Object object, final EntityEntry entry, final LockOptions lockOptions, final EventSource source) {
        LoaderHelper.upgradeLock(object, entry, lockOptions, source);
    }
}
