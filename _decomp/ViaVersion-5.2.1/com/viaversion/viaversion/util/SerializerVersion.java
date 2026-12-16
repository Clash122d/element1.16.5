// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentCodec;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.libs.mcstructs.snbt.SNbtSerializer;
import com.viaversion.viaversion.libs.mcstructs.text.serializer.TextComponentSerializer;

public enum SerializerVersion
{
    V1_6(TextComponentSerializer.V1_6, (SNbtSerializer<? extends Tag>)null), 
    V1_7(TextComponentSerializer.V1_7, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_7), 
    V1_8(TextComponentSerializer.V1_8, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_8), 
    V1_9(TextComponentSerializer.V1_9, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_8), 
    V1_12(TextComponentSerializer.V1_12, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_12), 
    V1_13(TextComponentSerializer.V1_12, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_13), 
    V1_14(TextComponentSerializer.V1_14, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_15(TextComponentSerializer.V1_15, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_16(TextComponentSerializer.V1_16, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_17(TextComponentSerializer.V1_17, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_18(TextComponentSerializer.V1_18, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_19_4(TextComponentSerializer.V1_19_4, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_20_3(TextComponentCodec.V1_20_3, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_20_5((TextComponentCodec)TextComponentCodec.V1_20_5, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14), 
    V1_21_4((TextComponentCodec)TextComponentCodec.V1_21_4, (SNbtSerializer<? extends Tag>)SNbtSerializer.V1_14);
    
    final TextComponentSerializer jsonSerializer;
    final SNbtSerializer<? extends Tag> snbtSerializer;
    final TextComponentCodec codec;
    
    private SerializerVersion(final TextComponentSerializer jsonSerializer, final SNbtSerializer<? extends Tag> snbtSerializer) {
        this.jsonSerializer = jsonSerializer;
        this.snbtSerializer = snbtSerializer;
        this.codec = null;
    }
    
    private SerializerVersion(final TextComponentCodec codec, final SNbtSerializer<? extends Tag> snbtSerializer) {
        this.codec = codec;
        this.jsonSerializer = codec.asSerializer();
        this.snbtSerializer = snbtSerializer;
    }
    
    public String toString(final ATextComponent component) {
        return this.jsonSerializer.serialize(component);
    }
    
    public JsonElement toJson(final ATextComponent component) {
        return this.jsonSerializer.serializeJson(component);
    }
    
    public Tag toTag(final ATextComponent component) {
        if (this.codec == null) {
            throw new IllegalStateException("Cannot convert component to NBT with this version");
        }
        return this.codec.serializeNbt(component);
    }
    
    public ATextComponent toComponent(final JsonElement json) {
        return this.jsonSerializer.deserialize(json);
    }
    
    public ATextComponent toComponent(final String json) {
        if (this.ordinal() >= SerializerVersion.V1_20_3.ordinal()) {
            return this.jsonSerializer.deserializeParser(json);
        }
        if (this.ordinal() >= SerializerVersion.V1_9.ordinal()) {
            return this.jsonSerializer.deserializeReader(json);
        }
        return this.jsonSerializer.deserialize(json);
    }
    
    public ATextComponent toComponent(final Tag tag) {
        if (this.codec == null) {
            throw new IllegalStateException("Cannot convert NBT to component with this version");
        }
        return this.codec.deserializeNbtTree(tag);
    }
    
    public Tag toTag(final String snbt) {
        if (this.snbtSerializer == null) {
            throw new IllegalStateException("Cannot convert SNBT to NBT with this version");
        }
        try {
            return (Tag)this.snbtSerializer.deserialize(snbt);
        }
        catch (final SNbtDeserializeException e) {
            throw new RuntimeException(e);
        }
    }
    
    public String toSNBT(final Tag tag) {
        if (this.snbtSerializer == null) {
            throw new IllegalStateException("Cannot convert SNBT to NBT with this version");
        }
        try {
            return this.snbtSerializer.serialize(tag);
        }
        catch (final SNbtSerializeException e) {
            throw new RuntimeException(e);
        }
    }
}
