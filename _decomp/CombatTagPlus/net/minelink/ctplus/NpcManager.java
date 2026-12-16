// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.minelink.ctplus.event.NpcDespawnEvent;
import net.minelink.ctplus.event.NpcDespawnReason;
import org.bukkit.Location;
import org.bukkit.Effect;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.plugin.Plugin;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.entity.Entity;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.entity.Player;
import java.util.HashMap;
import net.minelink.ctplus.task.NpcDespawnTask;
import java.util.UUID;
import java.util.Map;
import org.bukkit.Sound;

public final class NpcManager
{
    private static final Sound EXPLODE_SOUND;
    private final CombatTagPlus plugin;
    private final Map<UUID, Npc> spawnedNpcs;
    private final Map<Npc, NpcDespawnTask> despawnTasks;
    
    NpcManager(final CombatTagPlus plugin) {
        this.spawnedNpcs = new HashMap<UUID, Npc>();
        this.despawnTasks = new HashMap<Npc, NpcDespawnTask>();
        this.plugin = plugin;
    }
    
    public Npc spawn(final Player player) {
        Npc npc = this.getSpawnedNpc(player.getUniqueId());
        if (npc != null) {
            return null;
        }
        npc = new Npc(this.plugin.getNpcPlayerHelper(), this.plugin.getNpcPlayerHelper().spawn(player));
        this.spawnedNpcs.put(player.getUniqueId(), npc);
        final Player entity = npc.getEntity();
        entity.setCanPickupItems(false);
        entity.setNoDamageTicks(0);
        entity.setHealthScale(player.getHealthScale());
        entity.setMaxHealth(player.getMaxHealth());
        entity.setHealth(player.getHealth());
        entity.setTotalExperience(player.getTotalExperience());
        entity.setFoodLevel(player.getFoodLevel());
        entity.setExhaustion(player.getExhaustion());
        entity.setSaturation(player.getSaturation());
        entity.setFireTicks(player.getFireTicks());
        entity.getInventory().setContents(player.getInventory().getContents());
        entity.getInventory().setArmorContents(player.getInventory().getArmorContents());
        entity.addPotionEffects(player.getActivePotionEffects());
        entity.teleport((Entity)player, PlayerTeleportEvent.TeleportCause.PLUGIN);
        this.plugin.getNpcPlayerHelper().updateEquipment(entity);
        entity.setMetadata("NPC", (MetadataValue)new FixedMetadataValue((Plugin)this.plugin, (Object)true));
        if (this.plugin.getSettings().playEffect()) {
            final Location l = entity.getLocation();
            l.getWorld().playEffect(l, Effect.MOBSPAWNER_FLAMES, 0, 64);
            l.getWorld().playSound(l, NpcManager.EXPLODE_SOUND, 0.9f, 0.0f);
        }
        final long despawnTime = System.currentTimeMillis() + this.plugin.getSettings().getNpcDespawnMillis();
        final NpcDespawnTask despawnTask = new NpcDespawnTask(this.plugin, npc, despawnTime);
        despawnTask.start();
        this.despawnTasks.put(npc, despawnTask);
        return npc;
    }
    
    public void despawn(final Npc npc) {
        this.despawn(npc, NpcDespawnReason.DESPAWN);
    }
    
    public void despawn(final Npc npc, final NpcDespawnReason reason) {
        final Npc other = this.getSpawnedNpc(npc.getIdentity().getId());
        if (other == null || other != npc) {
            return;
        }
        final NpcDespawnEvent event = new NpcDespawnEvent(npc, reason);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (this.hasDespawnTask(npc)) {
            final NpcDespawnTask despawnTask = this.getDespawnTask(npc);
            despawnTask.stop();
            this.despawnTasks.remove(npc);
        }
        this.plugin.getNpcPlayerHelper().despawn(npc.getEntity());
        this.spawnedNpcs.remove(npc.getIdentity().getId());
        npc.getEntity().removeMetadata("NPC", (Plugin)this.plugin);
    }
    
    public Npc getSpawnedNpc(final UUID playerId) {
        return this.spawnedNpcs.get(playerId);
    }
    
    public boolean npcExists(final UUID playerId) {
        return this.spawnedNpcs.containsKey(playerId);
    }
    
    public NpcDespawnTask getDespawnTask(final Npc npc) {
        return this.despawnTasks.get(npc);
    }
    
    public boolean hasDespawnTask(final Npc npc) {
        return this.despawnTasks.containsKey(npc);
    }
    
    static {
        Sound sound;
        try {
            sound = Sound.valueOf("ENTITY_GENERIC_EXPLODE");
        }
        catch (final IllegalArgumentException e) {
            try {
                sound = Sound.valueOf("EXPLODE");
            }
            catch (final IllegalArgumentException e2) {
                throw new AssertionError((Object)"Unable to find explosion sound");
            }
        }
        EXPLODE_SOUND = sound;
    }
}
