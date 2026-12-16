// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.entity.EntityType;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.world.ChunkUnloadEvent;
import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.npcs.NPCsEntity;
import org.bukkit.Location;
import it.emmerrei.mycommand.npcs.NPCsSpawn;
import java.util.ArrayList;
import org.bukkit.event.world.ChunkLoadEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.CreatureSpawnEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class NPCsListener implements Listener
{
    Main plugin;
    static Logger log;
    public static boolean bypassWG;
    
    static {
        NPCsListener.log = Logger.getLogger("Minecraft");
        NPCsListener.bypassWG = false;
    }
    
    public NPCsListener(final Main plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onSpawn(final CreatureSpawnEvent e) {
        if (NPCsListener.bypassWG) {
            e.setCancelled(false);
        }
    }
    
    @EventHandler
    public void onChunkLoad(final ChunkLoadEvent event) {
        final List<Integer> toremove = new ArrayList<Integer>();
        for (final int npcid : NPCsSpawn.UnloadedEntities.keySet()) {
            if (NPCsSpawn.UnloadedEntities.get(npcid).getChunk() == event.getChunk()) {
                int entid = 0;
                for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                    if (npc.getID() == npcid) {
                        entid = npc.getEntity().getEntityId();
                        NPCsSpawn.SpawnNew(NPCsSpawn.UnloadedEntities.get(npcid), entid, npcid);
                        toremove.add(npcid);
                        break;
                    }
                }
            }
        }
        for (final int id : toremove) {
            NPCsSpawn.UnloadedEntities.remove(id);
        }
    }
    
    @EventHandler
    public void onChunkUnload(final ChunkUnloadEvent event) {
        Entity[] entities;
        for (int length = (entities = event.getChunk().getEntities()).length, i = 0; i < length; ++i) {
            final Entity ent = entities[i];
            for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                if (npc.getEntity().getEntityId() == ent.getEntityId()) {
                    NPCsSpawn.unloadEntity(npc);
                    event.getChunk().unload();
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityDamageByEntity(final EntityDamageByEntityEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (event.getDamager() instanceof Player && event.getEntity() instanceof Villager) {
            final Player player = (Player)event.getDamager();
            final Entity villagerentity = event.getEntity();
            for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                if (npc.getEntity().getEntityId() == villagerentity.getEntityId()) {
                    if (this.plugin.checkPermissions(player, "mycommand.interact.villager")) {
                        if (SignAndBlockCooldowns.inOnNPCsCooldown.contains(player)) {
                            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.NPCS_DELAY, SignAndBlockCooldowns.NPCS_SEC));
                            event.setCancelled(true);
                            return;
                        }
                        if (SignAndBlockCooldowns.NPCS_SEC != 0) {
                            SignAndBlockCooldowns.AddNPCsCooldown(player);
                        }
                        NPCsSpawn.ExecuteMobCommands(npc, player);
                    }
                    event.setCancelled(true);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.NORMAL)
    public void onEntityDeath(final EntityDeathEvent event) {
        if (event.getEntity() instanceof Villager) {
            for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                if (npc.getEntity().getEntityId() == event.getEntity().getEntityId()) {
                    final Location loc = event.getEntity().getLocation();
                    loc.setY(loc.getY() + 1.0);
                    NPCsSpawn.SpawnNew(loc, npc.getEntity().getEntityId(), npc.getID());
                }
            }
        }
    }
    
    @EventHandler
    public void onPlayerInteractEE(final PlayerInteractEntityEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (!Main.FIX_FOR_VERY_OLDS_VERSION && event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final Player player = event.getPlayer();
        if (event.getRightClicked().getType().equals((Object)EntityType.VILLAGER)) {
            for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                if (npc.getEntity().getEntityId() == event.getRightClicked().getEntityId()) {
                    if (this.plugin.checkPermissions(player, "mycommand.interact.villager")) {
                        if (SignAndBlockCooldowns.inOnNPCsCooldown.contains(player)) {
                            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.NPCS_DELAY, SignAndBlockCooldowns.NPCS_SEC));
                            event.setCancelled(true);
                            return;
                        }
                        if (SignAndBlockCooldowns.NPCS_SEC != 0) {
                            SignAndBlockCooldowns.AddNPCsCooldown(player);
                        }
                        NPCsSpawn.ExecuteMobCommands(npc, player);
                    }
                    event.setCancelled(true);
                    break;
                }
            }
        }
    }
}
