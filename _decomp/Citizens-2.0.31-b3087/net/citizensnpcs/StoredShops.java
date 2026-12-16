// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import net.citizensnpcs.api.persistence.PersistenceLoader;
import java.util.function.Function;
import net.citizensnpcs.api.util.Messaging;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.util.YamlStorage;
import net.citizensnpcs.api.util.Storage;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.trait.ShopTrait;
import java.util.Map;

public class StoredShops
{
    @Persist(value = "global", reify = true)
    public Map<String, ShopTrait.NPCShop> globalShops;
    @Persist(value = "npc", reify = true)
    public Map<String, ShopTrait.NPCShop> npcShops;
    private final Storage storage;
    
    public StoredShops(final YamlStorage storage) {
        this.globalShops = Maps.newHashMap();
        this.npcShops = Maps.newHashMap();
        this.storage = storage;
    }
    
    public void deleteShop(final ShopTrait.NPCShop shop) {
        if (Messaging.isDebugging()) {
            Messaging.debug("Deleting shop", shop.getName());
        }
        if (this.npcShops.values().contains(shop)) {
            this.npcShops.values().remove(shop);
        }
        else {
            this.globalShops.values().remove(shop);
        }
    }
    
    public ShopTrait.NPCShop getGlobalShop(final String name) {
        return this.globalShops.computeIfAbsent(name, ShopTrait.NPCShop::new);
    }
    
    public ShopTrait.NPCShop getShop(final String name) {
        if (this.npcShops.containsKey(name)) {
            return this.npcShops.get(name);
        }
        return this.getGlobalShop(name);
    }
    
    public void load() {
        Messaging.debug("Loading shops...", this.globalShops.size(), this.npcShops.size());
        PersistenceLoader.load(this, this.storage.getKey(""));
    }
    
    public boolean loadFromDisk() {
        Messaging.debug("Loading shops from disk...");
        return this.storage.load();
    }
    
    public void saveToDisk() {
        Messaging.debug("Saving shops to disk...");
        this.storage.save();
    }
    
    public void storeShops() {
        Messaging.debug("Saving shops...", this.globalShops.size(), this.npcShops.size());
        PersistenceLoader.save(this, this.storage.getKey(""));
    }
}
