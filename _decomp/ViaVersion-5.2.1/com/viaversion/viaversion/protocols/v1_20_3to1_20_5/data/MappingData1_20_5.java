// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import com.viaversion.viaversion.libs.fastutil.objects.ObjectSet;
import java.util.Iterator;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.api.data.MappingDataLoader;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectOpenHashMap;
import com.viaversion.viaversion.util.KeyMappings;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap;
import com.viaversion.viaversion.api.data.MappingDataBase;

public class MappingData1_20_5 extends MappingDataBase
{
    private final Object2ObjectMap<String, CompoundTag> damageTypes;
    private KeyMappings blocks;
    private KeyMappings sounds;
    
    public MappingData1_20_5() {
        super("1.20.3", "1.20.5");
        this.damageTypes = new Object2ObjectOpenHashMap<String, CompoundTag>();
    }
    
    @Override
    protected void loadExtras(final CompoundTag data) {
        super.loadExtras(data);
        final CompoundTag extraMappings = MappingDataLoader.INSTANCE.loadNBT("extra-identifiers-1.20.3.nbt");
        this.blocks = new KeyMappings(extraMappings.getListTag("blocks", StringTag.class));
        this.sounds = new KeyMappings(extraMappings.getListTag("sounds", StringTag.class));
        final CompoundTag damageTypes = MappingDataLoader.INSTANCE.loadNBT("damage-types-1.20.3.nbt");
        for (final String key : damageTypes.keySet()) {
            this.damageTypes.put(key, damageTypes.getCompoundTag(key));
        }
    }
    
    public int blockId(final String name) {
        return this.blocks.keyToId(name);
    }
    
    public String blockName(final int id) {
        return this.blocks.idToKey(id);
    }
    
    public int soundId(final String name) {
        return this.sounds.keyToId(name);
    }
    
    public String soundName(final int id) {
        return this.sounds.idToKey(id);
    }
    
    public CompoundTag damageType(final String key) {
        return this.damageTypes.get(key).copy();
    }
    
    public ObjectSet<String> damageKeys() {
        return this.damageTypes.keySet();
    }
}
