// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.entity.EntityType;
import org.bukkit.block.Block;
import java.util.Set;
import java.io.IOException;
import org.bukkit.inventory.ItemStack;
import org.bukkit.World;
import org.bukkit.entity.Item;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.util.Iterator;
import org.bukkit.Location;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.HashMap;
import java.util.logging.Logger;

public class HolographicFeatures
{
    static Logger log;
    static HashMap<String, List<Integer>> entity_id;
    public static HashMap<String, HashMap<String, List<Integer>>> fixed_entity_ids;
    public static HashMap<String, HashMap<String, List<Integer>>> fixed_floatingitems_ids;
    
    static {
        HolographicFeatures.log = Logger.getLogger("Minecraft");
        HolographicFeatures.entity_id = new HashMap<String, List<Integer>>();
        HolographicFeatures.fixed_entity_ids = new HashMap<String, HashMap<String, List<Integer>>>();
        HolographicFeatures.fixed_floatingitems_ids = new HashMap<String, HashMap<String, List<Integer>>>();
    }
    
    public static void Send_Holographic_Text(final Player player, final List<String> Text, final Long delaytimer) {
        if (HolographicFeatures.entity_id.containsKey(player.getName())) {
            final List<Integer> ent_id = HolographicFeatures.entity_id.get(player.getName());
            for (final Entity e : player.getWorld().getEntities()) {
                if (e instanceof ArmorStand) {
                    for (final int id : ent_id) {
                        if (e.getEntityId() == id) {
                            e.remove();
                        }
                    }
                }
            }
            HolographicFeatures.entity_id.get(player.getName()).clear();
        }
        else {
            final List<Integer> empty = new ArrayList<Integer>();
            HolographicFeatures.entity_id.put(player.getName(), empty);
        }
        final Location loc = player.getLocation();
        final String Direction = ReplaceVariables.returnDirection(loc.getYaw());
        if (Direction.equalsIgnoreCase("North")) {
            loc.setZ((double)(loc.getBlockZ() - 3));
        }
        if (Direction.equalsIgnoreCase("North West")) {
            loc.setZ((double)(loc.getBlockZ() - 3));
            loc.setX((double)(loc.getBlockX() - 3));
        }
        if (Direction.equalsIgnoreCase("North East")) {
            loc.setZ((double)(loc.getBlockZ() - 3));
            loc.setX((double)(loc.getBlockX() + 3));
        }
        if (Direction.equalsIgnoreCase("South")) {
            loc.setZ((double)(loc.getBlockZ() + 3));
        }
        if (Direction.equalsIgnoreCase("South West")) {
            loc.setZ((double)(loc.getBlockZ() + 3));
            loc.setX((double)(loc.getBlockX() - 3));
        }
        if (Direction.equalsIgnoreCase("South East")) {
            loc.setZ((double)(loc.getBlockZ() + 3));
            loc.setX((double)(loc.getBlockX() + 3));
        }
        if (Direction.equalsIgnoreCase("East")) {
            loc.setX((double)(loc.getBlockX() + 3));
        }
        if (Direction.equalsIgnoreCase("West")) {
            loc.setX((double)(loc.getBlockX() - 3));
        }
        Double height = 0.0;
        for (String s : Text) {
            s = ReplaceVariables.Replace(player, s, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            final Location armor_loc = new Location(Bukkit.getWorld(loc.getWorld().getName()), loc.getX(), loc.getY() - height, loc.getZ());
            final ArmorStand stand = (ArmorStand)armor_loc.getWorld().spawn(armor_loc, (Class)ArmorStand.class);
            stand.setVisible(false);
            stand.setGravity(false);
            stand.setCustomName(s);
            stand.setCustomNameVisible(true);
            HolographicFeatures.entity_id.get(player.getName()).add(stand.getEntityId());
            height += 0.25;
        }
        Remove_Message(player, Text, delaytimer);
    }
    
    public static void Remove_Message(final Player fp, final List<String> Text, final Long delay) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (delay < 10L) {
                    HolographicFeatures.removeByplayer(fp);
                }
                else {
                    HolographicFeatures.Send_Holographic_Text(fp, Text, delay - 10L);
                }
            }
        }, 10L);
    }
    
    public static void onDisable() {
        int count = 0;
        if (!HolographicFeatures.entity_id.isEmpty()) {
            for (final String player_name : HolographicFeatures.entity_id.keySet()) {
                final List<Integer> ent_id = HolographicFeatures.entity_id.get(player_name);
                final Player player = Bukkit.getPlayer(player_name);
                if (player != null) {
                    for (final Entity e : player.getWorld().getEntities()) {
                        if (e instanceof ArmorStand) {
                            for (final int id : ent_id) {
                                if (e.getEntityId() == id) {
                                    e.remove();
                                    ++count;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        removeByName("", true);
        HolographicFeatures.fixed_entity_ids.clear();
        if (count > 0) {
            HolographicFeatures.log.info("| Holographics entities removed : " + count);
        }
    }
    
    public static void removeByplayer(final Player player) {
        if (!HolographicFeatures.entity_id.isEmpty()) {
            for (final String player_name : HolographicFeatures.entity_id.keySet()) {
                final List<Integer> ent_id = HolographicFeatures.entity_id.get(player_name);
                if (player != null) {
                    for (final Entity e : player.getWorld().getEntities()) {
                        if (e instanceof ArmorStand) {
                            for (final int id : ent_id) {
                                if (e.getEntityId() == id) {
                                    e.remove();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void removeAllStandsByLocation(final Location loc, final int radius) {
        for (final Entity e : loc.getWorld().getNearbyEntities(loc, (double)radius, (double)radius, (double)radius)) {
            if (e instanceof ArmorStand) {
                e.remove();
            }
        }
    }
    
    public static void removeAllItemsByLocation(final Location loc, final int radius) {
        for (final Entity e : loc.getWorld().getNearbyEntities(loc, (double)radius, (double)radius, (double)radius)) {
            if (e instanceof Item) {
                e.remove();
            }
        }
    }
    
    public static void removeByName(final String name, final boolean remove_all) {
        if (!HolographicFeatures.fixed_entity_ids.isEmpty()) {
            for (final String worlds : HolographicFeatures.fixed_entity_ids.keySet()) {
                for (final String holos : HolographicFeatures.fixed_entity_ids.get(worlds).keySet()) {
                    if (holos.equalsIgnoreCase(name) || remove_all) {
                        for (final int ent_id : (List)HolographicFeatures.fixed_entity_ids.get(worlds).get(holos)) {
                            for (final Entity e : Bukkit.getWorld(worlds).getEntities()) {
                                if (e instanceof ArmorStand && e.getEntityId() == ent_id) {
                                    e.remove();
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!HolographicFeatures.fixed_floatingitems_ids.isEmpty()) {
            for (final String worlds : HolographicFeatures.fixed_floatingitems_ids.keySet()) {
                for (final String holos : HolographicFeatures.fixed_floatingitems_ids.get(worlds).keySet()) {
                    if (holos.equalsIgnoreCase(name) || remove_all) {
                        for (final int ent_id : (List)HolographicFeatures.fixed_floatingitems_ids.get(worlds).get(holos)) {
                            for (final Entity e : Bukkit.getWorld(worlds).getEntities()) {
                                if (e instanceof Item && e.getEntityId() == ent_id) {
                                    e.remove();
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public static void onStartup_Task() {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (HolographicFeatures.RespawnAlltheHolograms() > 0) {
                        HolographicFeatures.log.info("[MyCmd] Respawning " + HolographicFeatures.RespawnAlltheHolograms() + " holograms");
                    }
                }
                catch (final Exception e) {
                    HolographicFeatures.log.info("[MyCmd] Holograms : An ERROR occurred while spawning the holograms");
                }
            }
        }, 100L);
    }
    
    public static int RespawnAlltheHolograms() {
        final String[] holo_names = Main.instance.hologram_database.getConfigurationSection("").getKeys(false).toArray(new String[0]);
        int index = 0;
        String[] array;
        for (int length = (array = holo_names).length, i = 0; i < length; ++i) {
            final String name = array[i];
            SpawnHologram(name);
            ++index;
        }
        return index;
    }
    
    public static void SpawnHologram(final String holoname) {
        if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".loc")) {
            final String sl = Main.instance.hologram_database.getString(String.valueOf(holoname) + ".loc");
            final String world_name = sl.split(":")[0];
            final Double x = Double.valueOf(sl.split(":")[1]);
            final Double y = Double.valueOf(sl.split(":")[2]);
            final Double z = Double.valueOf(sl.split(":")[3]);
            final List<Integer> ent_ids = new ArrayList<Integer>();
            final List<Integer> items_ids = new ArrayList<Integer>();
            if (!HolographicFeatures.fixed_entity_ids.containsKey(world_name)) {
                final HashMap<String, List<Integer>> holo_and_id_list = new HashMap<String, List<Integer>>();
                holo_and_id_list.put(holoname, ent_ids);
                HolographicFeatures.fixed_entity_ids.put(world_name, holo_and_id_list);
            }
            if (!HolographicFeatures.fixed_floatingitems_ids.containsKey(world_name)) {
                final HashMap<String, List<Integer>> holo_and_item_id_list = new HashMap<String, List<Integer>>();
                holo_and_item_id_list.put(holoname, items_ids);
                HolographicFeatures.fixed_floatingitems_ids.put(world_name, holo_and_item_id_list);
            }
            List<String> text = new ArrayList<String>();
            final World world = Bukkit.getWorld(world_name);
            if (world == null) {
                HolographicFeatures.log.info("[MyCmd] The destination of " + holoname + " hologram can't be find. Is the world loaded?");
                return;
            }
            final Location cleararea_loc = new Location(world, (double)x, (double)y, (double)z);
            removeAllStandsByLocation(cleararea_loc, 2);
            removeAllItemsByLocation(cleararea_loc, 2);
            if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".text")) {
                text = Main.instance.hologram_database.getStringList(String.valueOf(holoname) + ".text");
                Double height = 0.0;
                int lenght = 0;
                for (String line : text) {
                    final Location loc = new Location(world, (double)x, y - height, (double)z);
                    final ArmorStand stand = (ArmorStand)loc.getWorld().spawn(loc, (Class)ArmorStand.class);
                    line = ReplaceVariables.Replace(null, line, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    stand.setCustomName(line);
                    stand.setCustomNameVisible(true);
                    stand.setBasePlate(false);
                    stand.setSmall(true);
                    stand.setCanPickupItems(false);
                    stand.setGravity(false);
                    stand.setVisible(false);
                    ent_ids.add(stand.getEntityId());
                    height += 0.25;
                    ++lenght;
                }
                if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".floating_item")) {
                    height -= 0.25 * lenght;
                    final Location loc2 = new Location(world, (double)x, y - height, (double)z);
                    final ArmorStand stand2 = (ArmorStand)loc2.getWorld().spawn(loc2, (Class)ArmorStand.class);
                    stand2.setBasePlate(false);
                    stand2.setVisible(false);
                    stand2.setGravity(false);
                    final ItemStack is = Main.instance.hologram_database.getItemStack(String.valueOf(holoname) + ".floating_item");
                    final Item item = loc2.getWorld().dropItem(loc2, is);
                    item.setPickupDelay(Integer.MAX_VALUE);
                    stand2.setPassenger((Entity)item);
                    items_ids.add(item.getEntityId());
                }
                HolographicFeatures.fixed_entity_ids.get(world_name).put(holoname, ent_ids);
                HolographicFeatures.fixed_floatingitems_ids.get(world_name).put(holoname, items_ids);
            }
        }
    }
    
    public static void Add_RemoveOrEditLine(final Player player, final String holoname, String newline, final int line_n, final String mode) {
        final List<String> new_texts = new ArrayList<String>();
        List<String> text = new ArrayList<String>();
        if (Main.instance.hologram_database.isSet(String.valueOf(holoname) + ".text")) {
            text = Main.instance.hologram_database.getStringList(String.valueOf(holoname) + ".text");
        }
        if (mode.equalsIgnoreCase("ADD")) {
            for (final String s : text) {
                new_texts.add(s);
            }
            newline = ReplaceVariables.Replace(player, newline, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            new_texts.add(newline);
        }
        else {
            int index = 1;
            for (final String s2 : text) {
                if (index == line_n) {
                    if (mode.equalsIgnoreCase("EDIT")) {
                        newline = ReplaceVariables.Replace(player, newline, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        new_texts.add(newline);
                    }
                }
                else {
                    new_texts.add(s2);
                }
                ++index;
            }
        }
        Main.instance.hologram_database.set(String.valueOf(holoname) + ".text", (Object)new_texts);
        try {
            Main.instance.hologram_database.save(Main.instance.hologram_databaseFile);
            if (mode.equalsIgnoreCase("REMOVE")) {
                player.sendMessage("§3Line §b" + line_n + "§3 removed with success");
            }
            else if (mode.equalsIgnoreCase("EDIT")) {
                player.sendMessage("§3Line §b" + line_n + "§3 modified with success");
            }
            else {
                player.sendMessage("§aAdded and saved with success");
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        removeByName(holoname, false);
        SpawnHologram(holoname);
    }
    
    public static void Holographic_Message(final Player player, final List<String> Lines) {
        final Block block = player.getTargetBlock((Set)null, 300);
        Double d = (Double)Lines.size();
        for (String line : Lines) {
            final Location loc = new Location(block.getWorld(), (double)block.getX(), block.getY() + d, (double)block.getZ());
            final ArmorStand stand = (ArmorStand)loc.getWorld().spawn(loc, (Class)ArmorStand.class);
            try {
                line = ReplaceVariables.Replace(player, line, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            stand.setCustomName(line);
            stand.setCustomNameVisible(true);
            stand.setGravity(false);
            stand.setVisible(false);
            d -= 0.25;
        }
    }
    
    public static void Show_Near_List_Name(final Player player) {
        boolean found = false;
        for (int i = 0; i < 10; ++i) {
            final List<?> entities = player.getNearbyEntities((double)i, 64.0, (double)i);
            final Object localObject = entities.iterator();
            while (((Iterator)localObject).hasNext()) {
                final Entity e = ((Iterator)localObject).next();
                if (e.getType().equals((Object)EntityType.ARMOR_STAND)) {
                    for (final String holos : HolographicFeatures.fixed_entity_ids.get(player.getWorld().getName()).keySet()) {
                        for (final int id : (List)HolographicFeatures.fixed_entity_ids.get(player.getWorld().getName()).get(holos)) {
                            final ArmorStand stand = (ArmorStand)e;
                            if (id == stand.getEntityId()) {
                                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Hologram §b" + holos + " §3found at X§8(§7" + e.getLocation().getBlockX() + "§8)§3 Y§8(§7" + e.getLocation().getBlockY() + "§8) §3Z§8(§7" + e.getLocation().getBlockZ() + "§8)");
                                found = true;
                                break;
                            }
                        }
                    }
                    break;
                }
            }
        }
        if (!found) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found. §6Go near the Hologram and retry.");
        }
    }
    
    public static void Make_Near_Stand_Visible(final Player player) {
        boolean found = false;
        for (int i = 0; i < 10; ++i) {
            final List<?> entities = player.getNearbyEntities((double)i, 64.0, (double)i);
            final Object localObject = entities.iterator();
            while (((Iterator)localObject).hasNext()) {
                final Entity e = ((Iterator)localObject).next();
                if (e.getType().equals((Object)EntityType.ARMOR_STAND)) {
                    final ArmorStand stand = (ArmorStand)e;
                    if (stand.isVisible()) {
                        stand.setVisible(false);
                    }
                    else {
                        stand.setVisible(true);
                    }
                    player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aEntity at X(" + e.getLocation().getBlockX() + ") Y(" + e.getLocation().getBlockY() + ") Z(" + e.getLocation().getBlockZ() + ") is now visible.");
                    found = true;
                }
            }
        }
        if (!found) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found. §6Go near the Hologram and retry.");
        }
    }
}
