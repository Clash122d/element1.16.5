// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.math.heightmap.HeightMap;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import java.util.Collection;
import java.util.Arrays;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.function.mask.StencilBrushMask;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.mask.SolidBlockMask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import java.io.InputStream;

public class StencilBrush extends HeightBrush
{
    private final boolean onlyWhite;
    
    public StencilBrush(final InputStream stream, final int rotation, final double yscale, final boolean onlyWhite, final Clipboard clipboard, final int minY, final int maxY) {
        super(stream, rotation, yscale, false, true, clipboard, minY, maxY);
        this.onlyWhite = onlyWhite;
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 center, final Pattern pattern, final double sizeDouble) throws MaxChangedBlocksException {
        final int size = (int)sizeDouble;
        final int size2 = (int)(sizeDouble * sizeDouble);
        final int maxY = editSession.getMaxY();
        final int minY = editSession.getMinY();
        int add;
        if (this.yscale < 0.0) {
            add = maxY - minY;
        }
        else {
            add = 0;
        }
        final HeightMap map = this.getHeightMap();
        map.setSize(size);
        final int cutoff = this.onlyWhite ? (maxY - minY) : 0;
        final SolidBlockMask solid = new SolidBlockMask(editSession);
        final Actor actor = editSession.getActor();
        if (actor instanceof final Player player) {
            final Location loc = player.getLocation();
            final float yaw = loc.getYaw();
            final float pitch = loc.getPitch();
            final AffineTransform transform = new AffineTransform().rotateY(-yaw % 360.0f).rotateX(pitch - 90.0f).inverse();
            final double scale = this.yscale / sizeDouble * (maxY - minY + 1);
            final RecursiveVisitor visitor = new RecursiveVisitor(new StencilBrushMask(editSession, solid, center, transform, size2, map, scale, add, cutoff, maxY, pattern), vector -> true, Integer.MAX_VALUE, editSession.getMinY(), editSession.getMaxY());
            visitor.setDirections(Arrays.asList(BreadthFirstSearch.DIAGONAL_DIRECTIONS));
            visitor.visit(center);
            Operations.completeBlindly(visitor);
            return;
        }
        throw FaweCache.PLAYER_ONLY;
    }
}
