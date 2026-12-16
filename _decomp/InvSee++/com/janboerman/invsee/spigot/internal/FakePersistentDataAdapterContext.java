// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal;

import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataAdapterContext;

public class FakePersistentDataAdapterContext implements PersistentDataAdapterContext
{
    public PersistentDataContainer newPersistentDataContainer() {
        return (PersistentDataContainer)new FakePersistentDataContainer((PersistentDataAdapterContext)this);
    }
}
