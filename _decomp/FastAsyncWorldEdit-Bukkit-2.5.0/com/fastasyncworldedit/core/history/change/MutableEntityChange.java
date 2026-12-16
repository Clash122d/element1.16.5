// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.change;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.world.entity.EntityType;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.util.Location;
import java.util.UUID;
import java.util.Map;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.jnbt.DoubleTag;
import com.sk89q.jnbt.Tag;
import java.util.List;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.history.UndoContext;
import com.sk89q.jnbt.CompoundTag;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.history.change.Change;

public class MutableEntityChange implements Change
{
    private static final Logger LOGGER;
    public CompoundTag tag;
    public boolean create;
    
    public MutableEntityChange(final CompoundTag tag, final boolean create) {
        this.tag = tag;
        this.create = create;
    }
    
    @Override
    public void undo(final UndoContext context) throws WorldEditException {
        if (!this.create) {
            this.create(context);
        }
        else {
            this.delete(context);
        }
    }
    
    @Override
    public void redo(final UndoContext context) throws WorldEditException {
        if (this.create) {
            this.create(context);
        }
        else {
            this.delete(context);
        }
    }
    
    public void delete(final UndoContext context) {
        final Map<String, Tag> map = this.tag.getValue();
        final UUID uuid = this.tag.getUUID();
        if (uuid == null) {
            MutableEntityChange.LOGGER.info("Skipping entity without uuid.");
            return;
        }
        final List<DoubleTag> pos = (List<DoubleTag>)map.get("Pos").getValue();
        final int x = MathMan.roundInt(pos.get(0).getValue());
        final int y = MathMan.roundInt(pos.get(1).getValue());
        final int z = MathMan.roundInt(pos.get(2).getValue());
        context.getExtent().removeEntity(x, y, z, uuid);
    }
    
    public void create(final UndoContext context) {
        final Map<String, Tag> map = this.tag.getValue();
        final Tag posTag = map.get("Pos");
        if (posTag == null) {
            MutableEntityChange.LOGGER.warn("Missing pos tag: {}", (Object)this.tag);
            return;
        }
        final List<DoubleTag> pos = (List<DoubleTag>)posTag.getValue();
        final double x = pos.get(0).getValue();
        final double y = pos.get(1).getValue();
        final double z = pos.get(2).getValue();
        final Extent extent = context.getExtent();
        final Location location = new Location(extent, x, y, z, 0.0f, 0.0f);
        final String id = this.tag.getString("id");
        final EntityType type = EntityTypes.parse(id);
        final BaseEntity entity = new BaseEntity(type, this.tag);
        extent.createEntity(location, entity, this.tag.getUUID());
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
