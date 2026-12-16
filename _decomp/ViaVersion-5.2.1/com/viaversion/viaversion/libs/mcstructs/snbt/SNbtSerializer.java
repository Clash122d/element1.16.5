// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt;

import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_14.SNbtDeserializer_v1_14;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_14.SNbtSerializer_v1_14;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_13.SNbtDeserializer_v1_13;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_12.SNbtDeserializer_v1_12;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_12.SNbtSerializer_v1_12;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_8.SNbtDeserializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_8.SNbtSerializer_v1_8;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_7.SNbtDeserializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_7.SNbtSerializer_v1_7;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtDeserializeException;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.snbt.exceptions.SNbtSerializeException;
import java.util.function.Supplier;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;

public class SNbtSerializer<T extends Tag>
{
    public static final SNbtSerializer<Tag> V1_7;
    public static final SNbtSerializer<CompoundTag> V1_8;
    public static final SNbtSerializer<CompoundTag> V1_12;
    public static final SNbtSerializer<CompoundTag> V1_13;
    public static final SNbtSerializer<CompoundTag> V1_14;
    public static final SNbtSerializer<CompoundTag> LATEST;
    private final Supplier<ISNbtSerializer> serializerSupplier;
    private final Supplier<ISNbtDeserializer<T>> deserializerSupplier;
    private ISNbtSerializer serializer;
    private ISNbtDeserializer<T> deserializer;
    
    public SNbtSerializer(final Supplier<ISNbtSerializer> serializerSupplier, final Supplier<ISNbtDeserializer<T>> deserializerSupplier) {
        this.serializerSupplier = serializerSupplier;
        this.deserializerSupplier = deserializerSupplier;
    }
    
    public ISNbtSerializer getSerializer() {
        if (this.serializer == null) {
            this.serializer = this.serializerSupplier.get();
        }
        return this.serializer;
    }
    
    public ISNbtDeserializer<T> getDeserializer() {
        if (this.deserializer == null) {
            this.deserializer = this.deserializerSupplier.get();
        }
        return this.deserializer;
    }
    
    public String serialize(final Tag tag) throws SNbtSerializeException {
        return this.getSerializer().serialize(tag);
    }
    
    @Nullable
    public String trySerialize(final Tag tag) {
        try {
            return this.serialize(tag);
        }
        catch (final SNbtSerializeException t) {
            return null;
        }
    }
    
    public T deserialize(final String s) throws SNbtDeserializeException {
        return this.getDeserializer().deserialize(s);
    }
    
    @Nullable
    public T tryDeserialize(final String s) {
        try {
            return this.deserialize(s);
        }
        catch (final SNbtDeserializeException t) {
            return null;
        }
    }
    
    static {
        V1_7 = new SNbtSerializer<Tag>((Supplier<ISNbtSerializer>)SNbtSerializer_v1_7::new, (Supplier<ISNbtDeserializer<Tag>>)SNbtDeserializer_v1_7::new);
        V1_8 = new SNbtSerializer<CompoundTag>((Supplier<ISNbtSerializer>)SNbtSerializer_v1_8::new, (Supplier<ISNbtDeserializer<CompoundTag>>)SNbtDeserializer_v1_8::new);
        V1_12 = new SNbtSerializer<CompoundTag>((Supplier<ISNbtSerializer>)SNbtSerializer_v1_12::new, (Supplier<ISNbtDeserializer<CompoundTag>>)SNbtDeserializer_v1_12::new);
        V1_13 = new SNbtSerializer<CompoundTag>((Supplier<ISNbtSerializer>)SNbtSerializer_v1_12::new, (Supplier<ISNbtDeserializer<CompoundTag>>)SNbtDeserializer_v1_13::new);
        V1_14 = new SNbtSerializer<CompoundTag>((Supplier<ISNbtSerializer>)SNbtSerializer_v1_14::new, (Supplier<ISNbtDeserializer<CompoundTag>>)SNbtDeserializer_v1_14::new);
        LATEST = SNbtSerializer.V1_14;
    }
}
