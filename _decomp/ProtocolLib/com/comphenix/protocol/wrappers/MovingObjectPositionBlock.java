// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import com.comphenix.protocol.reflect.StructureModifier;
import com.comphenix.protocol.reflect.accessors.Accessors;
import com.comphenix.protocol.utility.MinecraftReflection;
import com.comphenix.protocol.reflect.EquivalentConverter;
import com.comphenix.protocol.reflect.accessors.ConstructorAccessor;
import org.bukkit.util.Vector;

public class MovingObjectPositionBlock implements Cloneable
{
    private static final Class<?> NMS_CLASS;
    private BlockPosition position;
    private Vector posVector;
    private EnumWrappers.Direction direction;
    private boolean insideBlock;
    private static ConstructorAccessor constructor;
    
    public MovingObjectPositionBlock() {
    }
    
    public MovingObjectPositionBlock(final BlockPosition position, final Vector posVector, final EnumWrappers.Direction direction, final boolean insideBlock) {
        this.position = position;
        this.posVector = posVector;
        this.direction = direction;
        this.insideBlock = insideBlock;
    }
    
    public static Class<?> getNmsClass() {
        return MovingObjectPositionBlock.NMS_CLASS;
    }
    
    public BlockPosition getBlockPosition() {
        return this.position;
    }
    
    public void setBlockPosition(final BlockPosition position) {
        this.position = position;
    }
    
    public Vector getPosVector() {
        return this.posVector;
    }
    
    public void setPosVector(final Vector vector) {
        this.posVector = vector;
    }
    
    public EnumWrappers.Direction getDirection() {
        return this.direction;
    }
    
    public void setDirection(final EnumWrappers.Direction direction) {
        this.direction = direction;
    }
    
    public boolean isInsideBlock() {
        return this.insideBlock;
    }
    
    public void setInsideBlock(final boolean insideBlock) {
        this.insideBlock = insideBlock;
    }
    
    public static EquivalentConverter<MovingObjectPositionBlock> getConverter() {
        return Converters.ignoreNull((EquivalentConverter<MovingObjectPositionBlock>)new EquivalentConverter<MovingObjectPositionBlock>() {
            @Override
            public Object getGeneric(final MovingObjectPositionBlock specific) {
                if (MovingObjectPositionBlock.constructor == null) {
                    MovingObjectPositionBlock.constructor = Accessors.getConstructorAccessor(MovingObjectPositionBlock.NMS_CLASS, MinecraftReflection.getVec3DClass(), EnumWrappers.getDirectionClass(), MinecraftReflection.getBlockPositionClass(), Boolean.TYPE);
                }
                final Object nmsVector = BukkitConverters.getVectorConverter().getGeneric(specific.posVector);
                final Object nmsDirection = EnumWrappers.getDirectionConverter().getGeneric(specific.direction);
                final Object nmsBlockPos = BlockPosition.getConverter().getGeneric(specific.position);
                return MovingObjectPositionBlock.constructor.invoke(nmsVector, nmsDirection, nmsBlockPos, specific.insideBlock);
            }
            
            @Override
            public MovingObjectPositionBlock getSpecific(final Object generic) {
                final StructureModifier<Object> modifier = new StructureModifier<Object>(generic.getClass()).withTarget(generic);
                final EnumWrappers.Direction direction = modifier.withType(EnumWrappers.getDirectionClass(), EnumWrappers.getDirectionConverter()).read(0);
                final BlockPosition blockPos = modifier.withType(MinecraftReflection.getBlockPositionClass(), BlockPosition.getConverter()).read(0);
                final Vector posVector = modifier.withType(MinecraftReflection.getVec3DClass(), BukkitConverters.getVectorConverter()).read(0);
                final boolean insideBlock = modifier.withType(Boolean.TYPE).read(1);
                return new MovingObjectPositionBlock(blockPos, posVector, direction, insideBlock);
            }
            
            @Override
            public Class<MovingObjectPositionBlock> getSpecificType() {
                return MovingObjectPositionBlock.class;
            }
        });
    }
    
    static {
        NMS_CLASS = MinecraftReflection.getNullableNMS("world.phys.MovingObjectPositionBlock", "world.phys.BlockHitResult", "MovingObjectPositionBlock");
    }
}
