// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingActions;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.PersistContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.CascadingAction;

public class DefaultPersistOnFlushEventListener extends DefaultPersistEventListener
{
    @Override
    protected CascadingAction<PersistContext> getCascadeAction() {
        return CascadingActions.PERSIST_ON_FLUSH;
    }
}
