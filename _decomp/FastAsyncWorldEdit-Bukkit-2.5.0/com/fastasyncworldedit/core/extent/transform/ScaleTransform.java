// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import java.util.UUID;
import javax.annotation.Nullable;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableVector3;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class ScaleTransform extends ResettableExtent
{
    private final double dx;
    private final double dy;
    private final double dz;
    private transient MutableVector3 mutable;
    private transient int minY;
    private transient int maxy;
    private transient BlockVector3 min;
    
    public ScaleTransform(final Extent parent, final double dx, final double dy, final double dz) {
        super(parent);
        this.mutable = new MutableVector3();
        this.dx = dx;
        this.dy = dy;
        this.dz = dz;
        this.minY = parent.getMinY();
        this.maxy = parent.getMaxY();
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        this.min = null;
        this.mutable = new MutableVector3();
        this.minY = extent.getMinY();
        this.maxy = extent.getMaxY();
        return super.setExtent(extent);
    }
    
    private MutableVector3 getPos(final BlockVector3 pos) {
        if (this.min == null) {
            this.min = pos;
        }
        this.mutable.mutX(this.min.getX() + (pos.getX() - this.min.getX()) * this.dx);
        this.mutable.mutY(this.min.getY() + (pos.getY() - this.min.getY()) * this.dy);
        this.mutable.mutZ(this.min.getZ() + (pos.getZ() - this.min.getZ()) * this.dz);
        return new MutableVector3(this.mutable);
    }
    
    private MutableVector3 getPos(final int x, final int y, final int z) {
        if (this.min == null) {
            this.min = BlockVector3.at(x, y, z);
        }
        this.mutable.mutX(this.min.getX() + (x - this.min.getX()) * this.dx);
        this.mutable.mutY(this.min.getY() + (y - this.min.getY()) * this.dy);
        this.mutable.mutZ(this.min.getZ() + (z - this.min.getZ()) * this.dz);
        return new MutableVector3(this.mutable);
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        boolean result = false;
        final MutableVector3 vector3 = this.getPos(location);
        final MutableBlockVector3 pos = new MutableBlockVector3();
        final double sx = vector3.getX();
        final double sy = vector3.getY();
        final double sz = vector3.getZ();
        final double ex = sx + this.dx;
        final double ey = Math.max(this.minY, Math.min(this.maxy, sy + this.dy));
        final double ez = sz + this.dz;
        pos.mutY(sy);
        while (pos.getY() < ey) {
            pos.mutZ(sz);
            while (pos.getZ() < ez) {
                pos.mutX(sx);
                while (pos.getX() < ex) {
                    if (this.getExtent().contains(pos)) {
                        result |= super.setBlock(pos, block);
                    }
                    pos.mutX(pos.getX() + 1);
                }
                pos.mutZ(pos.getZ() + 1);
            }
            pos.mutY(pos.getY() + 1);
        }
        return result;
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        boolean result = false;
        final MutableVector3 vector3 = this.getPos(position);
        final MutableBlockVector3 pos = new MutableBlockVector3();
        final double sx = vector3.getX();
        final double sy = vector3.getY();
        final double sz = vector3.getZ();
        final double ex = sx + this.dx;
        final double ey = Math.max(this.minY, Math.min(this.maxy, sy + this.dy));
        final double ez = sz + this.dz;
        pos.mutY(sy);
        while (pos.getY() < ey) {
            pos.mutZ(sz);
            while (pos.getZ() < ez) {
                pos.mutX(sx);
                while (pos.getX() < ex) {
                    if (this.getExtent().contains(pos)) {
                        result |= super.setBiome(pos, biome);
                    }
                    pos.mutX(pos.getX() + 1);
                }
                pos.mutZ(pos.getZ() + 1);
            }
            pos.mutY(pos.getY() + 1);
        }
        return result;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x1, final int y1, final int z1, final B block) throws WorldEditException {
        boolean result = false;
        final MutableVector3 vector3 = this.getPos(x1, y1, z1);
        final MutableBlockVector3 pos = new MutableBlockVector3();
        final double sx = vector3.getX();
        final double sy = vector3.getY();
        final double sz = vector3.getZ();
        final double ex = vector3.getX() + this.dx;
        final double ey = Math.min(this.maxy, sy + this.dy);
        final double ez = vector3.getZ() + this.dz;
        pos.mutY(sy);
        while (pos.getY() < ey) {
            pos.mutZ(sz);
            while (pos.getZ() < ez) {
                pos.mutX(sx);
                while (pos.getX() < ex) {
                    if (this.getExtent().contains(pos)) {
                        result |= super.setBlock(pos, block);
                    }
                    pos.mutX(pos.getX() + 1);
                }
                pos.mutZ(pos.getZ() + 1);
            }
            pos.mutY(pos.getY() + 1);
        }
        return result;
    }
    
    @Override
    public boolean setBiome(final int x1, final int y1, final int z1, final BiomeType biome) {
        boolean result = false;
        final MutableVector3 vector3 = this.getPos(x1, y1, z1);
        final MutableBlockVector3 pos = new MutableBlockVector3();
        final double sx = vector3.getX();
        final double sy = vector3.getY();
        final double sz = vector3.getZ();
        final double ex = sx + this.dx;
        final double ey = Math.max(this.minY, Math.min(this.maxy, sy + this.dy));
        final double ez = sz + this.dz;
        pos.mutY(sy);
        while (pos.getY() < ey) {
            pos.mutZ(sz);
            while (pos.getZ() < ez) {
                pos.mutX(sx);
                while (pos.getX() < ex) {
                    if (this.getExtent().contains(pos)) {
                        result |= super.setBiome(pos, biome);
                    }
                    pos.mutX(pos.getX() + 1);
                }
                pos.mutZ(pos.getZ() + 1);
            }
            pos.mutY(pos.getY() + 1);
        }
        return result;
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        final Location newLoc = new Location(location.getExtent(), this.getPos(location.getBlockX(), location.getBlockY(), location.getBlockZ()), location.getYaw(), location.getPitch());
        if (!this.getExtent().contains(newLoc.toBlockPoint())) {
            return null;
        }
        return super.createEntity(newLoc, entity);
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        final Location newLoc = new Location(location.getExtent(), this.getPos(location.getBlockX(), location.getBlockY(), location.getBlockZ()), location.getYaw(), location.getPitch());
        if (!this.getExtent().contains(newLoc.toBlockPoint())) {
            return null;
        }
        return super.createEntity(newLoc, entity, uuid);
    }
}
