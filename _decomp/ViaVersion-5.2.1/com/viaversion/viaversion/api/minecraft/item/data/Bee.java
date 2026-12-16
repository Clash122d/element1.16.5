// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.nbt.tag.CompoundTag;

record Bee(CompoundTag entityData, int ticksInHive, int minTicksInHive) {
    public static final Type<Bee> TYPE;
    public static final Type<Bee[]> ARRAY_TYPE;
    
    static {
        TYPE = new Type<Bee>() {
            @Override
            public Bee read(final ByteBuf buffer) {
                final CompoundTag entityData = Types.COMPOUND_TAG.read(buffer);
                final int ticksInHive = Types.VAR_INT.readPrimitive(buffer);
                final int minTicksInHive = Types.VAR_INT.readPrimitive(buffer);
                return new Bee(entityData, ticksInHive, minTicksInHive);
            }
            
            @Override
            public void write(final ByteBuf buffer, final Bee value) {
                Types.COMPOUND_TAG.write(buffer, value.entityData);
                Types.VAR_INT.writePrimitive(buffer, value.ticksInHive);
                Types.VAR_INT.writePrimitive(buffer, value.minTicksInHive);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)Bee.TYPE);
    }
}
