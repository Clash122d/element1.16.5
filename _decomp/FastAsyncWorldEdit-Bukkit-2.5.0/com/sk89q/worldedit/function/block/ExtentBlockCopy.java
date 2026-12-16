// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.block;

import com.sk89q.worldedit.util.nbt.BinaryTag;
import com.sk89q.worldedit.util.nbt.CompoundBinaryTag;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.internal.helper.MCDirections;
import com.sk89q.worldedit.util.nbt.NumberBinaryTag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.RegionFunction;

public class ExtentBlockCopy implements RegionFunction
{
    private final Extent source;
    private final Extent destination;
    private final BlockVector3 from;
    private final BlockVector3 to;
    private final Transform transform;
    
    public ExtentBlockCopy(final Extent source, final BlockVector3 from, final Extent destination, final BlockVector3 to, final Transform transform) {
        Preconditions.checkNotNull((Object)source);
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        Preconditions.checkNotNull((Object)transform);
        this.source = source;
        this.from = from;
        this.destination = destination;
        this.to = to;
        this.transform = transform;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        BaseBlock block = this.source.getFullBlock(position);
        final BlockVector3 orig = position.subtract(this.from);
        final BlockVector3 transformed = this.transform.apply(orig.toVector3()).toBlockPoint();
        block = this.transformNbtData(block);
        return this.destination.setBlock(transformed.add(this.to), block);
    }
    
    private BaseBlock transformNbtData(final BaseBlock state) {
        final CompoundBinaryTag tag = state.getNbt();
        if (tag != null) {
            final BinaryTag rotTag = tag.get("Rot");
            if (rotTag instanceof final NumberBinaryTag numberBinaryTag) {
                final int rot = numberBinaryTag.intValue();
                final Direction direction = MCDirections.fromRotation(rot);
                if (direction != null) {
                    final Vector3 vector = this.transform.apply(direction.toVector()).subtract(this.transform.apply(Vector3.ZERO)).normalize();
                    final Direction newDirection = Direction.findClosest(vector, Direction.Flag.CARDINAL | Direction.Flag.ORDINAL | Direction.Flag.SECONDARY_ORDINAL);
                    if (newDirection != null) {
                        return state.toBaseBlock(tag.putByte("Rot", (byte)MCDirections.toRotation(newDirection)));
                    }
                }
            }
        }
        return state;
    }
}
