// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.completions;

import java.util.Iterator;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.EntityType;
import org.bukkit.OfflinePlayer;
import org.bukkit.Particle;
import org.bukkit.Effect;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import java.util.HashMap;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.TabCompleter;

public class CustomCommandsCompletions implements TabCompleter
{
    static Main plugin;
    static Logger log;
    
    static {
        CustomCommandsCompletions.log = Logger.getLogger("Minecraft");
    }
    
    public CustomCommandsCompletions(final Main plugin) {
        CustomCommandsCompletions.plugin = plugin;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        final List<String> Return = new ArrayList<String>();
        HashMap<Integer, List<String>> TabStrings = new HashMap<Integer, List<String>>();
        tab_completer_display_mode tb_mode = tab_completer_display_mode.CHARACTER_BASED;
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getCommand() == null) {
                CustomCommandsCompletions.log.info("[Mycmd] The command " + command.getName() + " returns null. Fix it.");
            }
            else {
                final String mycmdCommand = mycmd.getCommand().replaceFirst("/", "");
                if (!mycmdCommand.equalsIgnoreCase(command.getName())) {
                    continue;
                }
                TabStrings = mycmd.getTabCompletions();
                if (mycmd.getExtraFieldsString().containsKey("tab_completer_display_mode") && mycmd.getExtraFieldsString().get("tab_completer_display_mode").equalsIgnoreCase("SHOW_ALL")) {
                    tb_mode = tab_completer_display_mode.SHOW_ALL;
                    break;
                }
                break;
            }
        }
        if (TabStrings.size() >= args.length && TabStrings.get(args.length).size() > 0) {
            for (String s : TabStrings.get(args.length)) {
                if (s.split("<permission>").length > 1) {
                    final String permission = s.split("<permission>")[1];
                    s = s.replace("<permission>" + permission, "");
                    if (!Main.instance.checkPermissions(player, permission)) {
                        continue;
                    }
                }
                boolean allow_condition = true;
                if (s.contains("<pos_")) {
                    allow_condition = false;
                    if (!s.contains(">")) {
                        CustomCommandsCompletions.log.info("[MyCmd] Check your code on the tab_completer at the command " + command.getName());
                        continue;
                    }
                    final String condition = s.split("<pos_")[1];
                    String temp = "";
                    String s_pos = "";
                    boolean is_condition = false;
                    for (int i = 0; i < condition.length(); ++i) {
                        if (i < condition.length()) {
                            if (condition.charAt(i) == '=') {
                                is_condition = true;
                            }
                            else if (!is_condition) {
                                s_pos = String.valueOf(s_pos) + condition.charAt(i);
                            }
                            else {
                                final char c_temp = condition.charAt(i);
                                final char escape = '>';
                                if (c_temp == escape) {
                                    break;
                                }
                                temp = String.valueOf(temp) + c_temp;
                            }
                        }
                    }
                    s = s.replace("<pos_" + s_pos + "=" + temp + ">", "");
                    int pos = 0;
                    try {
                        pos = Integer.valueOf(s_pos);
                    }
                    catch (final NumberFormatException e) {
                        CustomCommandsCompletions.log.info("[MyCmd] Check your code on the tab_completer at the command " + command.getName() + " The position must be a number");
                        continue;
                    }
                    final String condition_itself = temp.replace(String.valueOf(pos) + "=", "");
                    if (args.length >= pos && condition_itself.equalsIgnoreCase(args[pos - 1])) {
                        allow_condition = true;
                    }
                }
                if (!allow_condition) {
                    continue;
                }
                if (s.equalsIgnoreCase("$player_list")) {
                    for (final Player online_p : Bukkit.getOnlinePlayers()) {
                        if (player != null) {
                            if (!player.canSee(online_p)) {
                                continue;
                            }
                            Return.add(online_p.getName());
                        }
                        else {
                            Return.add(online_p.getName());
                        }
                    }
                }
                else if (s.equalsIgnoreCase("$customnames_player_list")) {
                    for (final Player p : player.getWorld().getPlayers()) {
                        Return.add(p.getDisplayName());
                    }
                }
                else if (s.equalsIgnoreCase("$world_player_list")) {
                    for (final Player p : player.getWorld().getPlayers()) {
                        Return.add(p.getName());
                    }
                }
                else if (s.equalsIgnoreCase("$worlds_list")) {
                    for (final World w : Bukkit.getWorlds()) {
                        Return.add(w.getName());
                    }
                }
                else if (s.equalsIgnoreCase("$block_list")) {
                    Material[] values;
                    for (int length = (values = Material.values()).length, j = 0; j < length; ++j) {
                        final Material m = values[j];
                        Return.add(m.name());
                    }
                }
                else if (s.equalsIgnoreCase("$potions_list")) {
                    PotionEffectType[] values2;
                    for (int length2 = (values2 = PotionEffectType.values()).length, k = 0; k < length2; ++k) {
                        final PotionEffectType pe = values2[k];
                        Return.add(pe.getName());
                    }
                }
                else if (s.equalsIgnoreCase("$enchantments_list")) {
                    Enchantment[] values3;
                    for (int length3 = (values3 = Enchantment.values()).length, l = 0; l < length3; ++l) {
                        final Enchantment ench = values3[l];
                        Return.add(ench.getName());
                    }
                }
                else if (s.equalsIgnoreCase("$sounds_list")) {
                    Sound[] values4;
                    for (int length4 = (values4 = Sound.values()).length, n = 0; n < length4; ++n) {
                        final Sound so = values4[n];
                        Return.add(so.name());
                    }
                }
                else if (s.equalsIgnoreCase("$effects_list")) {
                    Effect[] values5;
                    for (int length5 = (values5 = Effect.values()).length, n2 = 0; n2 < length5; ++n2) {
                        final Effect fx = values5[n2];
                        Return.add(fx.name());
                    }
                }
                else if (s.equalsIgnoreCase("$particles_list")) {
                    Particle[] values6;
                    for (int length6 = (values6 = Particle.values()).length, n3 = 0; n3 < length6; ++n3) {
                        final Particle p2 = values6[n3];
                        Return.add(p2.name());
                    }
                }
                else if (s.equalsIgnoreCase("$server_operators")) {
                    for (final OfflinePlayer p3 : Bukkit.getOperators()) {
                        Return.add(p3.getName());
                    }
                }
                else if (s.equalsIgnoreCase("$entity_list")) {
                    EntityType[] values7;
                    for (int length7 = (values7 = EntityType.values()).length, n4 = 0; n4 < length7; ++n4) {
                        final EntityType et = values7[n4];
                        Return.add(et.name());
                    }
                }
                else {
                    s = ReplaceVariables.Replace(player, s, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    Return.add(s);
                }
            }
        }
        if (tb_mode.equals(tab_completer_display_mode.CHARACTER_BASED)) {
            final List<String> list = new ArrayList<String>();
            for (final String s2 : Return) {
                if (args.length > 0) {
                    if (!s2.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
                        continue;
                    }
                    list.add(s2);
                }
                else {
                    if (!s2.toLowerCase().startsWith(args[0].toLowerCase())) {
                        continue;
                    }
                    list.add(s2);
                }
            }
            return list;
        }
        return Return;
    }
    
    enum tab_completer_display_mode
    {
        SHOW_ALL("SHOW_ALL", 0), 
        CHARACTER_BASED("CHARACTER_BASED", 1);
        
        private tab_completer_display_mode(final String name, final int ordinal) {
        }
    }
}
