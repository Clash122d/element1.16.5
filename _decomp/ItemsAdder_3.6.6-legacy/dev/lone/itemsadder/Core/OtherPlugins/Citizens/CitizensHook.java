// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Citizens;

import ia.m.R;
import dev.lone.itemsadder.Main;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.ArrayList;
import java.util.List;
import ia.m.ag;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.npc.NPC$Metadata;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.apache.commons.lang.reflect.MethodUtils;
import net.citizensnpcs.api.util.DataKey;
import ia.m.iV;
import net.citizensnpcs.Citizens;
import net.citizensnpcs.api.npc.SimpleNPCDataStore;
import net.citizensnpcs.api.util.Storage;
import com.google.common.collect.Iterables;
import java.util.Iterator;
import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.api.npc.NPC;
import ia.m.ru;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.trait.TraitInfo;

public class CitizensHook
{
    private static TraitInfo trait;
    private static boolean isReload;
    
    public static boolean isRegistered() {
        return CitizensHook.trait != null;
    }
    
    public static void register() {
        CitizensHook.trait = TraitInfo.create((Class)CustomEntityTrait.class).withName("customentity");
        CitizensAPI.getTraitFactory().registerTrait(CitizensHook.trait);
        ru.dT("Registered Citizens NPC Trait: " + CitizensHook.trait.getTraitName());
    }
    
    public static void unregister() {
        if (CitizensHook.trait != null) {
            try {
                CitizensAPI.getTraitFactory().deregisterTrait(CitizensHook.trait);
                CitizensHook.trait = null;
                for (NPC npc : CitizensAPI.getNPCRegistry()) {
                    final Iterator iterator2 = npc.getTraits().iterator();
                    while (iterator2.hasNext()) {
                        if (((Trait)iterator2.next()).getName().equals("customentity")) {
                            npc.data().set("has_customentity", (Object)true);
                            npc.despawn(DespawnReason.RELOAD);
                            ru.dT("Despawned Citizens NPC " + npc.getId() + " on ItemsAdder unload.");
                            break;
                        }
                    }
                }
            }
            catch (final Throwable t) {
                ru.a("Failed to unregister CustomEntity trait for Citizens . Try to update to the latest version.", t);
            }
        }
    }
    
    public static void reload() {
        if (Iterables.size((Iterable)CitizensAPI.getNPCRegistry()) == 0) {
            return;
        }
        ru.dT("Reloading ItemsAdder Custom Entities Citizens NPCs...");
        int n = 0;
        if (CitizensHook.isReload) {
            saveAll();
        }
        try {
            final Iterable integerSubKeys = iV.a(SimpleNPCDataStore.class, "root", iV.a(Citizens.class, "saves", CitizensAPI.getPlugin())).getKey("npc").getIntegerSubKeys();
            for (NPC npc : CitizensAPI.getNPCRegistry()) {
                if (CitizensHook.isReload) {
                    final Iterator iterator2 = npc.getTraits().iterator();
                    while (iterator2.hasNext()) {
                        if (((Trait)iterator2.next()).getName().equals("customentity")) {
                            respawn(npc);
                            break;
                        }
                    }
                }
                else {
                    if (!npc.data().has("has_customentity")) {
                        continue;
                    }
                    npc.data().remove("has_customentity");
                    npc.despawn(DespawnReason.RELOAD);
                    try {
                        for (final DataKey dataKey : integerSubKeys) {
                            if (Integer.parseInt(dataKey.name()) != npc.getId()) {
                                continue;
                            }
                            if (!dataKey.keyExists("name")) {
                                throw new RuntimeException("Cound not find a name for NPC: " + npc.getId());
                            }
                            if (!dataKey.getString("traitnames").contains("customentity")) {
                                continue;
                            }
                            npc.load(dataKey);
                        }
                        ru.dT("Spawned Citizens NPC " + npc.getId() + " after ItemsAdder resources load.");
                        ++n;
                    }
                    catch (final Throwable t) {
                        ru.a("Failed to respawn Custom Entities Citizens NPC: " + npc, t);
                    }
                }
            }
        }
        catch (final Throwable t2) {
            ru.a("Failed to respawn Custom Entities Citizens NPCs", t2);
        }
        finally {
            ru.dT("Reloaded " + n + " ItemsAdder Custom Entities Citizens NPCs.");
        }
        CitizensHook.isReload = true;
    }
    
    public static void saveAll() {
        saveAll(false);
    }
    
    public static void saveAll(final boolean b) {
        try {
            ru.dT("Saving Citizens NPCs");
            try {
                ((Citizens)CitizensAPI.getPlugin()).storeNPCs(b);
            }
            catch (final NoSuchMethodError noSuchMethodError) {
                MethodUtils.getAccessibleMethod((Class)Citizens.class, "storeNPCs", (Class)Boolean.TYPE).invoke(CitizensAPI.getPlugin(), false);
            }
        }
        catch (final Throwable t) {
            ru.a("Failed to save Citizens NPCs. Try to update to the latest version.", t);
        }
    }
    
    public static boolean isNPC(final LivingEntity livingEntity) {
        return livingEntity != null && CitizensAPI.getNPCRegistry().isNPC((Entity)livingEntity);
    }
    
    public static void spawn(final NPC npc) {
        if (!npc.isSpawned()) {
            npc.spawn(npc.getStoredLocation());
        }
    }
    
    public static void respawn(final NPC npc) {
        if (npc.isSpawned()) {
            npc.despawn();
            npc.spawn(npc.getStoredLocation());
        }
    }
    
    public static boolean isNameplateVisible(final NPC npc) {
        return (boolean)npc.data().get(NPC$Metadata.NAMEPLATE_VISIBLE, (Object)true);
    }
    
    public static NPC getSelected(final CommandSender commandSender) {
        return CitizensAPI.getDefaultNPCSelector().getSelected(commandSender);
    }
    
    public static ag getSelectedNpcEntityRenderer(final CommandSender commandSender) {
        final NPC selected = CitizensAPI.getDefaultNPCSelector().getSelected(commandSender);
        if (selected == null) {
            return null;
        }
        final CustomEntityTrait customEntityTrait = (CustomEntityTrait)selected.getTraitNullable((Class)CustomEntityTrait.class);
        if (customEntityTrait == null) {
            return null;
        }
        return customEntityTrait.getRenderer();
    }
    
    public static List<String> getNpcsIds() {
        final ArrayList list = new ArrayList();
        final Iterator iterator = CitizensAPI.getNPCRegistry().iterator();
        while (iterator.hasNext()) {
            list.add(Integer.toString(((NPC)iterator.next()).getId()));
        }
        return list;
    }
    
    public static void hookIfNeeded(Plugin plugin) {
        try {
            if (plugin == null) {
                plugin = Bukkit.getPluginManager().getPlugin("Citizens");
            }
            if (plugin == null) {
                return;
            }
            if (plugin.getName().equals("Citizens")) {
                Main.Ar = true;
                if (R.di && !isRegistered()) {
                    register();
                }
            }
        }
        catch (final Throwable t) {
            ru.a("Failed to hook into Citizens. Please update make sure you're running a compatible version.", t);
        }
    }
    
    public static void hookIfNeeded() {
        hookIfNeeded(null);
    }
    
    static {
        CitizensHook.isReload = false;
    }
}
