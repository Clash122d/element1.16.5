// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.item;

import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import com.viaversion.viaversion.api.type.Type;

public class StructuredDataType extends Type<StructuredData<?>>
{
    private StructuredDataKey<?>[] types;
    
    public StructuredDataType() {
        super(StructuredData.class);
    }
    
    @Override
    public void write(final ByteBuf buffer, final StructuredData<?> object) {
        Types.VAR_INT.writePrimitive(buffer, object.id());
        object.write(buffer);
    }
    
    @Override
    public StructuredData<?> read(final ByteBuf buffer) {
        Preconditions.checkNotNull((Object)this.types, (Object)"StructuredDataType has not been initialized");
        final int id = Types.VAR_INT.readPrimitive(buffer);
        final StructuredDataKey<?> key = this.key(id);
        if (key == null) {
            throw new IllegalArgumentException("No data component serializer found for id " + id);
        }
        return this.readData(buffer, key, id);
    }
    
    public StructuredDataKey<?> key(final int id) {
        return (id >= 0 && id < this.types.length) ? this.types[id] : null;
    }
    
    private <T> StructuredData<T> readData(final ByteBuf buffer, final StructuredDataKey<T> key, final int id) {
        return StructuredData.of(key, key.type().read(buffer), id);
    }
    
    public DataFiller filler(final Protocol<?, ?, ?, ?> protocol) {
        return new DataFiller(protocol);
    }
    
    public final class DataFiller
    {
        private final FullMappings mappings;
        
        private DataFiller(final Protocol<?, ?, ?, ?> protocol) {
            this.mappings = protocol.getMappingData().getDataComponentSerializerMappings();
            Preconditions.checkArgument(this.mappings != null, "No mappings found for protocol %s", new Object[] { protocol.getClass() });
            Preconditions.checkArgument(StructuredDataType.this.types == null, (Object)"StructuredDataType has already been initialized");
            StructuredDataType.this.types = new StructuredDataKey[this.mappings.mappedSize()];
        }
        
        public DataFiller add(final StructuredDataKey<?> key) {
            final int id = this.mappings.mappedId(key.identifier());
            Preconditions.checkArgument(id != -1, "No mapped id found for %s", new Object[] { key.identifier() });
            Preconditions.checkArgument(StructuredDataType.this.types[id] == null, "Data component serializer already exists for id %s", new Object[] { id });
            StructuredDataType.this.types[id] = key;
            return this;
        }
        
        public DataFiller add(final StructuredDataKey<?>... keys) {
            for (final StructuredDataKey<?> key : keys) {
                this.add(key);
            }
            return this;
        }
    }
}
