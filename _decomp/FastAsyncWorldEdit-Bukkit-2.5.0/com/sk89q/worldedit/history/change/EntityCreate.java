// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.change;

import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;

public class EntityCreate implements Change
{
    private final Location location;
    public final BaseEntity state;
    private Entity entity;
    
    public EntityCreate(final Location location, final BaseEntity state, final Entity entity) {
        Preconditions.checkNotNull((Object)location);
        Preconditions.checkNotNull((Object)state);
        Preconditions.checkNotNull((Object)entity);
        this.location = location;
        this.state = state;
        this.entity = entity;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        if (this.entity != null) {
            this.entity.remove();
            this.entity = null;
        }
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        this.entity = ((Extent)Preconditions.checkNotNull((Object)context.getExtent())).createEntity(this.location, this.state);
    }
}
