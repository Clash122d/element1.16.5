// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.tool.brush;

import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.function.visitor.EntityVisitor;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.command.util.CreatureButcher;

public class ButcherBrush implements Brush
{
    private final CreatureButcher flags;
    
    public ButcherBrush(final CreatureButcher flags) {
        this.flags = flags;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 position, final Pattern pattern, final double size) throws MaxChangedBlocksException {
        final CylinderRegion region = CylinderRegion.createRadius(editSession, position, size);
        final List<? extends Entity> entities = editSession.getEntities(region);
        Operations.completeLegacy(new EntityVisitor(entities.iterator(), this.flags.createFunction()));
    }
}
