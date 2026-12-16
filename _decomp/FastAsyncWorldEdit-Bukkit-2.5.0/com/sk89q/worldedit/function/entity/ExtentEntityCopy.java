// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.entity;

import com.sk89q.jnbt.CompoundTagBuilder;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.List;
import com.sk89q.jnbt.ListTag;
import java.util.Arrays;
import com.sk89q.jnbt.FloatTag;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.internal.helper.MCDirections;
import com.sk89q.jnbt.Tag;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.entity.BaseEntity;
import java.util.Objects;
import com.fastasyncworldedit.core.util.TaskManager;
import java.util.UUID;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.entity.Entity;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.function.EntityFunction;

public class ExtentEntityCopy implements EntityFunction
{
    private final Extent source;
    private final Extent destination;
    private final Vector3 from;
    private final Vector3 to;
    private final Transform transform;
    private boolean removing;
    
    @Deprecated
    public ExtentEntityCopy(final Vector3 from, final Extent destination, final Vector3 to, final Transform transform) {
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        Preconditions.checkNotNull((Object)transform);
        this.source = null;
        this.destination = destination;
        this.from = from;
        this.to = to;
        this.transform = transform;
    }
    
    public ExtentEntityCopy(final Extent source, final Vector3 from, final Extent destination, final Vector3 to, final Transform transform) {
        Preconditions.checkNotNull((Object)source);
        Preconditions.checkNotNull((Object)from);
        Preconditions.checkNotNull((Object)destination);
        Preconditions.checkNotNull((Object)to);
        Preconditions.checkNotNull((Object)transform);
        this.source = source;
        this.destination = destination;
        this.from = from;
        this.to = to;
        this.transform = transform;
    }
    
    public boolean isRemoving() {
        return this.removing;
    }
    
    public void setRemoving(final boolean removing) {
        this.removing = removing;
    }
    
    @Override
    public boolean apply(final Entity entity) throws WorldEditException {
        BaseEntity state = entity.getState();
        if (state != null && state.getType() != EntityTypes.PLAYER) {
            Location location = entity.getLocation();
            final CompoundTag tag = state.getNbtData();
            final boolean hasTilePosition = tag != null && tag.containsKey("TileX") && tag.containsKey("TileY") && tag.containsKey("TileZ");
            if (hasTilePosition) {
                location = location.setPosition(Vector3.at(tag.asInt("TileX"), tag.asInt("TileY"), tag.asInt("TileZ")).add(0.5, 0.5, 0.5));
            }
            final Vector3 pivot = this.from.round().add(0.5, 0.5, 0.5);
            Vector3 newPosition = this.transform.apply(location.toVector().subtract(pivot));
            if (hasTilePosition) {
                newPosition = newPosition.subtract(0.5, 0.5, 0.5);
            }
            final Vector3 newDirection = this.transform.isIdentity() ? entity.getLocation().getDirection() : this.transform.apply(location.getDirection()).subtract(this.transform.apply(Vector3.ZERO)).normalize();
            final Location newLocation = new Location(this.destination, newPosition.add(this.to.round().add(0.5, 0.5, 0.5)), newDirection);
            state = this.transformNbtData(state);
            final boolean success = this.destination.createEntity(newLocation, state) != null;
            if (this.isRemoving() && success) {
                UUID uuid = null;
                if (tag.containsKey("UUID")) {
                    final int[] arr = tag.getIntArray("UUID");
                    uuid = new UUID((long)arr[0] << 32 | ((long)arr[1] & 0xFFFFFFFFL), (long)arr[2] << 32 | ((long)arr[3] & 0xFFFFFFFFL));
                }
                else if (tag.containsKey("UUIDMost")) {
                    uuid = new UUID(tag.getLong("UUIDMost"), tag.getLong("UUIDLeast"));
                }
                else if (tag.containsKey("WorldUUIDMost")) {
                    uuid = new UUID(tag.getLong("WorldUUIDMost"), tag.getLong("WorldUUIDLeast"));
                }
                else if (tag.containsKey("PersistentIDMSB")) {
                    uuid = new UUID(tag.getLong("PersistentIDMSB"), tag.getLong("PersistentIDLSB"));
                }
                if (uuid != null) {
                    if (this.source != null) {
                        this.source.removeEntity(entity.getLocation().getBlockX(), entity.getLocation().getBlockY(), entity.getLocation().getBlockZ(), uuid);
                    }
                    else {
                        final TaskManager taskManager = TaskManager.taskManager();
                        Objects.requireNonNull(entity);
                        taskManager.sync(entity::remove);
                    }
                }
            }
            return success;
        }
        return false;
    }
    
    private BaseEntity transformNbtData(final BaseEntity state) {
        final CompoundTag tag = state.getNbtData();
        if (tag != null) {
            final Tag leashTag = tag.getValue().get("Leash");
            if (leashTag instanceof final CompoundTag leashCompound) {
                if (leashCompound.containsKey("X")) {
                    final Vector3 tilePosition = Vector3.at(leashCompound.asInt("X"), leashCompound.asInt("Y"), leashCompound.asInt("Z"));
                    final BlockVector3 newLeash = this.transform.apply(tilePosition.subtract(this.from)).add(this.to).toBlockPoint();
                    return new BaseEntity(state.getType(), tag.createBuilder().put("Leash", leashCompound.createBuilder().putInt("X", newLeash.getBlockX()).putInt("Y", newLeash.getBlockY()).putInt("Z", newLeash.getBlockZ()).build()).build());
                }
            }
            final boolean hasTilePosition = tag.containsKey("TileX") && tag.containsKey("TileY") && tag.containsKey("TileZ");
            final boolean hasFacing = tag.containsKey("Facing");
            final boolean hasRotation = tag.containsKey("Rotation");
            if (hasTilePosition) {
                final Vector3 tilePosition2 = Vector3.at(tag.asInt("TileX"), tag.asInt("TileY"), tag.asInt("TileZ"));
                final BlockVector3 newTilePosition = this.transform.apply(tilePosition2.subtract(this.from)).add(this.to).toBlockPoint();
                final CompoundTagBuilder builder = tag.createBuilder().putInt("TileX", newTilePosition.getBlockX()).putInt("TileY", newTilePosition.getBlockY()).putInt("TileZ", newTilePosition.getBlockZ());
                if (hasFacing) {
                    final boolean isPainting = state.getType() == EntityTypes.PAINTING;
                    final Direction direction = isPainting ? MCDirections.fromHorizontalHanging(tag.asInt("Facing")) : MCDirections.fromHanging(tag.asInt("Facing"));
                    if (direction != null) {
                        final Vector3 vector = this.transform.apply(direction.toVector()).subtract(this.transform.apply(Vector3.ZERO)).normalize();
                        final Direction newDirection = Direction.findClosest(vector, Direction.Flag.CARDINAL);
                        if (newDirection != null) {
                            builder.putByte("Facing", (byte)(isPainting ? MCDirections.toHorizontalHanging(newDirection) : MCDirections.toHanging(newDirection)));
                        }
                    }
                }
                if (hasRotation) {
                    final ListTag orgrot = state.getNbtData().getListTag("Rotation");
                    final Vector3 orgDirection = new Location(this.source, 0.0, 0.0, 0.0, orgrot.getFloat(0), orgrot.getFloat(1)).getDirection();
                    final Vector3 newDirection2 = this.transform.apply(orgDirection).subtract(this.transform.apply(Vector3.ZERO)).normalize();
                    builder.put("Rotation", new ListTag(FloatTag.class, Arrays.asList(new FloatTag((float)newDirection2.toYaw()), new FloatTag((float)newDirection2.toPitch()))));
                }
                return new BaseEntity(state.getType(), builder.build());
            }
            if (hasRotation) {
                final CompoundTagBuilder builder2 = tag.createBuilder();
                final ListTag orgrot2 = state.getNbtData().getListTag("Rotation");
                final Vector3 orgDirection2 = new Location(this.source, 0.0, 0.0, 0.0, orgrot2.getFloat(0), orgrot2.getFloat(1)).getDirection();
                final Vector3 newDirection3 = this.transform.apply(orgDirection2).subtract(this.transform.apply(Vector3.ZERO)).normalize();
                builder2.put("Rotation", new ListTag(FloatTag.class, Arrays.asList(new FloatTag((float)newDirection3.toYaw()), new FloatTag((float)newDirection3.toPitch()))));
                return new BaseEntity(state.getType(), builder2.build());
            }
        }
        return state;
    }
}
