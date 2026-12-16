// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import java.util.Iterator;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.nbt.tag.Tag;
import java.util.Map;

record ArmorTrimMaterial(String assetName, int itemId, float itemModelIndex, Map<String, String> overrideArmorMaterials, Tag description) {
    public static final HolderType<ArmorTrimMaterial> TYPE1_20_5;
    public static final HolderType<ArmorTrimMaterial> TYPE1_21_2;
    public static final HolderType<ArmorTrimMaterial> TYPE1_21_4;
    
    public ArmorTrimMaterial(final String assetName, final int itemId, final Map<String, String> overrideArmorMaterials, final Tag description) {
        this(assetName, itemId, 0.0f, overrideArmorMaterials, description);
    }
    
    public ArmorTrimMaterial rewrite(final Int2IntFunction idRewriteFunction) {
        return new ArmorTrimMaterial(this.assetName, idRewriteFunction.applyAsInt(this.itemId), this.itemModelIndex, this.overrideArmorMaterials, this.description);
    }
    
    static {
        TYPE1_20_5 = new HolderType<ArmorTrimMaterial>() {
            @Override
            public ArmorTrimMaterial readDirect(final ByteBuf buffer) {
                final String assetName = Types.STRING.read(buffer);
                final int item = Types.VAR_INT.readPrimitive(buffer);
                final float itemModelIndex = buffer.readFloat();
                final int overrideArmorMaterialsSize = Types.VAR_INT.readPrimitive(buffer);
                final Map<String, String> overrideArmorMaterials = new Object2ObjectArrayMap<String, String>(overrideArmorMaterialsSize);
                for (int i = 0; i < overrideArmorMaterialsSize; ++i) {
                    final int key = Types.VAR_INT.readPrimitive(buffer);
                    final String value = Types.STRING.read(buffer);
                    overrideArmorMaterials.put(Integer.toString(key), value);
                }
                final Tag description = Types.TAG.read(buffer);
                return new ArmorTrimMaterial(assetName, item, itemModelIndex, overrideArmorMaterials, description);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final ArmorTrimMaterial value) {
                Types.STRING.write(buffer, value.assetName());
                Types.VAR_INT.writePrimitive(buffer, value.itemId());
                buffer.writeFloat(value.itemModelIndex());
                Types.VAR_INT.writePrimitive(buffer, value.overrideArmorMaterials().size());
                for (final Map.Entry<String, String> entry : value.overrideArmorMaterials().entrySet()) {
                    Types.VAR_INT.writePrimitive(buffer, Integer.parseInt(entry.getKey()));
                    Types.STRING.write(buffer, entry.getValue());
                }
                Types.TAG.write(buffer, value.description());
            }
        };
        TYPE1_21_2 = new HolderType<ArmorTrimMaterial>() {
            @Override
            public ArmorTrimMaterial readDirect(final ByteBuf buffer) {
                final String assetName = Types.STRING.read(buffer);
                final int item = Types.VAR_INT.readPrimitive(buffer);
                final float itemModelIndex = buffer.readFloat();
                final int overrideArmorMaterialsSize = Types.VAR_INT.readPrimitive(buffer);
                final Map<String, String> overrideArmorMaterials = new Object2ObjectArrayMap<String, String>(overrideArmorMaterialsSize);
                for (int i = 0; i < overrideArmorMaterialsSize; ++i) {
                    final String key = Types.STRING.read(buffer);
                    final String value = Types.STRING.read(buffer);
                    overrideArmorMaterials.put(key, value);
                }
                final Tag description = Types.TAG.read(buffer);
                return new ArmorTrimMaterial(assetName, item, itemModelIndex, overrideArmorMaterials, description);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final ArmorTrimMaterial value) {
                Types.STRING.write(buffer, value.assetName());
                Types.VAR_INT.writePrimitive(buffer, value.itemId());
                buffer.writeFloat(value.itemModelIndex());
                Types.VAR_INT.writePrimitive(buffer, value.overrideArmorMaterials().size());
                for (final Map.Entry<String, String> entry : value.overrideArmorMaterials().entrySet()) {
                    Types.STRING.write(buffer, entry.getKey());
                    Types.STRING.write(buffer, entry.getValue());
                }
                Types.TAG.write(buffer, value.description());
            }
        };
        TYPE1_21_4 = new HolderType<ArmorTrimMaterial>() {
            @Override
            public ArmorTrimMaterial readDirect(final ByteBuf buffer) {
                final String assetName = Types.STRING.read(buffer);
                final int item = Types.VAR_INT.readPrimitive(buffer);
                final int overrideArmorMaterialsSize = Types.VAR_INT.readPrimitive(buffer);
                final Map<String, String> overrideArmorMaterials = new Object2ObjectArrayMap<String, String>(overrideArmorMaterialsSize);
                for (int i = 0; i < overrideArmorMaterialsSize; ++i) {
                    final String key = Types.STRING.read(buffer);
                    final String value = Types.STRING.read(buffer);
                    overrideArmorMaterials.put(key, value);
                }
                final Tag description = Types.TAG.read(buffer);
                return new ArmorTrimMaterial(assetName, item, overrideArmorMaterials, description);
            }
            
            @Override
            public void writeDirect(final ByteBuf buffer, final ArmorTrimMaterial value) {
                Types.STRING.write(buffer, value.assetName());
                Types.VAR_INT.writePrimitive(buffer, value.itemId());
                Types.VAR_INT.writePrimitive(buffer, value.overrideArmorMaterials().size());
                for (final Map.Entry<String, String> entry : value.overrideArmorMaterials().entrySet()) {
                    Types.STRING.write(buffer, entry.getKey());
                    Types.STRING.write(buffer, entry.getValue());
                }
                Types.TAG.write(buffer, value.description());
            }
        };
    }
}
