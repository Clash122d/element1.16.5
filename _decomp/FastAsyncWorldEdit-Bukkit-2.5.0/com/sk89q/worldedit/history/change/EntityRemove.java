// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.change;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.history.UndoContext;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;

public class EntityRemove implements Change
{
    private final Location location;
    public final BaseEntity state;
    private Entity entity;
    
    public EntityRemove(final Location location, final BaseEntity state) {
        Preconditions.checkNotNull((Object)location);
        Preconditions.checkNotNull((Object)state);
        this.location = location;
        this.state = state;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        this.entity = ((Extent)Preconditions.checkNotNull((Object)context.getExtent())).createEntity(this.location, this.state);
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        if (this.entity != null) {
            this.entity.remove();
            this.entity = null;
        }
    }
}
