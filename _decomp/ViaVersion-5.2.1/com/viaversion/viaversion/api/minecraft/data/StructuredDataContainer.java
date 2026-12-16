// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.data;

import com.viaversion.viaversion.api.Via;
import java.util.Iterator;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.function.Function;
import com.viaversion.viaversion.util.Unit;
import com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectOpenHashMap;
import com.viaversion.viaversion.api.data.FullMappings;
import java.util.Map;

public final class StructuredDataContainer
{
    private final Map<StructuredDataKey<?>, StructuredData<?>> data;
    private FullMappings lookup;
    private boolean mappedNames;
    
    public StructuredDataContainer(final Map<StructuredDataKey<?>, StructuredData<?>> data) {
        this.data = data;
    }
    
    public StructuredDataContainer(final StructuredData<?>[] dataArray) {
        this(new Reference2ObjectOpenHashMap<StructuredDataKey<?>, StructuredData<?>>(dataArray.length));
        for (final StructuredData<?> data : dataArray) {
            this.data.put(data.key(), data);
        }
    }
    
    public StructuredDataContainer() {
        this(new Reference2ObjectOpenHashMap<StructuredDataKey<?>, StructuredData<?>>());
    }
    
    public <T> T get(final StructuredDataKey<T> key) {
        final StructuredData<?> data = this.data.get(key);
        if (data == null || data.isEmpty()) {
            return null;
        }
        return (T)data.value();
    }
    
    public <T> StructuredData<T> getData(final StructuredDataKey<T> key) {
        return (StructuredData)this.data.get(key);
    }
    
    public <T> StructuredData<T> getNonEmptyData(final StructuredDataKey<T> key) {
        final StructuredData<?> data = this.data.get(key);
        return (StructuredData<T>)((data != null && data.isPresent()) ? data : null);
    }
    
    public <T> void set(final StructuredDataKey<T> key, final T value) {
        final int id = this.serializerId(key);
        if (id != -1) {
            this.data.put(key, StructuredData.of((StructuredDataKey<?>)key, value, id));
        }
    }
    
    public void set(final StructuredDataKey<Unit> key) {
        this.set(key, Unit.INSTANCE);
    }
    
    public void setEmpty(final StructuredDataKey<?> key) {
        this.data.put(key, StructuredData.empty(key, this.serializerId(key)));
    }
    
    public <T> void replace(final StructuredDataKey<T> key, final Function<T, T> valueMapper) {
        final StructuredData<T> data = this.getNonEmptyData(key);
        if (data == null) {
            return;
        }
        final T replacement = valueMapper.apply(data.value());
        if (replacement != null) {
            data.setValue(replacement);
        }
        else {
            this.data.remove(key);
        }
    }
    
    public <T> void replaceKey(final StructuredDataKey<T> key, final StructuredDataKey<T> toKey) {
        this.replace((StructuredDataKey<Object>)key, (StructuredDataKey<Object>)toKey, Function.identity());
    }
    
    public <T, V> void replace(final StructuredDataKey<T> key, final StructuredDataKey<V> toKey, final Function<T, V> valueMapper) {
        final StructuredData<?> data = this.data.remove(key);
        if (data == null) {
            return;
        }
        if (data.isPresent()) {
            final T value = (T)data.value();
            final V replacement = valueMapper.apply(value);
            if (replacement != null) {
                this.set(toKey, replacement);
            }
        }
        else {
            this.setEmpty(toKey);
        }
    }
    
    public void remove(final StructuredDataKey<?> key) {
        this.data.remove(key);
    }
    
    public boolean has(final StructuredDataKey<?> key) {
        return this.data.containsKey(key);
    }
    
    public boolean hasValue(final StructuredDataKey<?> key) {
        final StructuredData<?> data = this.data.get(key);
        return data != null && data.isPresent();
    }
    
    public boolean hasEmpty(final StructuredDataKey<?> key) {
        final StructuredData<?> data = this.data.get(key);
        return data != null && data.isEmpty();
    }
    
    public void setIdLookup(final Protocol<?, ?, ?, ?> protocol, final boolean mappedNames) {
        Preconditions.checkNotNull((Object)(this.lookup = protocol.getMappingData().getDataComponentSerializerMappings()), (Object)"Data component serializer mappings are null");
        this.mappedNames = mappedNames;
    }
    
    public void updateIds(final Protocol<?, ?, ?, ?> protocol, final Int2IntFunction rewriter) {
        for (final StructuredData<?> data : this.data.values()) {
            final int mappedId = rewriter.applyAsInt(data.id());
            if (mappedId == -1) {
                continue;
            }
            data.setId(mappedId);
        }
    }
    
    public StructuredDataContainer copy() {
        final StructuredDataContainer copy = new StructuredDataContainer(new Reference2ObjectOpenHashMap<StructuredDataKey<?>, StructuredData<?>>(this.data));
        copy.lookup = this.lookup;
        return copy;
    }
    
    private int serializerId(final StructuredDataKey<?> key) {
        final int id = this.mappedNames ? this.lookup.mappedId(key.identifier()) : this.lookup.id(key.identifier());
        if (id == -1) {
            Via.getPlatform().getLogger().severe("Could not find item data serializer for type " + key);
        }
        return id;
    }
    
    public Map<StructuredDataKey<?>, StructuredData<?>> data() {
        return this.data;
    }
    
    @Override
    public String toString() {
        return "StructuredDataContainer{data=" + this.data + ", lookup=" + this.lookup + ", mappedNames=" + this.mappedNames;
    }
}
