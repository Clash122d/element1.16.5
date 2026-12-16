// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.fastasyncworldedit.core.util.TextureUtil;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.command.tool.brush.ImageBrush;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class ImageBrushMask extends AbstractExtentMask
{
    private final MutableVector3 mutable;
    private final Mask solid;
    private final BlockVector3 center;
    private final Transform transform;
    private final double scale;
    private final double centerImageX;
    private final double centerImageZ;
    private final int width;
    private final int height;
    private final ImageBrush.ColorFunction colorFunction;
    private final EditSession session;
    private final TextureUtil texture;
    
    public ImageBrushMask(final Mask solid, final BlockVector3 center, final Transform transform, final double scale, final double centerImageX, final double centerImageZ, final int width, final int height, final ImageBrush.ColorFunction colorFunction, final EditSession session, final TextureUtil texture) {
        super(session);
        this.mutable = new MutableVector3();
        this.solid = solid;
        this.center = center;
        this.transform = transform;
        this.scale = scale;
        this.centerImageX = centerImageX;
        this.centerImageZ = centerImageZ;
        this.width = width;
        this.height = height;
        this.colorFunction = colorFunction;
        this.session = session;
        this.texture = texture;
    }
    
    @Override
    public boolean test(final Extent extent, final BlockVector3 vector) {
        return this.test(vector);
    }
    
    @Override
    public boolean test(final BlockVector3 vector) {
        if (!this.solid.test(vector)) {
            return false;
        }
        final int dx = vector.getBlockX() - this.center.getBlockX();
        final int dy = vector.getBlockY() - this.center.getBlockY();
        final int dz = vector.getBlockZ() - this.center.getBlockZ();
        final Vector3 pos1 = this.transform.apply(this.mutable.setComponents(dx - 0.5, dy - 0.5, dz - 0.5));
        int x1 = (int)(pos1.getX() * this.scale + this.centerImageX);
        int z1 = (int)(pos1.getZ() * this.scale + this.centerImageZ);
        final Vector3 pos2 = this.transform.apply(this.mutable.setComponents(dx + 0.5, dy + 0.5, dz + 0.5));
        int x2 = (int)(pos2.getX() * this.scale + this.centerImageX);
        int z2 = (int)(pos2.getZ() * this.scale + this.centerImageZ);
        if (x2 < x1) {
            final int tmp = x1;
            x1 = x2;
            x2 = tmp;
        }
        if (z2 < z1) {
            final int tmp = z1;
            z1 = z2;
            z2 = tmp;
        }
        if (x1 >= this.width || x2 < 0 || z1 >= this.height || z2 < 0) {
            return false;
        }
        final int color = this.colorFunction.call(x1, z1, x2, z2, this.session, vector);
        if (color != 0) {
            final BlockType block = this.texture.getNearestBlock(color);
            if (block != null) {
                this.session.setBlock(vector, block.getDefaultState());
            }
        }
        return true;
    }
    
    @Override
    public Mask copy() {
        return new ImageBrushMask(this.solid.copy(), this.center.toImmutable(), this.transform, this.scale, this.centerImageX, this.centerImageZ, this.width, this.height, this.colorFunction, this.session, this.texture);
    }
}
