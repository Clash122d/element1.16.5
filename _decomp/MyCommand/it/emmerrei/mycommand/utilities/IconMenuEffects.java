// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities;

import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.execute.types.MakeIconMenu;
import it.emmerrei.mycommand.Main;
import java.util.List;
import java.util.HashMap;
import java.util.logging.Logger;

public class IconMenuEffects
{
    static Logger log;
    public static HashMap<String, Integer> tasks_id_dynEffects;
    static HashMap<String, Integer> Effect_1_pos;
    static HashMap<String, HashMap<Integer, Integer>> position_item;
    static HashMap<String, HashMap<Integer, Integer>> position_title;
    static HashMap<String, HashMap<Integer, Integer>> position_description;
    static HashMap<String, HashMap<Integer, Integer>> position_command;
    
    static {
        IconMenuEffects.log = Logger.getLogger("Minecraft");
        IconMenuEffects.tasks_id_dynEffects = new HashMap<String, Integer>();
        IconMenuEffects.Effect_1_pos = new HashMap<String, Integer>();
        IconMenuEffects.position_item = new HashMap<String, HashMap<Integer, Integer>>();
        IconMenuEffects.position_title = new HashMap<String, HashMap<Integer, Integer>>();
        IconMenuEffects.position_description = new HashMap<String, HashMap<Integer, Integer>>();
        IconMenuEffects.position_command = new HashMap<String, HashMap<Integer, Integer>>();
    }
    
    public static void RefreshGUI(final List<IconMenuDefClass> iconmenu_information, final String player_name, final String IconMenuName, final String PlayerTypedCommand, final int lunghezza, final Long delaytimer) {
        if (IconMenuEffects.tasks_id_dynEffects.containsKey(player_name)) {
            final int task_id = IconMenuEffects.tasks_id_dynEffects.get(player_name);
            if (task_id != 0) {
                Main.instance.getServer().getScheduler().cancelTask(task_id);
            }
            IconMenuEffects.tasks_id_dynEffects.remove(player_name);
        }
        if (IconMenuEffects.position_item.containsKey(player_name)) {
            IconMenuEffects.position_item.remove(player_name);
        }
        if (IconMenuEffects.position_title.containsKey(player_name)) {
            IconMenuEffects.position_title.remove(player_name);
        }
        if (IconMenuEffects.position_description.containsKey(player_name)) {
            IconMenuEffects.position_description.remove(player_name);
        }
        if (IconMenuEffects.position_command.containsKey(player_name)) {
            IconMenuEffects.position_command.remove(player_name);
        }
        IconMenuEffects.tasks_id_dynEffects.put(player_name, Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!MakeIconMenu.menulist.get(player_name).getTitle().equalsIgnoreCase(IconMenuName)) {
                    Main.instance.getServer().getScheduler().cancelTask((int)IconMenuEffects.tasks_id_dynEffects.get(player_name));
                    return;
                }
                final Player player = Bukkit.getPlayer(player_name);
                if (player == null) {
                    Main.instance.getServer().getScheduler().cancelTask((int)IconMenuEffects.tasks_id_dynEffects.get(player_name));
                }
                else if (MakeIconMenu.menulist.get(player_name).getOptionNames() != null) {
                    for (final IconMenuDefClass iconmenu_contents : iconmenu_information) {
                        String title_to_send = "";
                        int title_pos = 0;
                        int item_pos = 0;
                        int description_pos = 0;
                        String command_to_send = "";
                        int command_pos = 0;
                        if (IconMenuEffects.position_item.containsKey(player_name)) {
                            if (IconMenuEffects.position_item.get(player_name).containsKey(iconmenu_contents.getPosition())) {
                                item_pos = (int)IconMenuEffects.position_item.get(player_name).get(iconmenu_contents.getPosition());
                            }
                        }
                        else {
                            IconMenuEffects.position_item.put(player_name, new HashMap<Integer, Integer>());
                        }
                        if (IconMenuEffects.position_title.containsKey(player_name)) {
                            if (IconMenuEffects.position_title.get(player_name).containsKey(iconmenu_contents.getPosition())) {
                                title_pos = (int)IconMenuEffects.position_title.get(player_name).get(iconmenu_contents.getPosition());
                            }
                        }
                        else {
                            IconMenuEffects.position_title.put(player_name, new HashMap<Integer, Integer>());
                        }
                        if (IconMenuEffects.position_description.containsKey(player_name)) {
                            if (IconMenuEffects.position_description.get(player_name).containsKey(iconmenu_contents.getPosition())) {
                                description_pos = (int)IconMenuEffects.position_description.get(player_name).get(iconmenu_contents.getPosition());
                            }
                        }
                        else {
                            IconMenuEffects.position_description.put(player_name, new HashMap<Integer, Integer>());
                        }
                        if (IconMenuEffects.position_command.containsKey(player_name)) {
                            if (IconMenuEffects.position_command.get(player_name).containsKey(iconmenu_contents.getPosition())) {
                                command_pos = (int)IconMenuEffects.position_command.get(player_name).get(iconmenu_contents.getPosition());
                            }
                        }
                        else {
                            IconMenuEffects.position_command.put(player_name, new HashMap<Integer, Integer>());
                        }
                        if (item_pos + 1 > iconmenu_contents.getItemStackList().size()) {
                            item_pos = 0;
                        }
                        final ItemStack item_to_send = iconmenu_contents.getItemStackList().get(item_pos);
                        final ArrayList<String> Commands = new ArrayList<String>();
                        String[] split;
                        for (int length = (split = iconmenu_contents.getCommand().split("<next>")).length, i = 0; i < length; ++i) {
                            final String lines = split[i];
                            Commands.add(lines);
                        }
                        if (command_pos + 1 > Commands.size()) {
                            command_pos = 0;
                        }
                        command_to_send = Commands.get(command_pos);
                        command_to_send = ReplaceVariables.Replace(player, command_to_send, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                        final ArrayList<String> Titles = new ArrayList<String>();
                        String[] split2;
                        for (int length2 = (split2 = iconmenu_contents.getTitle().split("<next>")).length, j = 0; j < length2; ++j) {
                            final String lines2 = split2[j];
                            Titles.add(lines2);
                        }
                        if (title_pos + 1 > Titles.size()) {
                            title_pos = 0;
                        }
                        title_to_send = Titles.get(title_pos);
                        title_to_send = ReplaceVariables.Replace(player, title_to_send, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                        final ArrayList<String> Descriptions = new ArrayList<String>();
                        String[] split3;
                        for (int length3 = (split3 = iconmenu_contents.getDescription().split("<next>")).length, k = 0; k < length3; ++k) {
                            final String lines3 = split3[k];
                            Descriptions.add(lines3);
                        }
                        if (description_pos + 1 > Descriptions.size()) {
                            description_pos = 0;
                        }
                        final String description_to_edit = Descriptions.get(description_pos);
                        final String[] descriptionarray = new String[description_to_edit.split(";").length];
                        int x = 0;
                        String[] split4;
                        for (int length4 = (split4 = description_to_edit.split(";")).length, l = 0; l < length4; ++l) {
                            final String s = split4[l];
                            descriptionarray[x] = s;
                            descriptionarray[x] = ReplaceVariables.Replace(player, descriptionarray[x], PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                            ++x;
                        }
                        ++title_pos;
                        ++item_pos;
                        ++description_pos;
                        ++command_pos;
                        IconMenuEffects.position_item.get(player_name).put(iconmenu_contents.getPosition(), item_pos);
                        IconMenuEffects.position_title.get(player_name).put(iconmenu_contents.getPosition(), title_pos);
                        IconMenuEffects.position_description.get(player_name).put(iconmenu_contents.getPosition(), description_pos);
                        IconMenuEffects.position_command.get(player_name).put(iconmenu_contents.getPosition(), command_pos);
                        if (item_to_send.getType().equals((Object)Material.AIR)) {
                            MakeIconMenu.menulist.get(player_name).setOption(iconmenu_contents.getPosition(), new ItemStack(Material.AIR, 0), "", "", new String[0]);
                        }
                        else {
                            MakeIconMenu.menulist.get(player_name).setOption(iconmenu_contents.getPosition(), item_to_send, command_to_send, title_to_send, descriptionarray);
                        }
                    }
                    if (Main.INVENTORY_LISTENER) {
                        MakeIconMenu.menulist.get(player_name).update(player);
                    }
                    else {
                        MakeIconMenu.menulist.get(player_name).open(player);
                    }
                }
                else {
                    Main.instance.getServer().getScheduler().cancelTask((int)IconMenuEffects.tasks_id_dynEffects.get(player_name));
                }
            }
        }, 0L, (long)delaytimer));
    }
}
