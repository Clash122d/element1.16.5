// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extent.transform;

import com.google.common.collect.ImmutableMap;
import com.fastasyncworldedit.core.registry.state.PropertyKeySet;
import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import java.util.Arrays;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockType;
import com.fastasyncworldedit.core.configuration.Settings;
import com.sk89q.jnbt.ByteTag;
import com.sk89q.jnbt.Tag;
import java.util.HashMap;
import com.sk89q.worldedit.internal.helper.MCDirections;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.registry.state.Property;
import javax.annotation.Nullable;
import com.sk89q.worldedit.math.Vector3;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.ArrayList;
import com.sk89q.worldedit.registry.state.DirectionalProperty;
import com.sk89q.worldedit.registry.state.AbstractProperty;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.util.Direction;
import java.util.Map;
import com.fastasyncworldedit.core.registry.state.PropertyKey;
import java.util.Set;
import org.apache.logging.log4j.Logger;
import com.fastasyncworldedit.core.extent.ResettableExtent;

public class BlockTransformExtent extends ResettableExtent
{
    private static final Logger LOGGER;
    private static final Set<PropertyKey> directional;
    private static final Map<Direction, PropertyKey> directionMap;
    private final int[] ALL;
    private Transform transform;
    private Transform transformInverse;
    private int[] BLOCK_ROTATION_BITMASK;
    private int[][] BLOCK_TRANSFORM;
    private int[][] BLOCK_TRANSFORM_INVERSE;
    
    public BlockTransformExtent(final Extent parent) {
        this(parent, new AffineTransform());
    }
    
    public BlockTransformExtent(final Extent extent, final Transform transform) {
        super(extent);
        this.ALL = new int[0];
        Preconditions.checkNotNull((Object)transform);
        this.transform = transform;
        this.transformInverse = this.transform.inverse();
        this.cache();
    }
    
    private static long combine(final Direction... directions) {
        long mask = 0L;
        for (final Direction dir : directions) {
            mask |= 1L << dir.ordinal();
        }
        return mask;
    }
    
    private static long[] adapt(final Direction... dirs) {
        final long[] arr = new long[dirs.length];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = 1L << dirs[i].ordinal();
        }
        return arr;
    }
    
    private static long[] adapt(final Long... dirs) {
        final long[] arr = new long[dirs.length];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = dirs[i];
        }
        return arr;
    }
    
    private static long[] getDirections(final AbstractProperty property) {
        if (property instanceof final DirectionalProperty directional) {
            return adapt((Direction[])directional.getValues().toArray(new Direction[0]));
        }
        final List values = property.getValues();
        final PropertyKey key = property.getKey();
        final String lowerCase = key.getName().toLowerCase();
        switch (lowerCase) {
            case "half": {
                return adapt(Direction.UP, Direction.DOWN);
            }
            case "type": {
                return adapt(combine(Direction.UP), combine(Direction.DOWN), 0L);
            }
            case "rotation": {
                final List<Direction> directions = new ArrayList<Direction>();
                for (final Object value : values) {
                    directions.add(Direction.fromRotationIndex((int)value).get());
                }
                return adapt((Direction[])directions.toArray(new Direction[0]));
            }
            case "axis": {
                switch (property.getValues().size()) {
                    case 3: {
                        return adapt(combine(Direction.EAST, Direction.WEST), combine(Direction.UP, Direction.DOWN), combine(Direction.SOUTH, Direction.NORTH));
                    }
                    case 2: {
                        return adapt(combine(Direction.EAST, Direction.WEST), combine(Direction.SOUTH, Direction.NORTH));
                    }
                    default: {
                        BlockTransformExtent.LOGGER.error("Invalid {} {}", (Object)property.getName(), (Object)property.getValues());
                        return null;
                    }
                }
                break;
            }
            case "facing": {
                final List<Direction> directions = new ArrayList<Direction>();
                for (final Object value : values) {
                    directions.add(Direction.valueOf(value.toString().toUpperCase(Locale.ROOT)));
                }
                return adapt((Direction[])directions.toArray(new Direction[0]));
            }
            case "face": {
                if (values.size() == 3) {
                    return adapt(combine(Direction.UP), combine(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST), combine(Direction.DOWN));
                }
                return null;
            }
            case "hinge": {
                return adapt(combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHEAST, Direction.SOUTHWEST), combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHEAST, Direction.SOUTHWEST));
            }
            case "shape": {
                if (values.contains("left")) {
                    return adapt(combine(Direction.EAST, Direction.WEST), combine(Direction.NORTH, Direction.SOUTH));
                }
                if (values.contains("straight")) {
                    final ArrayList<Long> result = new ArrayList<Long>();
                    for (final Object value : values) {
                        final String string = value.toString();
                        switch (string) {
                            case "straight": {
                                result.add(combine(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST));
                                continue;
                            }
                            case "inner_left": {
                                result.add(orIndex(combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHWEST, Direction.SOUTHEAST), property.getIndexFor("outer_right"), property.getIndexFor("outer_left")));
                                continue;
                            }
                            case "inner_right": {
                                result.add(orIndex(combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHWEST, Direction.SOUTHEAST), property.getIndexFor("outer_right"), property.getIndexFor("outer_left")));
                                continue;
                            }
                            case "outer_left": {
                                result.add(orIndex(combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHWEST, Direction.SOUTHEAST), property.getIndexFor("inner_left"), property.getIndexFor("inner_right")));
                                continue;
                            }
                            case "outer_right": {
                                result.add(orIndex(combine(Direction.NORTHEAST, Direction.NORTHWEST, Direction.SOUTHWEST, Direction.SOUTHEAST), property.getIndexFor("inner_left"), property.getIndexFor("inner_right")));
                                continue;
                            }
                            default: {
                                BlockTransformExtent.LOGGER.warn("Unknown direction {}", value);
                                result.add(0L);
                                continue;
                            }
                        }
                    }
                    return adapt((Long[])result.toArray(new Long[0]));
                }
                final List<Long> directions2 = new ArrayList<Long>();
                for (final Object value : values) {
                    final String string2 = value.toString();
                    switch (string2) {
                        case "north_south": {
                            directions2.add(combine(Direction.NORTH, Direction.SOUTH));
                            continue;
                        }
                        case "east_west": {
                            directions2.add(combine(Direction.EAST, Direction.WEST));
                            continue;
                        }
                        case "ascending_east": {
                            directions2.add(combine(Direction.ASCENDING_EAST));
                            continue;
                        }
                        case "ascending_west": {
                            directions2.add(combine(Direction.ASCENDING_WEST));
                            continue;
                        }
                        case "ascending_north": {
                            directions2.add(combine(Direction.ASCENDING_NORTH));
                            continue;
                        }
                        case "ascending_south": {
                            directions2.add(combine(Direction.ASCENDING_SOUTH));
                            continue;
                        }
                        case "south_east": {
                            directions2.add(combine(Direction.SOUTHEAST));
                            continue;
                        }
                        case "south_west": {
                            directions2.add(combine(Direction.SOUTHWEST));
                            continue;
                        }
                        case "north_west": {
                            directions2.add(combine(Direction.NORTHWEST));
                            continue;
                        }
                        case "north_east": {
                            directions2.add(combine(Direction.NORTHEAST));
                            continue;
                        }
                        default: {
                            BlockTransformExtent.LOGGER.warn("Unknown direction {}", value);
                            directions2.add(0L);
                            continue;
                        }
                    }
                }
                return adapt((Long[])directions2.toArray(new Long[0]));
            }
            default: {
                return null;
            }
        }
    }
    
    private static boolean hasDirection(final long mask, final Direction dir) {
        return (mask & 1L << dir.ordinal()) != 0x0L;
    }
    
    private static long orIndex(long mask, final int... indexes) {
        for (final int index : indexes) {
            mask |= 1L << index + Direction.values().length;
        }
        return mask;
    }
    
    private static boolean hasIndex(final long mask, final int index) {
        return (mask >> Direction.values().length & (long)(1 << index)) == 0x0L;
    }
    
    @Nullable
    private static Integer getNewStateIndex(final Transform transform, final long[] directions, final int oldIndex) {
        final long oldDirMask = directions[oldIndex];
        if (oldDirMask == 0L) {
            return null;
        }
        Integer newIndex = null;
        for (final Direction oldDirection : Direction.values()) {
            if (hasDirection(oldDirMask, oldDirection)) {
                final Vector3 oldVector = oldDirection.toVector();
                final Vector3 newVector = transform.apply(oldVector).subtract(transform.apply(Vector3.ZERO)).normalize();
                boolean flip = false;
                if (transform instanceof final AffineTransform affineTransform) {
                    flip = affineTransform.isScaled(oldVector);
                }
                if (flip || !oldVector.equalsFuzzy(newVector)) {
                    double closest = oldVector.normalize().dot(newVector);
                    for (int i = 0; i < directions.length; ++i) {
                        final int j = (oldIndex + i) % directions.length;
                        final long newDirMask = directions[j];
                        if (hasIndex(oldDirMask, j)) {
                            for (final Direction v : Direction.values()) {
                                if (hasDirection(newDirMask, v)) {
                                    final double dot = v.toVector().normalize().dot(newVector);
                                    if (dot > closest || (flip && dot >= closest)) {
                                        closest = dot;
                                        newIndex = j;
                                    }
                                }
                            }
                        }
                    }
                    if (newIndex != null) {
                        return newIndex;
                    }
                }
            }
        }
        return newIndex;
    }
    
    private static boolean isDirectional(final Property property) {
        if (property instanceof DirectionalProperty) {
            return true;
        }
        if (BlockTransformExtent.directional.contains(property.getKey())) {
            return true;
        }
        final List<?> values = property.getValues();
        return values.contains("top") || values.contains("left");
    }
    
    private static BaseBlock transformBaseBlockNBT(final BlockState transformed, CompoundTag tag, final Transform transform) {
        if (tag != null) {
            if (tag.containsKey("Rot")) {
                final int rot = tag.asInt("Rot");
                final Direction direction = MCDirections.fromRotation(rot);
                if (direction != null) {
                    final Vector3 applyAbsolute = transform.apply(direction.toVector());
                    final Vector3 applyOrigin = transform.apply(Vector3.ZERO);
                    applyAbsolute.mutX(applyAbsolute.getX() - applyOrigin.getX());
                    applyAbsolute.mutY(applyAbsolute.getY() - applyOrigin.getY());
                    applyAbsolute.mutZ(applyAbsolute.getZ() - applyOrigin.getZ());
                    final Direction newDirection = Direction.findClosest(applyAbsolute, Direction.Flag.CARDINAL | Direction.Flag.ORDINAL | Direction.Flag.SECONDARY_ORDINAL);
                    if (newDirection != null) {
                        final Map<String, Tag> values = new HashMap<String, Tag>(tag.getValue());
                        values.put("Rot", new ByteTag((byte)MCDirections.toRotation(newDirection)));
                        tag = new CompoundTag(values);
                    }
                }
            }
            return new BaseBlock(transformed, tag);
        }
        return transformed.toBaseBlock();
    }
    
    private static int transformState(final BlockState state, final Transform transform) {
        int newMaskedId = state.getInternalId();
        final BlockType type = state.getBlockType();
        if (type.hasProperty(PropertyKey.NORTH) && type.hasProperty(PropertyKey.EAST) && type.hasProperty(PropertyKey.SOUTH) && type.hasProperty(PropertyKey.WEST)) {
            BlockState tmp = state;
            for (final Map.Entry<Direction, PropertyKey> entry : BlockTransformExtent.directionMap.entrySet()) {
                final Direction newDir = Direction.findClosest(transform.apply(entry.getKey().toVector()), Direction.Flag.CARDINAL);
                if (newDir != null) {
                    final Object dirState = state.getState(entry.getValue());
                    tmp = tmp.with((PropertyKey)BlockTransformExtent.directionMap.get(newDir), dirState);
                }
            }
            newMaskedId = tmp.getInternalId();
        }
        for (final AbstractProperty property : type.getProperties()) {
            if (isDirectional(property)) {
                final long[] directions = getDirections(property);
                if (directions == null) {
                    continue;
                }
                final int oldIndex = property.getIndex(state.getInternalId());
                if (oldIndex >= directions.length) {
                    if (!Settings.settings().ENABLED_COMPONENTS.DEBUG) {
                        continue;
                    }
                    BlockTransformExtent.LOGGER.warn(String.format("Index outside direction array length found for block:{%s} property:{%s}", state.getBlockType().getId(), property.getName()));
                }
                else {
                    final Integer newIndex = getNewStateIndex(transform, directions, oldIndex);
                    if (newIndex == null) {
                        continue;
                    }
                    newMaskedId = property.modifyIndex(newMaskedId, newIndex);
                }
            }
        }
        return newMaskedId;
    }
    
    private void cache() {
        this.BLOCK_ROTATION_BITMASK = new int[BlockTypes.size()];
        this.BLOCK_TRANSFORM = new int[BlockTypes.size()][];
        this.BLOCK_TRANSFORM_INVERSE = new int[BlockTypes.size()][];
        for (int i = 0; i < this.BLOCK_TRANSFORM.length; ++i) {
            this.BLOCK_TRANSFORM[i] = this.ALL;
            this.BLOCK_TRANSFORM_INVERSE[i] = this.ALL;
            final BlockType type = BlockTypes.get(i);
            int bitMask = 0;
            for (final AbstractProperty property : type.getProperties()) {
                if (isDirectional(property)) {
                    this.BLOCK_TRANSFORM[i] = null;
                    this.BLOCK_TRANSFORM_INVERSE[i] = null;
                    bitMask |= property.getBitMask();
                }
            }
            if (bitMask != 0) {
                this.BLOCK_ROTATION_BITMASK[i] = bitMask;
            }
        }
    }
    
    public Transform getTransform() {
        return this.transform;
    }
    
    private <T extends BlockStateHolder<T>> T transformBlock(final T block, final boolean reverse) {
        return transform(block, reverse ? this.transform.inverse() : this.transform);
    }
    
    @Override
    public BlockState getBlock(final BlockVector3 position) {
        return this.transformBlock(super.getBlock(position), false).toImmutableState();
    }
    
    @Override
    public BlockState getBlock(final int x, final int y, final int z) {
        return this.transformBlock(super.getBlock(x, y, z), false).toImmutableState();
    }
    
    @Override
    public BaseBlock getFullBlock(final BlockVector3 position) {
        return this.transformBlock(super.getFullBlock(position), false).toBaseBlock();
    }
    
    @Override
    public BaseBlock getFullBlock(final int x, final int y, final int z) {
        return this.transformBlock(super.getFullBlock(x, y, z), false).toBaseBlock();
    }
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final BlockVector3 location, final B block) throws WorldEditException {
        return super.setBlock(location, this.transformInverse(block));
    }
    
    @Override
    public <T extends BlockStateHolder<T>> boolean setBlock(final int x, final int y, final int z, final T block) throws WorldEditException {
        return super.setBlock(x, y, z, this.transformInverse(block));
    }
    
    public void setTransform(final Transform affine) {
        this.transform = affine;
        this.transformInverse = this.transform.inverse();
        this.cache();
    }
    
    public static <B extends BlockStateHolder<B>> B transform(@Nonnull final B block, @Nonnull final Transform transform) {
        final BlockState state = block.toImmutableState();
        final int transformedId = transformState(state, transform);
        final BlockState transformed = BlockState.getFromInternalId(transformedId);
        if (block.hasNbtData()) {
            return (B)transformBaseBlockNBT(transformed, block.getNbtData(), transform);
        }
        return (B)((block instanceof BaseBlock) ? transformed.toBaseBlock() : transformed);
    }
    
    private BlockState transform(final BlockState state, final int[][] transformArray, final Transform transform) {
        final int typeId = state.getInternalBlockTypeId();
        int[] arr = transformArray[typeId];
        if (arr == this.ALL) {
            return state;
        }
        if (arr == null) {
            final int n = typeId;
            final int[] array = new int[state.getBlockType().getMaxStateId() + 1];
            transformArray[n] = array;
            arr = array;
            Arrays.fill(arr, -1);
        }
        final int mask = this.BLOCK_ROTATION_BITMASK[typeId];
        final int internalId = state.getInternalId();
        final int maskedId = internalId & mask;
        int newMaskedId = arr[maskedId >> BlockTypesCache.BIT_OFFSET];
        if (newMaskedId != -1) {
            return BlockState.getFromInternalId(newMaskedId | (internalId & ~mask));
        }
        newMaskedId = transformState(state, transform);
        arr[maskedId >> BlockTypesCache.BIT_OFFSET] = (newMaskedId & mask);
        return BlockState.getFromInternalId(newMaskedId);
    }
    
    public final BaseBlock transform(final BlockStateHolder<BaseBlock> block) {
        final BlockState transformed = this.transform(block.toImmutableState());
        if (block.hasNbtData()) {
            return transformBaseBlockNBT(transformed, block.getNbtData(), this.transform);
        }
        return transformed.toBaseBlock();
    }
    
    protected final BlockStateHolder transformInverse(final BlockStateHolder block) {
        final BlockState transformed = this.transformInverse(block.toImmutableState());
        if (block.hasNbtData()) {
            return transformBaseBlockNBT(transformed, block.getNbtData(), this.transformInverse);
        }
        return transformed;
    }
    
    public final BlockState transform(final BlockState block) {
        return this.transform(block, this.BLOCK_TRANSFORM, this.transform);
    }
    
    private BlockState transformInverse(final BlockState block) {
        return this.transform(block, this.BLOCK_TRANSFORM_INVERSE, this.transformInverse);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        directional = PropertyKeySet.of(new PropertyKey[] { PropertyKey.HALF, PropertyKey.ROTATION, PropertyKey.AXIS, PropertyKey.FACING, PropertyKey.FACE, PropertyKey.SHAPE, PropertyKey.NORTH, PropertyKey.EAST, PropertyKey.SOUTH, PropertyKey.WEST });
        directionMap = (Map)ImmutableMap.of((Object)Direction.NORTH, (Object)PropertyKey.NORTH, (Object)Direction.EAST, (Object)PropertyKey.EAST, (Object)Direction.SOUTH, (Object)PropertyKey.SOUTH, (Object)Direction.WEST, (Object)PropertyKey.WEST);
    }
}
