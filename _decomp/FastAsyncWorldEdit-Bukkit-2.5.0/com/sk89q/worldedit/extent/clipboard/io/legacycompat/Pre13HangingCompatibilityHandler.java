// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.clipboard.io.legacycompat;

import com.sk89q.jnbt.CompoundTagBuilder;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.internal.helper.MCDirections;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.entity.EntityType;

public class Pre13HangingCompatibilityHandler implements EntityNBTCompatibilityHandler
{
    @Override
    public boolean isAffectedEntity(final EntityType type, final CompoundTag tag) {
        if (!type.getId().startsWith("minecraft:")) {
            return false;
        }
        final boolean hasLegacyDirection = tag.containsKey("Dir") || tag.containsKey("Direction");
        final boolean hasFacing = tag.containsKey("Facing");
        return hasLegacyDirection || hasFacing;
    }
    
    @Override
    public CompoundTag updateNBT(final EntityType type, final CompoundTag tag) {
        final boolean hasLegacyDir = tag.containsKey("Dir");
        final boolean hasLegacyDirection = tag.containsKey("Direction");
        final boolean hasPre113Facing = tag.containsKey("Facing");
        Direction newDirection;
        if (hasLegacyDir) {
            newDirection = MCDirections.fromPre13Hanging(MCDirections.fromLegacyHanging((byte)tag.asInt("Dir")));
        }
        else if (hasLegacyDirection) {
            newDirection = MCDirections.fromPre13Hanging(tag.asInt("Direction"));
        }
        else {
            if (!hasPre113Facing) {
                return tag;
            }
            newDirection = MCDirections.fromPre13Hanging(tag.asInt("Facing"));
        }
        final byte hangingByte = (byte)MCDirections.toHanging(newDirection);
        final CompoundTagBuilder builder = tag.createBuilder();
        builder.putByte("Facing", hangingByte);
        return builder.build();
    }
}
