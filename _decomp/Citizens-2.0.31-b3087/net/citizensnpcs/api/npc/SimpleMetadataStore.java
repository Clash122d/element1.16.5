// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import java.util.Iterator;
import net.citizensnpcs.api.util.DataKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.util.Map;

public class SimpleMetadataStore implements MetadataStore
{
    private final Map<String, MetadataObject> metadata;
    private final Map<NPC.Metadata, MetadataObject> npcMetadata;
    
    public SimpleMetadataStore() {
        this.metadata = Maps.newHashMap();
        this.npcMetadata = Maps.newEnumMap((Class)NPC.Metadata.class);
    }
    
    private void checkPrimitive(final Object data) {
        Preconditions.checkNotNull(data, (Object)"data cannot be null");
        final boolean isPrimitive = data instanceof String || data instanceof Boolean || data instanceof Number;
        if (!isPrimitive) {
            throw new IllegalArgumentException("data is not primitive");
        }
    }
    
    @Override
    public MetadataStore clone() {
        final SimpleMetadataStore copy = new SimpleMetadataStore();
        copy.metadata.putAll(this.metadata);
        return copy;
    }
    
    @Override
    public <T> T get(final NPC.Metadata key) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        final MetadataObject normal = this.npcMetadata.get(key);
        return (T)((normal == null) ? null : normal.value);
    }
    
    @Override
    public <T> T get(final NPC.Metadata key, final T def) {
        final T t = this.get(key);
        return (t == null) ? def : t;
    }
    
    @Override
    public <T> T get(final String key) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        final MetadataObject normal = this.metadata.get(key);
        return (T)((normal == null) ? null : normal.value);
    }
    
    @Override
    public <T> T get(final String key, final T def) {
        final T t = this.get(key);
        if (t == null) {
            return def;
        }
        return t;
    }
    
    @Override
    public boolean has(final NPC.Metadata key) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        return this.npcMetadata.containsKey(key);
    }
    
    @Override
    public boolean has(final String key) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        return this.metadata.containsKey(key);
    }
    
    @Override
    public void loadFrom(final DataKey key) {
        this.metadata.entrySet().removeIf(e -> e.getValue().persistent);
        this.npcMetadata.entrySet().removeIf(e -> e.getValue().persistent);
        for (final DataKey sub : key.getSubKeys()) {
            final NPC.Metadata meta = NPC.Metadata.byKey(sub.name());
            if (meta != null) {
                this.setPersistent(meta, sub.getRaw(""));
            }
            else {
                this.setPersistent(sub.name(), sub.getRaw(""));
            }
        }
    }
    
    @Override
    public void remove(final NPC.Metadata key) {
        this.npcMetadata.remove(key);
    }
    
    @Override
    public void remove(final String key) {
        this.metadata.remove(key);
    }
    
    @Override
    public void saveTo(final DataKey key) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        for (final Map.Entry<String, MetadataObject> entry : this.metadata.entrySet()) {
            if (entry.getValue().persistent) {
                key.setRaw(entry.getKey(), entry.getValue().value);
            }
        }
        for (final Map.Entry<NPC.Metadata, MetadataObject> entry2 : this.npcMetadata.entrySet()) {
            if (entry2.getValue().persistent) {
                key.setRaw(entry2.getKey().getKey(), entry2.getValue().value);
            }
        }
    }
    
    @Override
    public void set(final NPC.Metadata key, final Object data) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        if (data == null) {
            this.remove(key);
        }
        else {
            this.npcMetadata.put(key, new MetadataObject(data, false));
        }
    }
    
    @Override
    public void set(final String key, final Object data) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        if (data == null) {
            this.remove(key);
        }
        else {
            this.metadata.put(key, new MetadataObject(data, false));
        }
    }
    
    @Override
    public void setPersistent(final NPC.Metadata key, final Object data) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        if (data == null) {
            this.remove(key);
        }
        else {
            this.checkPrimitive(data);
            this.npcMetadata.put(key, new MetadataObject(data, true));
        }
    }
    
    @Override
    public void setPersistent(final String key, final Object data) {
        Preconditions.checkNotNull((Object)key, (Object)"key cannot be null");
        if (data == null) {
            this.remove(key);
        }
        else {
            this.checkPrimitive(data);
            this.metadata.put(key, new MetadataObject(data, true));
        }
    }
    
    @Override
    public int size() {
        return this.metadata.size() + this.npcMetadata.size();
    }
    
    private static class MetadataObject
    {
        final boolean persistent;
        final Object value;
        
        public MetadataObject(final Object raw, final boolean persistent) {
            this.value = raw;
            this.persistent = persistent;
        }
    }
}
