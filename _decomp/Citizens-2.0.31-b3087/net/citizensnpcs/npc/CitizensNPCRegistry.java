// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import java.util.List;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.npc.ai.NPCHolder;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.CitizensAPI;
import java.util.Iterator;
import org.bukkit.event.Listener;
import org.bukkit.event.HandlerList;
import net.citizensnpcs.api.event.DespawnReason;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.trait.MountTrait;
import net.citizensnpcs.trait.LookClose;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.ArmorStandTrait;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCCreateEvent;
import org.bukkit.Bukkit;
import com.google.common.base.Preconditions;
import net.citizensnpcs.api.event.SpawnReason;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import com.google.common.collect.Maps;
import java.util.UUID;
import java.util.Map;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.npc.NPC;
import clib.trove.map.hash.TIntObjectHashMap;
import net.citizensnpcs.api.npc.NPCRegistry;

public class CitizensNPCRegistry implements NPCRegistry
{
    private final String name;
    private final TIntObjectHashMap<NPC> npcs;
    private final NPCDataStore saves;
    private final Map<UUID, NPC> uniqueNPCs;
    
    public CitizensNPCRegistry(final NPCDataStore store) {
        this(store, "");
    }
    
    public CitizensNPCRegistry(final NPCDataStore store, final String registryName) {
        this.npcs = (TIntObjectHashMap<NPC>)new TIntObjectHashMap();
        this.uniqueNPCs = Maps.newHashMap();
        this.saves = store;
        this.name = registryName;
    }
    
    private CitizensNPC create(final EntityType type, final UUID uuid, final int id, final String name) {
        return new CitizensNPC(uuid, id, name, EntityControllers.createForType(type), this);
    }
    
    @Override
    public NPC createNPC(final EntityType type, final String name) {
        return this.createNPC(type, UUID.randomUUID(), this.generateIntegerId(), name);
    }
    
    @Override
    public NPC createNPC(final EntityType type, final String name, final Location loc) {
        final NPC npc = this.createNPC(type, name);
        npc.spawn(loc, SpawnReason.PLUGIN);
        return npc;
    }
    
    @Override
    public NPC createNPC(final EntityType type, final UUID uuid, final int id, final String name) {
        Preconditions.checkNotNull((Object)name, (Object)"name cannot be null");
        Preconditions.checkNotNull((Object)type, (Object)"type cannot be null");
        final CitizensNPC npc = this.create(type, uuid, id, name);
        if (npc == null) {
            throw new IllegalStateException("Could not create NPC.");
        }
        this.npcs.put(id, (Object)npc);
        this.uniqueNPCs.put(npc.getUniqueId(), npc);
        Bukkit.getPluginManager().callEvent((Event)new NPCCreateEvent(npc));
        if (type == EntityType.ARMOR_STAND && !npc.hasTrait(ArmorStandTrait.class)) {
            npc.addTrait(ArmorStandTrait.class);
        }
        if (Settings.Setting.DEFAULT_LOOK_CLOSE.asBoolean()) {
            npc.addTrait(LookClose.class);
        }
        npc.addTrait(MountTrait.class);
        return npc;
    }
    
    @Override
    public NPC createNPCUsingItem(final EntityType type, final String name, final ItemStack item) {
        final NPC npc = this.createNPC(type, name);
        if (type == EntityType.DROPPED_ITEM || type == EntityType.FALLING_BLOCK || type == EntityType.ITEM_FRAME || type.name().equals("GLOW_ITEM_FRAME") || type.name().equals("ITEM_DISPLAY")) {
            npc.data().set(NPC.Metadata.ITEM_AMOUNT, item.getAmount());
            npc.data().set(NPC.Metadata.ITEM_ID, item.getType().name());
            npc.data().set(NPC.Metadata.ITEM_DATA, item.getData().getData());
            npc.setItemProvider(() -> item);
            return npc;
        }
        throw new UnsupportedOperationException("Not an item entity type");
    }
    
    @Override
    public void deregister(final NPC npc) {
        npc.despawn(DespawnReason.REMOVAL);
        this.npcs.remove(npc.getId());
        this.uniqueNPCs.remove(npc.getUniqueId());
        if (this.saves != null) {
            this.saves.clearData(npc);
        }
    }
    
    @Override
    public void deregisterAll() {
        final Iterator<NPC> itr = this.iterator();
        while (itr.hasNext()) {
            final NPC npc = itr.next();
            npc.despawn(DespawnReason.REMOVAL);
            for (final Trait t : npc.getTraits()) {
                HandlerList.unregisterAll((Listener)t);
                t.onRemove();
            }
            itr.remove();
            if (this.saves != null) {
                this.saves.clearData(npc);
            }
        }
    }
    
    @Override
    public void despawnNPCs(final DespawnReason reason) {
        final Iterator<NPC> itr = this.iterator();
        while (itr.hasNext()) {
            final NPC npc = itr.next();
            try {
                npc.despawn(reason);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            itr.remove();
        }
    }
    
    private int generateIntegerId() {
        return this.saves.createUniqueNPCId(this);
    }
    
    @Override
    public NPC getById(final int id) {
        if (id < 0) {
            throw new IllegalArgumentException("invalid id");
        }
        return (NPC)this.npcs.get(id);
    }
    
    @Override
    public NPC getByUniqueId(UUID uuid) {
        if (uuid.version() == 2) {
            long msb = uuid.getMostSignificantBits();
            msb &= 0xFFFFFFFFFFFFDFFFL;
            msb |= 0x4000L;
            uuid = new UUID(msb, uuid.getLeastSignificantBits());
        }
        return this.uniqueNPCs.get(uuid);
    }
    
    @Override
    public NPC getByUniqueIdGlobal(UUID uuid) {
        if (uuid.version() == 2) {
            long msb = uuid.getMostSignificantBits();
            msb &= 0xFFFFFFFFFFFFDFFFL;
            msb |= 0x4000L;
            uuid = new UUID(msb, uuid.getLeastSignificantBits());
        }
        final NPC npc = this.getByUniqueId(uuid);
        if (npc != null) {
            return npc;
        }
        for (final NPCRegistry registry : CitizensAPI.getNPCRegistries()) {
            if (registry == this) {
                continue;
            }
            final NPC other = registry.getByUniqueId(uuid);
            if (other != null) {
                return other;
            }
        }
        return null;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public NPC getNPC(final Entity entity) {
        if (entity == null) {
            return null;
        }
        if (entity instanceof NPCHolder) {
            return ((NPCHolder)entity).getNPC();
        }
        return NMS.getNPC(entity);
    }
    
    @Override
    public boolean isNPC(final Entity entity) {
        return this.getNPC(entity) != null;
    }
    
    @Override
    public Iterator<NPC> iterator() {
        return new Iterator<NPC>() {
            Iterator<NPC> itr = CitizensNPCRegistry.this.npcs.valueCollection().iterator();
            UUID lastUUID;
            
            @Override
            public boolean hasNext() {
                return this.itr.hasNext();
            }
            
            @Override
            public NPC next() {
                final NPC npc = this.itr.next();
                if (npc != null && npc.getUniqueId() != null) {
                    this.lastUUID = npc.getUniqueId();
                }
                return npc;
            }
            
            @Override
            public void remove() {
                this.itr.remove();
                if (this.lastUUID != null) {
                    CitizensNPCRegistry.this.uniqueNPCs.remove(this.lastUUID);
                    this.lastUUID = null;
                }
            }
        };
    }
    
    @Override
    public void saveToStore() {
        this.saves.storeAll(this);
        this.saves.saveToDiskImmediate();
    }
    
    @Override
    public Iterable<NPC> sorted() {
        final List<NPC> vals = new ArrayList<NPC>(this.npcs.valueCollection());
        Collections.sort(vals, (a, b) -> Integer.compare(a.getId(), b.getId()));
        return vals;
    }
}
