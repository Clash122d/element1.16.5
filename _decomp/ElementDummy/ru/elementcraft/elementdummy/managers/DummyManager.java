// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.managers;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import lombok.Generated;
import java.util.HashMap;
import net.citizensnpcs.trait.Gravity;
import ru.elementcraft.elementdummy.exceptions.NpcException;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.npc.NPC;
import java.util.Iterator;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.LivingEntity;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementdummy.repository.entity.SerializedLocation;
import ru.elementcraft.elementdummy.repository.entity.DummyEntity;
import org.bukkit.Bukkit;
import java.util.logging.Level;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.npc.CitizensNPCRegistry;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import org.bukkit.scheduler.BukkitTask;
import java.util.UUID;
import ru.elementcraft.elementdummy.WrappedNPC;
import org.bukkit.Location;
import java.util.Map;
import net.citizensnpcs.api.npc.NPCRegistry;
import ru.elementcraft.elementdummy.repository.DummyRepository;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class DummyManager
{
    private static final LegacyComponentSerializer COMPONENT_SERIALIZER;
    private static final Gson GSON;
    private final Plugin plugin;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final DummyRepository dummyRepository;
    private NPCRegistry npcRegistry;
    private final Map<Location, WrappedNPC> npcsByLocation;
    private final Map<UUID, WrappedNPC> npcsByUUID;
    private BukkitTask bukkitTask;
    
    public void load() {
        if (this.npcRegistry == null) {
            this.npcRegistry = (NPCRegistry)new CitizensNPCRegistry((NPCDataStore)new MemoryNPCDataStore(), "element_dummy_" + String.valueOf(UUID.randomUUID()));
        }
        final List<DummyEntity> dummyEntityList = this.dummyRepository.getDummyEntities();
        this.plugin.getLogger().log(Level.INFO, "Found " + dummyEntityList.size() + " dummy entities!");
        Bukkit.getScheduler().runTask(this.plugin, () -> {
            int loadedCount = 0;
            dummyEntityList.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final DummyEntity dummyEntity = iterator.next();
                try {
                    final SerializedLocation serializedLocation = (SerializedLocation)DummyManager.GSON.fromJson(dummyEntity.getLocation(), (Class)SerializedLocation.class);
                    final Location location = new Location(Bukkit.getWorld(serializedLocation.getWorld()), serializedLocation.getX(), serializedLocation.getY(), serializedLocation.getZ());
                    this.createAndAddDummy(location, dummyEntity.getCustomName());
                    ++loadedCount;
                }
                catch (final Exception e) {
                    this.plugin.getLogger().log(Level.SEVERE, "Failed to parse dummy entity", e);
                    ForkJoinPool.commonPool().execute(() -> this.dummyRepository.delete(dummyEntity));
                }
            }
            this.plugin.getLogger().log(Level.INFO, "Successfully loaded " + loadedCount + " dummy entities!");
            return;
        });
        if (this.bukkitTask == null) {
            this.bukkitTask = new BukkitRunnable() {
                public void run() {
                    for (final WrappedNPC wrappedNPC : DummyManager.this.npcsByLocation.values()) {
                        final NPC npc = wrappedNPC.getNpc();
                        if (!npc.isSpawned()) {
                            continue;
                        }
                        final Entity entity = npc.getEntity();
                        if (entity == null) {
                            continue;
                        }
                        if (!entity.isValid()) {
                            continue;
                        }
                        wrappedNPC.onUpdate(((Configuration)DummyManager.this.configurationProvider.get()).getMaxDpsHoloTime());
                        if (!entity.getLocation().equals((Object)wrappedNPC.getLocation())) {
                            wrappedNPC.teleport();
                        }
                        if (!(entity instanceof LivingEntity)) {
                            continue;
                        }
                        final LivingEntity livingEntity = (LivingEntity)entity;
                        final double maxHealth = livingEntity.getAttribute(Attribute.GENERIC_MAX_HEALTH).getValue();
                        if (livingEntity.getHealth() >= maxHealth) {
                            continue;
                        }
                        livingEntity.setHealth(maxHealth);
                    }
                }
            }.runTaskTimer(this.plugin, 10L, 10L);
        }
    }
    
    public void unload() {
        for (final WrappedNPC wrappedNPC : this.npcsByUUID.values()) {
            wrappedNPC.destroy();
        }
        if (this.npcRegistry != null) {
            this.npcRegistry.deregisterAll();
            this.npcRegistry = null;
        }
        this.npcsByLocation.clear();
        this.npcsByUUID.clear();
        if (this.bukkitTask != null) {
            this.bukkitTask.cancel();
            this.bukkitTask = null;
        }
    }
    
    public WrappedNPC getNPCByUUID(final UUID uuid) {
        return this.npcsByUUID.get(uuid);
    }
    
    public WrappedNPC getNPCByLocation(final Location location) {
        return this.npcsByLocation.get(location);
    }
    
    public void deleteDummy(final WrappedNPC wrappedNPC) {
        this.npcsByLocation.remove(wrappedNPC.getLocation());
        this.npcsByUUID.remove(wrappedNPC.getUuid());
        wrappedNPC.destroy();
        final DummyEntity dummyEntity = DummyEntity.fromLocation(wrappedNPC.getLocation(), null);
        ForkJoinPool.commonPool().execute(() -> this.dummyRepository.delete(dummyEntity));
    }
    
    public void createDummy(final Location location, final String customName) {
        final WrappedNPC wrappedNPC = this.createAndAddDummy(location, customName);
        final DummyEntity dummyEntity = DummyEntity.fromLocation(wrappedNPC.getLocation(), customName);
        ForkJoinPool.commonPool().execute(() -> this.dummyRepository.save(dummyEntity));
    }
    
    public ItemStack createDummyItemWithName(final String customName) {
        final ItemBuilder itemBuilder = ((Configuration)this.configurationProvider.get()).getItem().toBuilder();
        if (!customName.equals(DummyManager.COMPONENT_SERIALIZER.serialize(((Configuration)this.configurationProvider.get()).getNpcName().asComponent()))) {
            itemBuilder.setDisplayName((ComponentLike)Component.text(customName));
        }
        itemBuilder.setNbtModifier(readWriteItemNBT -> {
            readWriteItemNBT.getOrCreateCompound("element-dummy").setString("id", UUID.randomUUID().toString());
            return null;
        });
        return itemBuilder.build();
    }
    
    public ItemStack createDummyItem() {
        final ItemBuilder itemBuilder = ((Configuration)this.configurationProvider.get()).getItem().toBuilder();
        itemBuilder.setNbtModifier(readWriteItemNBT -> {
            readWriteItemNBT.getOrCreateCompound("element-dummy").setString("id", UUID.randomUUID().toString());
            return null;
        });
        return itemBuilder.build();
    }
    
    public boolean isDummyItem(final ItemStack itemStack) {
        return itemStack.getType() != Material.AIR && itemStack.getAmount() != 0 && (boolean)NBT.get(itemStack, readableItemNBT -> {
            final ReadableNBT readableNBT = readableItemNBT.getCompound("element-dummy");
            if (readableNBT == null) {
                return false;
            }
            else {
                final String value = readableNBT.getString("id");
                return value != null && !value.isEmpty();
            }
        });
    }
    
    private WrappedNPC createAndAddDummy(final Location location, final String customName) {
        if (this.npcRegistry == null) {
            throw new NpcException("NPC registry is not initialized!");
        }
        final Location locationClone = location.clone().toCenterLocation();
        locationClone.setY(location.getY());
        if (this.npcsByLocation.get(locationClone) != null) {
            throw new NpcException("NPC already exists on location " + String.valueOf(locationClone));
        }
        final Configuration config = (Configuration)this.configurationProvider.get();
        String dummyName = DummyManager.COMPONENT_SERIALIZER.serialize(config.getNpcName().asComponent());
        if (customName != null && !customName.isEmpty()) {
            dummyName = customName;
        }
        final NPC npc = this.npcRegistry.createNPC(config.getEntityType(), dummyName);
        npc.setFlyable(true);
        npc.setUseMinecraftAI(false);
        npc.setProtected(false);
        npc.data().set(NPC.Metadata.COLLIDABLE, (Object)false);
        npc.data().set(NPC.Metadata.FLYABLE, (Object)false);
        npc.data().set(NPC.Metadata.FLUID_PUSHABLE, (Object)false);
        npc.data().set(NPC.Metadata.SILENT, (Object)true);
        npc.data().set(NPC.Metadata.DROPS_ITEMS, (Object)false);
        npc.data().set(NPC.Metadata.SPAWN_NODAMAGE_TICKS, (Object)0);
        npc.data().set(NPC.Metadata.PICKUP_ITEMS, (Object)false);
        npc.data().set(NPC.Metadata.TARGETABLE, (Object)false);
        npc.data().set(NPC.Metadata.DAMAGE_OTHERS, (Object)false);
        ((Gravity)npc.getOrAddTrait((Class)Gravity.class)).gravitate(true);
        final boolean spawned = npc.spawn(locationClone);
        if (!spawned) {
            throw new NpcException("Failed to spawn NPC on location " + String.valueOf(locationClone));
        }
        final UUID uuid = npc.getUniqueId();
        final WrappedNPC wrappedNPC = new WrappedNPC(uuid, locationClone, npc);
        this.npcsByLocation.put(locationClone, wrappedNPC);
        this.npcsByUUID.put(uuid, wrappedNPC);
        return wrappedNPC;
    }
    
    @Generated
    public DummyManager(final Plugin plugin, final ConfigurationProvider<Configuration> configurationProvider, final DummyRepository dummyRepository) {
        this.npcRegistry = null;
        this.npcsByLocation = new HashMap<Location, WrappedNPC>();
        this.npcsByUUID = new HashMap<UUID, WrappedNPC>();
        this.bukkitTask = null;
        this.plugin = plugin;
        this.configurationProvider = configurationProvider;
        this.dummyRepository = dummyRepository;
    }
    
    @Generated
    public static LegacyComponentSerializer getCOMPONENT_SERIALIZER() {
        return DummyManager.COMPONENT_SERIALIZER;
    }
    
    static {
        COMPONENT_SERIALIZER = LegacyComponentSerializer.legacySection();
        GSON = new Gson();
    }
}
