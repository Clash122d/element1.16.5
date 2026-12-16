// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.task;

import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import java.util.Date;
import java.util.UUID;
import com.google.common.util.concurrent.AbstractFuture;

public abstract class AbstractTask<V> extends AbstractFuture<V> implements Task<V>
{
    private final UUID uniqueId;
    private final String name;
    private final Object owner;
    private final Date creationDate;
    
    protected AbstractTask(final String name, @Nullable final Object owner) {
        this.uniqueId = UUID.randomUUID();
        this.creationDate = new Date();
        Preconditions.checkNotNull((Object)name);
        this.name = name;
        this.owner = owner;
    }
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Nullable
    public Object getOwner() {
        return this.owner;
    }
    
    public Date getCreationDate() {
        return this.creationDate;
    }
}
