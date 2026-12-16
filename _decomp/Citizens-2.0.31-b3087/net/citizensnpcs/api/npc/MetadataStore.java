// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import net.citizensnpcs.api.util.DataKey;

public interface MetadataStore
{
    MetadataStore clone();
    
    default <T> T get(final NPC.Metadata key) {
        return this.get(key.getKey());
    }
    
    default <T> T get(final NPC.Metadata key, final T def) {
        return this.get(key.getKey(), def);
    }
    
     <T> T get(final String p0);
    
     <T> T get(final String p0, final T p1);
    
    default boolean has(final NPC.Metadata key) {
        return this.has(key.getKey());
    }
    
    boolean has(final String p0);
    
    void loadFrom(final DataKey p0);
    
    default void remove(final NPC.Metadata distance) {
        this.remove(distance.getKey());
    }
    
    void remove(final String p0);
    
    void saveTo(final DataKey p0);
    
    default void set(final NPC.Metadata key, final Object data) {
        this.set(key.getKey(), data);
    }
    
    void set(final String p0, final Object p1);
    
    default void setPersistent(final NPC.Metadata key, final Object data) {
        this.setPersistent(key.getKey(), data);
    }
    
    void setPersistent(final String p0, final Object p1);
    
    int size();
}
