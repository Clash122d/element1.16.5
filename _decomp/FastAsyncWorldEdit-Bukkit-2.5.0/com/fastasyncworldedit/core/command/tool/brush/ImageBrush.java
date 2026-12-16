// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.command.tool.brush;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.extension.platform.Actor;
import com.fastasyncworldedit.core.FaweCache;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.function.operation.Operations;
import java.util.Collection;
import java.util.Arrays;
import com.sk89q.worldedit.function.visitor.BreadthFirstSearch;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.function.visitor.RecursiveVisitor;
import com.sk89q.worldedit.math.transform.Transform;
import com.fastasyncworldedit.core.function.mask.ImageBrushMask;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.function.mask.SurfaceMask;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.world.block.BlockTypes;
import java.awt.image.BufferedImage;
import com.fastasyncworldedit.core.util.collection.SummedColorTable;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.command.tool.brush.Brush;

public class ImageBrush implements Brush
{
    private final LocalSession session;
    private final SummedColorTable table;
    private final int width;
    private final int height;
    private final double centerImageX;
    private final double centerImageZ;
    private final ColorFunction colorFunction;
    
    public ImageBrush(final BufferedImage image, final LocalSession session, final boolean alpha) {
        this.session = session;
        this.table = new SummedColorTable(image, alpha);
        this.width = image.getWidth();
        this.height = image.getHeight();
        this.centerImageX = this.width / 2.0;
        this.centerImageZ = this.height / 2.0;
        if (alpha) {
            this.colorFunction = ((x1, z1, x2, z2, extent, pos) -> {
                final int color = this.table.averageRGBA(x1, z1, x2, z2);
                final int alpha2 = color >> 24 & 0xFF;
                switch (alpha2) {
                    case 0: {
                        return 0;
                    }
                    case 255: {
                        return color;
                    }
                    default: {
                        final BlockState block = extent.getBlock(pos);
                        final TextureUtil tu = session.getTextureUtil();
                        final BlockType type = block.getBlockType();
                        int existingColor;
                        if (type == BlockTypes.GRASS_BLOCK) {
                            existingColor = tu.getColor(extent.getBiome(pos));
                        }
                        else {
                            existingColor = tu.getColor(type);
                        }
                        return TextureUtil.combineTransparency(color, existingColor);
                    }
                }
            });
        }
        else {
            this.colorFunction = ((x1, z1, x2, z2, extent, pos) -> this.table.averageRGB(x1, z1, x2, z2));
        }
    }
    
    @Override
    public void build(final EditSession editSession, final BlockVector3 center, final Pattern pattern, final double sizeDouble) throws MaxChangedBlocksException {
        final Mask solid = new SurfaceMask(editSession);
        final double scale = Math.max(this.width, this.height) / sizeDouble;
        final Actor actor = editSession.getActor();
        if (actor instanceof final Player player) {
            final Location loc = player.getLocation();
            final float yaw = loc.getYaw();
            final float pitch = loc.getPitch();
            final AffineTransform transform = new AffineTransform().rotateY(-yaw % 360.0f).rotateX((pitch - 90.0f) % 360.0f).inverse();
            final RecursiveVisitor visitor = new RecursiveVisitor(new ImageBrushMask(solid, center, transform, scale, this.centerImageX, this.centerImageZ, this.width, this.height, this.colorFunction, editSession, this.session.getTextureUtil()), vector -> true, Integer.MAX_VALUE, editSession.getMinY(), editSession.getMaxY());
            visitor.setDirections(Arrays.asList(BreadthFirstSearch.DIAGONAL_DIRECTIONS));
            visitor.visit(center);
            Operations.completeBlindly(visitor);
            return;
        }
        throw FaweCache.PLAYER_ONLY;
    }
    
    public interface ColorFunction
    {
        int call(final int x1, final int z1, final int x2, final int z2, final Extent extent, final BlockVector3 pos);
    }
}
