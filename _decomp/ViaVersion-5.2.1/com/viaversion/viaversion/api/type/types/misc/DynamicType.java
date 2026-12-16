// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.misc;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.data.FullMappings;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.util.IdHolder;

public abstract class DynamicType<T extends IdHolder> extends Type<T>
{
    protected final Int2ObjectMap<DataReader<T>> readers;
    
    protected DynamicType(final Int2ObjectMap<DataReader<T>> readers, final Class<T> outputClass) {
        super(outputClass.getSimpleName(), outputClass);
        this.readers = readers;
    }
    
    protected DynamicType(final Class<T> outputClass) {
        this((Int2ObjectMap)new Int2ObjectOpenHashMap(), outputClass);
    }
    
    public DataFiller filler(final Protocol<?, ?, ?, ?> protocol) {
        return this.filler(protocol, true);
    }
    
    public DataFiller filler(final Protocol<?, ?, ?, ?> protocol, final boolean useMappedNames) {
        return new DataFiller(protocol, useMappedNames);
    }
    
    protected void readData(final ByteBuf buffer, final T value) {
        final DataReader<T> reader = this.readers.get(value.id());
        if (reader != null) {
            reader.read(buffer, value);
        }
    }
    
    public RawDataFiller rawFiller() {
        return new RawDataFiller();
    }
    
    protected abstract FullMappings mappings(final Protocol<?, ?, ?, ?> p0);
    
    public final class DataFiller
    {
        private final FullMappings mappings;
        private final boolean useMappedNames;
        
        private DataFiller(final Protocol<?, ?, ?, ?> protocol, final boolean useMappedNames) {
            Preconditions.checkNotNull((Object)(this.mappings = DynamicType.this.mappings(protocol)), "Mappings for %s are null", new Object[] { protocol.getClass() });
            this.useMappedNames = useMappedNames;
        }
        
        public DataFiller reader(final String identifier, final DataReader<T> reader) {
            DynamicType.this.readers.put(this.useMappedNames ? this.mappings.mappedId(identifier) : this.mappings.id(identifier), reader);
            return this;
        }
    }
    
    public final class RawDataFiller
    {
        public RawDataFiller reader(final int id, final DataReader<T> reader) {
            DynamicType.this.readers.put(id, reader);
            return this;
        }
    }
    
    @FunctionalInterface
    public interface DataReader<T>
    {
        void read(final ByteBuf p0, final T p1);
    }
}
