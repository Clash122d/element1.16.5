// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.npcs;

import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import org.bukkit.entity.Villager;
import it.emmerrei.mycommand.listener.NPCsListener;
import java.util.Collection;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Entity;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.util.Iterator;
import org.bukkit.Location;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NPCsSpawn
{
    static Logger log;
    public static ArrayList<NPCsEntity> EntitySpawned;
    public static HashMap<Integer, Location> UnloadedEntities;
    
    static {
        NPCsSpawn.log = Logger.getLogger("Minecraft");
        NPCsSpawn.EntitySpawned = new ArrayList<NPCsEntity>();
        NPCsSpawn.UnloadedEntities = new HashMap<Integer, Location>();
    }
    
    public static void onDisable() {
        int count = 0;
        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
            npc.getEntity().remove();
            ++count;
        }
        if (count > 0) {
            NPCsSpawn.log.info("| NPCs    : Removed " + count + " entities.");
        }
    }
    
    public static void onStartup_Task() {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                NPCsSpawn.log.info("[MyCmd] Spawning NPCs...");
                NPCsSpawn.Respawn_All();
            }
        }, 100L);
    }
    
    public static void unloadEntity(final NPCsEntity npc) {
        if (NPCsSpawn.EntitySpawned.contains(npc)) {
            NPCsSpawn.UnloadedEntities.put(npc.getID(), npc.getEntity().getLocation());
            npc.getEntity().remove();
        }
    }
    
    public static void Respawn_All() {
        for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
            npc.getEntity().remove();
        }
        if (!NPCsSpawn.EntitySpawned.isEmpty()) {
            NPCsSpawn.EntitySpawned.clear();
        }
        final String[] All_worlds = Main.instance.npcsdatabase.getConfigurationSection("").getKeys(false).toArray(new String[0]);
        String[] array;
        for (int length = (array = All_worlds).length, i = 0; i < length; ++i) {
            final String world = array[i];
            final String[] Entities_in_that_world = Main.instance.npcsdatabase.getConfigurationSection(world).getKeys(false).toArray(new String[0]);
            String[] array2;
            for (int length2 = (array2 = Entities_in_that_world).length, j = 0; j < length2; ++j) {
                final String e = array2[j];
                try {
                    final int id = Integer.valueOf(e);
                    if (Main.instance.npcsdatabase.isSet("entities." + id + ".loc")) {
                        final String Sloc = Main.instance.npcsdatabase.getString("entities." + id + ".loc");
                        final String WorldName = Sloc.split(";")[0];
                        final Double X = Double.valueOf(Sloc.split(";")[1]);
                        final Double Y = Double.valueOf(Sloc.split(";")[2]);
                        final Double Z = Double.valueOf(Sloc.split(";")[3]);
                        final Float yaw = Float.valueOf(Sloc.split(";")[4]);
                        final Float pitch = Float.valueOf(Sloc.split(";")[5]);
                        final Location loc = new Location(Bukkit.getWorld(WorldName), (double)X, (double)Y, (double)Z, (float)yaw, (float)pitch);
                        String customname = "&aMyCmd &eNPC " + id;
                        if (Main.instance.npcsdatabase.isSet("entities." + id + ".customname")) {
                            customname = Main.instance.npcsdatabase.getString("entities." + id + ".customname");
                        }
                        customname = ReplaceVariables.ReplaceColors(customname, true);
                        final Collection<Entity> nearbyEntites = loc.getWorld().getNearbyEntities(loc, 10.0, 10.0, 10.0);
                        if (!Main.FIX_FOR_VERY_OLDS_VERSION) {
                            for (final Entity entity : nearbyEntites) {
                                if (entity.getType().equals((Object)EntityType.VILLAGER) && entity.getCustomName().equals(customname)) {
                                    entity.remove();
                                }
                            }
                        }
                        loc.getChunk().load();
                        SpawnNew(loc, 1, id);
                    }
                    else {
                        NPCsSpawn.log.info("[MyCmd] No Location found for the NPC id " + id);
                    }
                }
                catch (final NumberFormatException ex) {}
            }
        }
    }
    
    public static Entity SpawnNew(final Location loc, final int Entity_ID, final int MyCommand_ID) {
        if (!loc.getChunk().isLoaded()) {
            NPCsSpawn.log.info("[MyCmd] NPC " + MyCommand_ID + " Not spawned, chunk not loaded yet.");
            return null;
        }
        NPCsListener.bypassWG = true;
        final Entity entity = loc.getWorld().spawnEntity(loc, EntityType.VILLAGER);
        NPCsListener.bypassWG = false;
        List<String> commandlist = new ArrayList<String>();
        String CustomName = "&aMyCmd &eNPC " + MyCommand_ID;
        NPCExecutionMode ExecutionMode = NPCExecutionMode.PLAYER;
        final Villager villager = (Villager)entity;
        if (!Main.FIX_FOR_VERY_OLDS_VERSION) {
            villager.setAI(true);
            villager.setCollidable(false);
            villager.setRemoveWhenFarAway(false);
        }
        if (Entity_ID == 0) {
            Main.instance.npcsdatabase.set("entities." + MyCommand_ID + ".customname", (Object)CustomName);
            Main.instance.npcsdatabase.set("entities." + MyCommand_ID + ".loc", (Object)(String.valueOf(loc.getWorld().getName()) + ";" + loc.getX() + ";" + loc.getY() + ";" + loc.getZ() + ";0;0"));
            Main.instance.npcsdatabase.set("entities." + MyCommand_ID + ".commands", (Object)commandlist);
            CustomName = ReplaceVariables.ReplaceColors(CustomName, true);
            entity.setCustomName(CustomName);
            final NPCsEntity npce = new NPCsEntity(entity, MyCommand_ID, commandlist, CustomName, ExecutionMode);
            NPCsSpawn.EntitySpawned.add(npce);
        }
        else {
            for (final NPCsEntity npc : NPCsSpawn.EntitySpawned) {
                if (npc.getEntity().getEntityId() == Entity_ID) {
                    NPCsSpawn.EntitySpawned.remove(npc);
                    break;
                }
            }
            if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".commands")) {
                commandlist = Main.instance.npcsdatabase.getStringList("entities." + MyCommand_ID + ".commands");
            }
            if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".customname")) {
                CustomName = Main.instance.npcsdatabase.getString("entities." + MyCommand_ID + ".customname");
            }
            if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".executed_by") && Main.instance.npcsdatabase.getString("entities." + MyCommand_ID + ".executed_by").equalsIgnoreCase("CONSOLE")) {
                ExecutionMode = NPCExecutionMode.CONSOLE;
            }
            if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".type") && !Main.FIX_113) {
                final String type = Main.instance.npcsdatabase.getString("entities." + MyCommand_ID + ".type");
                try {
                    villager.setVillagerType(Villager.Type.valueOf(type));
                }
                catch (final Exception e) {
                    NPCsSpawn.log.info("[MyCmd] The Villager type : " + type + " is invalid.");
                }
            }
            if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".profession")) {
                final String profession = Main.instance.npcsdatabase.getString("entities." + MyCommand_ID + ".profession");
                try {
                    villager.setProfession(Villager.Profession.valueOf(profession));
                }
                catch (final Exception e) {
                    NPCsSpawn.log.info("[MyCmd] The Villager Profession : " + profession + " is invalid.");
                }
            }
            if (!Main.FIX_FOR_VERY_OLDS_VERSION) {
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".AI") && !Main.instance.npcsdatabase.getBoolean("entities." + MyCommand_ID + ".AI")) {
                    villager.setAI(false);
                }
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".collidable") && Main.instance.npcsdatabase.getBoolean("entities." + MyCommand_ID + ".collidable")) {
                    villager.setCollidable(true);
                }
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".glowing") && Main.instance.npcsdatabase.getBoolean("entities." + MyCommand_ID + ".glowing")) {
                    villager.setGlowing(true);
                }
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".silent") && Main.instance.npcsdatabase.getBoolean("entities." + MyCommand_ID + ".silent")) {
                    villager.setSilent(true);
                }
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".age") && Main.instance.npcsdatabase.getString("entities." + MyCommand_ID + ".age").equalsIgnoreCase("baby")) {
                    villager.setBaby();
                    villager.setAgeLock(true);
                }
                if (Main.instance.npcsdatabase.isSet("entities." + MyCommand_ID + ".equipment.hand")) {
                    final ItemStack item = Main.instance.npcsdatabase.getItemStack("entities." + MyCommand_ID + ".equipment.hand");
                    villager.getEquipment().setItemInMainHand(item);
                }
            }
            CustomName = ReplaceVariables.ReplaceColors(CustomName, true);
            entity.setCustomName(CustomName);
            final NPCsEntity npce = new NPCsEntity(entity, MyCommand_ID, commandlist, CustomName, ExecutionMode);
            NPCsSpawn.EntitySpawned.add(npce);
        }
        entity.setCustomNameVisible(true);
        return entity;
    }
    
    public static void ExecuteMobCommands(final NPCsEntity npc, final Player player) {
        if (!npc.getCommands().isEmpty()) {
            if (npc.getExecutionMode().equals(NPCExecutionMode.CONSOLE)) {
                EventCommandExecuter.Execute(player, npc.getCommands(), ExecuteByType.CONSOLE, EventCommandExecuter.RunningFromEvent.NPC);
            }
            else {
                EventCommandExecuter.Execute(player, npc.getCommands(), ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.NPC);
            }
        }
        else {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NPCS_NO_COMMAND);
        }
    }
    
    public enum NPCExecutionMode
    {
        PLAYER("PLAYER", 0), 
        CONSOLE("CONSOLE", 1);
        
        private NPCExecutionMode(final String name, final int ordinal) {
        }
    }
}
