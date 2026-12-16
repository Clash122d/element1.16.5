// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.mask;

import java.util.concurrent.ThreadLocalRandom;
import com.fastasyncworldedit.core.util.MathMan;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.fastasyncworldedit.core.math.heightmap.HeightMap;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.sk89q.worldedit.function.mask.AbstractExtentMask;

public class StencilBrushMask extends AbstractExtentMask
{
    private final MutableVector3 mutable;
    private final EditSession editSession;
    private final Mask solid;
    private final BlockVector3 center;
    private final Transform transform;
    private final int size2;
    private final HeightMap map;
    private final double scale;
    private final int add;
    private final int cutoff;
    private final int maxY;
    private final Pattern pattern;
    
    public StencilBrushMask(final EditSession editSession, final Mask solid, final BlockVector3 center, final Transform transform, final int size2, final HeightMap map, final double scale, final int add, final int cutoff, final int maxY, final Pattern pattern) {
        super(editSession);
        this.mutable = new MutableVector3();
        this.editSession = editSession;
        this.solid = solid;
        this.center = center;
        this.transform = transform;
        this.size2 = size2;
        this.map = map;
        this.scale = scale;
        this.add = add;
        this.cutoff = cutoff;
        this.maxY = maxY;
        this.pattern = pattern;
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
        int dx = vector.getBlockX() - this.center.getBlockX();
        final int dy = vector.getBlockY() - this.center.getBlockY();
        int dz = vector.getBlockZ() - this.center.getBlockZ();
        final Vector3 srcPos = this.transform.apply(this.mutable.setComponents(dx, dy, dz));
        dx = MathMan.roundInt(srcPos.getX());
        dz = MathMan.roundInt(srcPos.getZ());
        final int distance = dx * dx + dz * dz;
        if (distance > this.size2 || Math.abs(dx) > 256 || Math.abs(dz) > 256) {
            return false;
        }
        final double raise = this.map.getHeight(dx, dz);
        final int val = (int)Math.ceil(raise * this.scale) + this.add;
        if (val < this.cutoff) {
            return true;
        }
        if (val >= 255 || ThreadLocalRandom.current().nextInt(this.maxY) < val) {
            this.editSession.setBlock(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ(), this.pattern);
        }
        return true;
    }
    
    @Override
    public Mask copy() {
        return new StencilBrushMask(this.editSession, this.solid.copy(), this.center.toImmutable(), this.transform, this.size2, this.map, this.scale, this.add, this.cutoff, this.maxY, this.pattern);
    }
}
