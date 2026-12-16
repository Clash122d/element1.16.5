// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import java.util.Iterator;
import org.bukkit.block.Block;
import java.util.List;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.util.Set;
import it.emmerrei.mycommand.Main;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.ArrayList;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.HashMap;
import java.util.logging.Logger;

public class BlockPattern
{
    static Logger log;
    static HashMap<String, HashMap<Location, Material>> undo_feature;
    
    static {
        BlockPattern.log = Logger.getLogger("Minecraft");
        BlockPattern.undo_feature = new HashMap<String, HashMap<Location, Material>>();
    }
    
    public static void Print(final MyCommand command, final Player player) {
        if (player == null) {
            BlockPattern.log.info(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return;
        }
        List<String> pattern = new ArrayList<String>();
        List<String> pattern_material = new ArrayList<String>();
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".pattern")) {
            pattern = Main.instance.commands_Configuration.get(command.getFileName()).getStringList(String.valueOf(command.getName()) + ".pattern");
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".pattern_material")) {
            pattern_material = Main.instance.commands_Configuration.get(command.getFileName()).getStringList(String.valueOf(command.getName()) + ".pattern_material");
        }
        if (BlockPattern.undo_feature.containsKey(player.getName())) {
            BlockPattern.undo_feature.remove(player.getName());
            BlockPattern.undo_feature.put(player.getName(), new HashMap<Location, Material>());
        }
        final Block block = player.getTargetBlock((Set)null, 300);
        final Location loc = block.getLocation();
        final HashMap<String, String> material_list = new HashMap<String, String>();
        if (pattern_material.isEmpty()) {
            material_list.put("X", "OAK_PLANKS");
        }
        else {
            for (final String s : pattern_material) {
                if (s.split(":").length > 0) {
                    material_list.put(s.split(":")[0], s.split(":")[1]);
                }
            }
        }
        int Y = 1;
        int Z = 0;
        int count = 0;
        for (final String s2 : pattern) {
            if (s2.equalsIgnoreCase("<up>")) {
                ++Y;
                Z = 0;
            }
            else if (s2.equalsIgnoreCase("<down>")) {
                --Y;
                Z = 0;
            }
            else {
                for (int i = 0; i < s2.length(); ++i) {
                    final char X_line = s2.charAt(i);
                    Material m = Material.AIR;
                    if (material_list.containsKey(String.valueOf(X_line))) {
                        m = Material.getMaterial((String)material_list.get(String.valueOf(X_line)));
                    }
                    final Location new_loc = new Location(loc.getWorld(), (double)loc.getBlockX(), (double)loc.getBlockY(), (double)loc.getBlockZ());
                    new_loc.setX((double)(new_loc.getBlockX() + i));
                    new_loc.setY((double)(new_loc.getBlockY() + Y));
                    new_loc.setZ((double)(new_loc.getBlockZ() + Z));
                    try {
                        final Material mat = new_loc.getBlock().getType();
                        if (!BlockPattern.undo_feature.containsKey(player.getName())) {
                            BlockPattern.undo_feature.put(player.getName(), new HashMap<Location, Material>());
                            BlockPattern.undo_feature.get(player.getName()).put(new_loc, mat);
                        }
                        else {
                            BlockPattern.undo_feature.get(player.getName()).put(new_loc, mat);
                        }
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                    new_loc.getBlock().setType(m);
                    ++count;
                }
                ++Z;
            }
        }
        if (Main.instance.commands_Configuration.get(command.getFileName()).isSet(String.valueOf(command.getName()) + ".success-message")) {
            final String successmessage = ReplaceVariables.Replace(player, Main.instance.commands_Configuration.get(command.getFileName()).getString(String.valueOf(command.getName()) + ".success-message"), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            player.sendMessage(String.format(successmessage, count));
        }
        else {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§a" + count + " block's created.");
        }
    }
    
    public static void Undo(final Player player) {
        if (player == null) {
            return;
        }
        if (!BlockPattern.undo_feature.containsKey(player.getName())) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "Nothing to restore found.");
            return;
        }
        int count = 0;
        for (final Location loc : BlockPattern.undo_feature.get(player.getName()).keySet()) {
            final Material m = (Material)BlockPattern.undo_feature.get(player.getName()).get(loc);
            loc.getBlock().setType(m);
            ++count;
        }
        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§a" + count + " block's restored.");
    }
}
