// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import java.util.UUID;
import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.type.Type;

record AttributeModifiers1_20_5(AttributeModifier[] modifiers, boolean showInTooltip) {
    public static final Type<AttributeModifiers1_20_5> TYPE;
    
    static {
        TYPE = new Type<AttributeModifiers1_20_5>() {
            @Override
            public AttributeModifiers1_20_5 read(final ByteBuf buffer) {
                final AttributeModifier[] modifiers = AttributeModifier.ARRAY_TYPE.read(buffer);
                final boolean showInTooltip = buffer.readBoolean();
                return new AttributeModifiers1_20_5(modifiers, showInTooltip);
            }
            
            @Override
            public void write(final ByteBuf buffer, final AttributeModifiers1_20_5 value) {
                AttributeModifier.ARRAY_TYPE.write(buffer, value.modifiers());
                buffer.writeBoolean(value.showInTooltip());
            }
        };
    }
    
    record AttributeModifier(int attribute, ModifierData modifier, int slotType) {
        public static final Type<AttributeModifier> TYPE;
        public static final Type<AttributeModifier[]> ARRAY_TYPE;
        
        static {
            TYPE = new Type<AttributeModifier>() {
                @Override
                public AttributeModifier read(final ByteBuf buffer) {
                    final int attribute = Types.VAR_INT.readPrimitive(buffer);
                    final ModifierData modifier = ModifierData.TYPE.read(buffer);
                    final int slot = Types.VAR_INT.readPrimitive(buffer);
                    return new AttributeModifier(attribute, modifier, slot);
                }
                
                @Override
                public void write(final ByteBuf buffer, final AttributeModifier value) {
                    Types.VAR_INT.writePrimitive(buffer, value.attribute);
                    ModifierData.TYPE.write(buffer, value.modifier);
                    Types.VAR_INT.writePrimitive(buffer, value.slotType);
                }
            };
            ARRAY_TYPE = new ArrayType((Type<Object>)AttributeModifier.TYPE);
        }
    }
    
    record ModifierData(UUID uuid, String name, double amount, int operation) {
        public static final Type<ModifierData> TYPE;
        
        static {
            TYPE = new Type<ModifierData>() {
                @Override
                public ModifierData read(final ByteBuf buffer) {
                    final UUID uuid = Types.UUID.read(buffer);
                    final String name = Types.STRING.read(buffer);
                    final double amount = buffer.readDouble();
                    final int operation = Types.VAR_INT.readPrimitive(buffer);
                    return new ModifierData(uuid, name, amount, operation);
                }
                
                @Override
                public void write(final ByteBuf buffer, final ModifierData value) {
                    Types.UUID.write(buffer, value.uuid);
                    Types.STRING.write(buffer, value.name);
                    buffer.writeDouble(value.amount);
                    Types.VAR_INT.writePrimitive(buffer, value.operation);
                }
            };
        }
    }
}
