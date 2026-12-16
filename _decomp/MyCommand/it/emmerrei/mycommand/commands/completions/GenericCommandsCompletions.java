// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.completions;

import it.emmerrei.mycommand.MyCommand;
import java.util.Iterator;
import it.emmerrei.mycommand.LoadCommands;
import it.emmerrei.mycommand.commands.CmdEdit;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.utilities.PlayerDataUtilities;
import it.emmerrei.mycommand.sql.SQLClass;
import org.bukkit.entity.Villager;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.Particle;
import org.bukkit.Effect;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.TabCompleter;

public class GenericCommandsCompletions implements TabCompleter
{
    static Main plugin;
    static Logger log;
    
    static {
        GenericCommandsCompletions.log = Logger.getLogger("Minecraft");
    }
    
    public GenericCommandsCompletions(final Main plugin) {
        GenericCommandsCompletions.plugin = plugin;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        final List<String> list = new ArrayList<String>();
        final List<String> Return = new ArrayList<String>();
        if (command.getName().equalsIgnoreCase("mycmd")) {
            if (args.length > 1) {
                if (args[0].equalsIgnoreCase("check")) {
                    for (final String s : Main.COMMANDS_NAME.values()) {
                        Return.add(s);
                    }
                }
                else if (args[0].equalsIgnoreCase("hologram")) {
                    if (args.length > 3) {
                        if (args[1].equalsIgnoreCase("editline") || args[1].equalsIgnoreCase("removeline")) {
                            Return.add("1");
                            Return.add("line_number");
                        }
                        else if (args[1].equalsIgnoreCase("addline")) {
                            Return.add("text_here");
                        }
                        else if (args[1].equalsIgnoreCase("addcommand")) {
                            Return.add("/command");
                            Return.add("%PlayerOptions%");
                            Return.add("$Script$%if%cond1>cond2");
                        }
                        else if (args[1].equalsIgnoreCase("floatingitem")) {
                            Return.add("remove");
                            Material[] values;
                            for (int length = (values = Material.values()).length, i = 0; i < length; ++i) {
                                final Material m = values[i];
                                Return.add(m.name());
                            }
                        }
                    }
                    else if (args.length > 2) {
                        if (args[1].equalsIgnoreCase("create")) {
                            Return.add("<holo_name_here>");
                        }
                        else {
                            final String[] holo_names = Main.instance.hologram_database.getConfigurationSection("").getKeys(false).toArray(new String[0]);
                            String[] array;
                            for (int length2 = (array = holo_names).length, j = 0; j < length2; ++j) {
                                final String hn = array[j];
                                Return.add(hn);
                            }
                        }
                    }
                    else {
                        Return.add("create");
                        Return.add("delete");
                        Return.add("addline");
                        Return.add("removeline");
                        Return.add("editline");
                        Return.add("movehere");
                        Return.add("near");
                        Return.add("makevisible");
                        Return.add("addcommand");
                        Return.add("removecommands");
                        Return.add("floatingitem");
                        Return.add("switch");
                        Return.add("reload");
                    }
                }
                else if (args[0].equalsIgnoreCase("region")) {
                    if (args.length > 2) {
                        if (args[1].equalsIgnoreCase("create") || args[1].equalsIgnoreCase("delete") || args[1].equalsIgnoreCase("tpto")) {
                            Return.add("region_name");
                        }
                    }
                    else {
                        Return.add("sm");
                        Return.add("list");
                        Return.add("check");
                        Return.add("pos1");
                        Return.add("pos2");
                        Return.add("create");
                        Return.add("delete");
                        Return.add("tpto");
                    }
                }
                else if (args[0].equalsIgnoreCase("locations")) {
                    if (args.length > 2) {
                        if (args[1].equalsIgnoreCase("changeworld")) {
                            for (final World w : Bukkit.getWorlds()) {
                                Return.add(w.getName());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("create")) {
                            Return.add("loc_name");
                        }
                        else if (args[1].equalsIgnoreCase("tp") || args[1].equalsIgnoreCase("delete")) {
                            if (Main.instance.othersdb.isSet("locations")) {
                                final String[] Stored_Locations = Main.instance.othersdb.getConfigurationSection("locations").getKeys(false).toArray(new String[0]);
                                String[] array2;
                                for (int length3 = (array2 = Stored_Locations).length, k = 0; k < length3; ++k) {
                                    final String loc_name = array2[k];
                                    Return.add(loc_name);
                                }
                            }
                            else {
                                Return.add("noentry");
                            }
                        }
                    }
                    else {
                        Return.add("list");
                        Return.add("create");
                        Return.add("delete");
                        Return.add("tp");
                        Return.add("changeworld");
                        Return.add("spawn");
                        Return.add("setspawn");
                        Return.add("back");
                    }
                }
                else if (args[0].equalsIgnoreCase("mapimage")) {
                    if (args.length > 2) {
                        if (args[1].equalsIgnoreCase("new")) {
                            Return.add("filename");
                        }
                        else if (args[1].equalsIgnoreCase("get")) {
                            Return.add("0");
                        }
                        else if (args[1].equalsIgnoreCase("update") || args[1].equalsIgnoreCase("set")) {
                            if (args.length > 3) {
                                Return.add("filename");
                            }
                            else {
                                Return.add("0");
                            }
                        }
                    }
                    else {
                        Return.add("list");
                        Return.add("new");
                        Return.add("get");
                        Return.add("set");
                        Return.add("remove");
                        Return.add("update");
                    }
                }
                else if (args[0].equalsIgnoreCase("tell")) {
                    Return.add("$player");
                    Return.add("$uuid");
                    Return.add("$health");
                    Return.add("$food");
                    Return.add("$world");
                    Return.add("$biome");
                    Return.add("$exp");
                    Return.add("$level");
                    Return.add("$gamemode");
                    Return.add("$lastdamage");
                    Return.add("$locX , $locY , $locZ");
                    Return.add("$loc_highestY");
                    Return.add("$loc_pitch, $loc_yaw");
                    Return.add("$getaddress");
                    Return.add("$get_ip");
                    Return.add("$getdisplayname");
                    Return.add("$getplayerlistname");
                    Return.add("$canpickupitems");
                    Return.add("$getmaxhealth");
                    Return.add("$getallowflight");
                    Return.add("$gettotalexperience");
                    Return.add("$getexptolevel");
                    Return.add("$getexpcooldown");
                    Return.add("$rnd6 , $rnd64 ,$rnd100");
                    Return.add("$randomnumber%n%");
                    Return.add("$online");
                    Return.add("$ponline");
                    Return.add("$server-name");
                    Return.add("$server-motd");
                    Return.add("$oplist");
                    Return.add("$randomplayer");
                    Return.add("$todaydate");
                    Return.add("$wgregionname");
                    Return.add("$chatprefix , $chatsuffix , $primarygroup");
                    Return.add("$NoReplace (at the start of a line)");
                    Return.add("$iditeminhand");
                    Return.add("$iteminhand");
                    Return.add("$amount_iteminhand");
                    Return.add("$name_iteminhand");
                    Return.add("$iteminoffhand");
                    Return.add("$BCPlayerCount%servername%");
                    Return.add("$BCPlayerList%servername%");
                    Return.add("$GetPlayerByName%playername%");
                    Return.add("$GetRandomStringFromList%string1;string2;...3%");
                    Return.add("$PlayerData%Variable%");
                    Return.add("$PlayerDataFor%PlayerName%VarName%");
                    Return.add("$arg1 , $arg2 ... $arg9 , $multiargs");
                    Return.add("$money");
                    Return.add("$targetblockname");
                    Return.add("$time");
                    Return.add("$loc_direction");
                    Return.add("$location");
                    Return.add("$getbedlocation");
                    Return.add("$inventorysize");
                    Return.add("$nearestplayer");
                    Return.add("$world_time");
                    Return.add("$itemcustommodeldata");
                    Return.add("$mycmdregionname");
                }
                else if (args[0].equalsIgnoreCase("tellto") || args[0].equalsIgnoreCase("telltoast")) {
                    if (args.length > 2) {
                        Return.add("<message>");
                    }
                    else {
                        Return.add("<player_name>");
                    }
                }
                else if (args[0].equalsIgnoreCase("tellnear")) {
                    if (args.length > 2) {
                        Return.add("<message>");
                    }
                    else {
                        Return.add("<radius>");
                    }
                }
                else if (args[0].equalsIgnoreCase("btell")) {
                    Return.add("<broadcast_message>");
                }
                else if (args[0].equalsIgnoreCase("playeroptions")) {
                    if (args.length > 2) {
                        if (args[1].equalsIgnoreCase("playSound")) {
                            Sound[] values2;
                            for (int length4 = (values2 = Sound.values()).length, l = 0; l < length4; ++l) {
                                final Sound so = values2[l];
                                Return.add("A_SOUND_NAME:VOLUME:BYTE_DATA");
                                Return.add(so.name());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("playEffect")) {
                            Effect[] values3;
                            for (int length5 = (values3 = Effect.values()).length, n = 0; n < length5; ++n) {
                                final Effect fx = values3[n];
                                Return.add("A_EFFECT_NAME:INT_DATA");
                                Return.add(fx.name());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("spawnParticle")) {
                            Particle[] values4;
                            for (int length6 = (values4 = Particle.values()).length, n2 = 0; n2 < length6; ++n2) {
                                final Particle p = values4[n2];
                                Return.add("A_EFFECT_NAME:INT_DATA");
                                Return.add(p.name());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("addPotionEffect") || args[1].equalsIgnoreCase("removePotionEffect")) {
                            PotionEffectType[] values5;
                            for (int length7 = (values5 = PotionEffectType.values()).length, n3 = 0; n3 < length7; ++n3) {
                                final PotionEffectType pe = values5[n3];
                                Return.add("A_POTION_NAME:TIME_IN_TICKS:LEVEL");
                                Return.add(pe.getName());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("addEnchantment") || args[1].equalsIgnoreCase("removeEnchantment")) {
                            Enchantment[] values6;
                            for (int length8 = (values6 = Enchantment.values()).length, n4 = 0; n4 < length8; ++n4) {
                                final Enchantment ench = values6[n4];
                                Return.add("A_ENCHANTMENT_NAME:LEVEL");
                                Return.add(ench.getName());
                            }
                        }
                        else if (args[1].equalsIgnoreCase("spawnCustomFirework")) {
                            if (args.length > 3) {
                                if (args.length > 5) {
                                    Return.add("1");
                                    Return.add("2");
                                    Return.add("3");
                                }
                                else {
                                    Return.add("R,G,B");
                                    Return.add("255,0,0");
                                    Return.add("0,255,0");
                                    Return.add("0,0,255");
                                }
                            }
                            else {
                                Return.add("BALL");
                                Return.add("BALL_LARGE");
                                Return.add("BURST");
                                Return.add("CREEPER");
                                Return.add("STAR");
                            }
                        }
                        else {
                            Return.add("true");
                            Return.add("false");
                            Return.add("<message>");
                            Return.add("world_name:X:Y:Z");
                            Return.add("world_name:X:Y:Z:YAW:PITCH");
                            Return.add("MATERIAL_NAME:AMOUNT");
                            Return.add("MATERIAL_NAME:AMOUNT:ITEM_META:EnchantName;Level:DisplayName:Lores");
                            Return.add("IRON_CHESTPLATE:1:0::ItemName:Description");
                            Return.add("POTION_NAME:TIME_IN_TICKS:LEVEL");
                            Return.add("WITHDRAW_ITEMNAME:AMOUNT");
                            Return.add("WITHDRAW_ITEMNAME:AMOUNT:DISPLAY_NAME");
                            Return.add("EFFECT_NAME:INT_DATA");
                            Return.add("SOUND_NAME:VOLUME:BYTE_DATA");
                        }
                    }
                    else {
                        Return.add("setAllowFlight");
                        Return.add("setCanPickupItems");
                        Return.add("setCustomNameVisible");
                        Return.add("setCustomName");
                        Return.add("setDisplayName");
                        Return.add("setExhaustion");
                        Return.add("setExp");
                        Return.add("setFallDistance");
                        Return.add("setFireTicks");
                        Return.add("setFlying");
                        Return.add("setFlySpeed");
                        Return.add("setGameMode");
                        Return.add("setHealth");
                        Return.add("setFoodLevel");
                        Return.add("setLastDamage");
                        Return.add("setLevel");
                        Return.add("setMaxHealth");
                        Return.add("setMaximumAir");
                        Return.add("setNoDamageTicks");
                        Return.add("setOp");
                        Return.add("setPlayerListName");
                        Return.add("setRemainingAir");
                        Return.add("setSaturation");
                        Return.add("setSneaking");
                        Return.add("setSprinting");
                        Return.add("setTotalExperience");
                        Return.add("setWhitelisted");
                        Return.add("leaveVehicle");
                        Return.add("resetMaxHealth");
                        Return.add("closeInventory");
                        Return.add("clearInventory");
                        Return.add("giveExp");
                        Return.add("giveExpLevels");
                        Return.add("damage");
                        Return.add("kickPlayer");
                        Return.add("teleport");
                        Return.add("setBedSpawnLocation");
                        Return.add("setCompassTarget");
                        Return.add("setItemInHand");
                        Return.add("setItemInOffHand");
                        Return.add("setItemInHandDisplayedName");
                        Return.add("setItemInHandLore");
                        Return.add("addItem");
                        Return.add("removeItem");
                        Return.add("deleteSingleItem");
                        Return.add("deleteAllItems");
                        Return.add("withdrawItems");
                        Return.add("setBoots");
                        Return.add("setChestplate");
                        Return.add("setHelmet");
                        Return.add("setLeggings");
                        Return.add("setHeldItemSlot");
                        Return.add("setItemOnCursor");
                        Return.add("chat");
                        Return.add("sendMessage");
                        Return.add("playSound");
                        Return.add("playEffect");
                        Return.add("addPotionEffect");
                        Return.add("removePotionEffect");
                        Return.add("undoPattern");
                        Return.add("addEnchantment");
                        Return.add("removeEnchantment");
                        Return.add("addScoreboardTag");
                        Return.add("removeScoreboardTag");
                        Return.add("openInventory");
                        Return.add("openMerchant");
                        Return.add("openWorkbench");
                        Return.add("openEnchanting");
                        Return.add("setCursorOpenInventory");
                        Return.add("spawnFirework");
                        Return.add("spawnCustomFirework");
                        Return.add("spawnParticle");
                        Return.add("setWalkSpeed");
                        Return.add("setCustomModelData");
                        Return.add("setPlayerListHeader");
                        Return.add("setPlayerListFooter");
                        Return.add("sendHurtAnimation");
                        Return.add("setExpCooldown");
                    }
                }
            }
            else {
                Return.add("gui");
                Return.add("check");
                Return.add("list");
                Return.add("tell");
                Return.add("tellto");
                Return.add("tellnear");
                Return.add("telltoast");
                Return.add("btell");
                Return.add("tasks");
                Return.add("placeholders");
                Return.add("playeroptions");
                Return.add("hologram");
                Return.add("tasks");
                Return.add("opengui");
                Return.add("editcooldown");
                Return.add("mapimage");
                Return.add("region");
                Return.add("locations");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-reload")) {
            Return.add("commands");
            Return.add("holograms");
            Return.add("all");
        }
        else if (command.getName().equalsIgnoreCase("mycmd-blockset")) {
            if (args.length > 1) {
                if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("addleftclick") || args[0].equalsIgnoreCase("remove")) {
                    if (args.length > 1) {
                        Return.add("/command");
                        Return.add("$text$Example");
                    }
                }
                else if (args[0].equalsIgnoreCase("itemframe")) {
                    if (args.length > 2) {
                        Return.add("/command");
                        Return.add("$text$Example");
                    }
                    else {
                        Return.add("create");
                        Return.add("check");
                        Return.add("add");
                        Return.add("remove");
                    }
                }
            }
            else {
                Return.add("create");
                Return.add("check");
                Return.add("delete");
                Return.add("add");
                Return.add("remove");
                Return.add("switch");
                Return.add("blocklist");
                Return.add("manageblocks");
                Return.add("cancelevent");
                Return.add("itemframe");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-npcs")) {
            if (args.length > 1) {
                if (args.length > 2) {
                    if (args[0].equalsIgnoreCase("changetype")) {
                        Return.add("DESERT");
                        Return.add("JUNGLE");
                        Return.add("PLAINS");
                        Return.add("SAVANNA");
                        Return.add("SNOW");
                        Return.add("SWAMP");
                        Return.add("TAIGA");
                    }
                    else if (args[0].equalsIgnoreCase("changeprofession")) {
                        if (Main.FIX_113) {
                            Return.add("BLACKSMITH");
                            Return.add("BUTCHER");
                            Return.add("FARMER");
                            Return.add("LIBRARIAN");
                            Return.add("NITWIT");
                            Return.add("PRIEST");
                        }
                        else {
                            Return.add("NONE");
                            Villager.Profession[] values7;
                            for (int length9 = (values7 = Villager.Profession.values()).length, n5 = 0; n5 < length9; ++n5) {
                                final Villager.Profession prof = values7[n5];
                                Return.add(prof.name());
                            }
                        }
                    }
                    else if (args[0].equalsIgnoreCase("AI") || args[1].equalsIgnoreCase("collidable") || args[1].equalsIgnoreCase("glowing") || args[1].equalsIgnoreCase("silent")) {
                        Return.add("on");
                        Return.add("off");
                    }
                    else if (args[0].equalsIgnoreCase("age")) {
                        Return.add("baby");
                        Return.add("adult");
                    }
                    else if (args[0].equalsIgnoreCase("add")) {
                        Return.add("<command>");
                    }
                    else if (args[0].equalsIgnoreCase("remove")) {
                        Return.add("<command>");
                        Return.add("clearall");
                    }
                    else if (args[0].equalsIgnoreCase("changename")) {
                        Return.add("<name>");
                    }
                    else if (args[0].equalsIgnoreCase("equipment")) {
                        if (args.length > 3) {
                            Material[] values8;
                            for (int length10 = (values8 = Material.values()).length, n6 = 0; n6 < length10; ++n6) {
                                final Material m = values8[n6];
                                Return.add(m.name());
                            }
                        }
                        else {
                            Return.add("hand");
                            Return.add("helmet");
                            Return.add("chestplate");
                            Return.add("leggings");
                            Return.add("boots");
                        }
                    }
                    else if (args[0].equalsIgnoreCase("temptp")) {
                        if (args.length > 3) {
                            if (args.length > 4) {
                                if (args.length > 5) {
                                    if (args.length > 6) {
                                        if (args.length > 7) {
                                            Return.add("pitch");
                                        }
                                        else {
                                            Return.add("yaw");
                                        }
                                    }
                                    else {
                                        Return.add("z");
                                    }
                                }
                                else {
                                    Return.add("y");
                                }
                            }
                            else {
                                Return.add("x");
                            }
                        }
                        else {
                            for (final World world : Bukkit.getWorlds()) {
                                Return.add(world.getName());
                            }
                        }
                    }
                }
                else {
                    Return.add("1");
                    Return.add("2");
                    Return.add("3");
                }
            }
            else {
                Return.add("create");
                Return.add("check");
                Return.add("delete");
                Return.add("add");
                Return.add("remove");
                Return.add("changename");
                Return.add("changeprofession");
                Return.add("changetype");
                Return.add("AI");
                Return.add("collidable");
                Return.add("glowing");
                Return.add("silent");
                Return.add("age");
                Return.add("movehere");
                Return.add("temptp");
                Return.add("switch");
                Return.add("tpto");
                Return.add("entities");
                Return.add("respawnall");
                Return.add("equipment");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-scheduler")) {
            if (args.length > 1) {
                if (args.length > 2) {
                    if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove")) {
                        if (args.length > 3) {
                            if (args[2].equalsIgnoreCase("command")) {
                                Return.add("/command");
                            }
                            else if (args[2].equalsIgnoreCase("date")) {
                                Return.add("30 12 2020");
                            }
                            else if (args[2].equalsIgnoreCase("time")) {
                                Return.add("12:00");
                            }
                        }
                        else {
                            Return.add("command");
                            Return.add("date");
                            Return.add("time");
                        }
                    }
                }
                else if (args[0].equalsIgnoreCase("check") || args[0].equalsIgnoreCase("delete") || args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove")) {
                    final String[] schedulerlist = GenericCommandsCompletions.plugin.scheduler.getConfigurationSection("scheduler").getKeys(false).toArray(new String[0]);
                    String[] array3;
                    for (int length11 = (array3 = schedulerlist).length, n7 = 0; n7 < length11; ++n7) {
                        final String list_name = array3[n7];
                        Return.add(list_name);
                    }
                }
                else if (args[0].equalsIgnoreCase("create")) {
                    Return.add("insert_name_here");
                }
            }
            else {
                Return.add("run");
                Return.add("create");
                Return.add("check");
                Return.add("delete");
                Return.add("list");
                Return.add("add");
                Return.add("remove");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-itemset")) {
            if (args.length > 1) {
                if (args[0].equalsIgnoreCase("load")) {
                    final String[] items = Main.instance.itemsetconfig.getConfigurationSection("itemset").getKeys(false).toArray(new String[0]);
                    String[] array4;
                    for (int length12 = (array4 = items).length, n8 = 0; n8 < length12; ++n8) {
                        final String s2 = array4[n8];
                        Return.add(s2);
                    }
                }
            }
            else {
                Return.add("help");
                Return.add("on");
                Return.add("off");
                Return.add("reset");
                Return.add("load");
                Return.add("save");
                Return.add("remove");
                Return.add("list");
                Return.add("/command");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-playerdata")) {
            if (args.length > 1) {
                if (args[0].equalsIgnoreCase("list")) {
                    if (args.length > 2) {
                        if (args.length > 3) {
                            if (args.length > 4) {
                                Return.add("<content>");
                            }
                            else {
                                Return.add("<var_name>");
                                if (!SQLClass.SQL_USE) {
                                    for (final String s : PlayerDataUtilities.getConfigutationSectionList(args[2])) {
                                        Return.add(s);
                                    }
                                }
                            }
                        }
                        else {
                            for (final Player player : Bukkit.getOnlinePlayers()) {
                                Return.add(player.getName());
                            }
                        }
                    }
                    else {
                        Return.add("add");
                        Return.add("remove");
                    }
                }
                else if (args.length > 2) {
                    if (args.length > 3) {
                        Return.add("<new_content>");
                    }
                    else {
                        Return.add("<var_name>");
                        if (!SQLClass.SQL_USE) {
                            for (final String s : PlayerDataUtilities.getConfigutationSectionList(args[1])) {
                                Return.add(s);
                            }
                        }
                    }
                }
                else {
                    for (final Player player : Bukkit.getOnlinePlayers()) {
                        Return.add(player.getName());
                    }
                }
            }
            else {
                Return.add("check");
                Return.add("set");
                Return.add("add");
                Return.add("remove");
                Return.add("multiply");
                Return.add("divide");
                Return.add("removevariable");
                Return.add("deleteaccount<-");
                Return.add("info");
            }
        }
        else if (command.getName().equalsIgnoreCase("mycmd-edit")) {
            if (args.length == 2) {
                for (final String s : CmdEdit.ConfigOptionsString) {
                    Return.add(s);
                }
                for (final String s : CmdEdit.ConfigOptionsBoolean) {
                    Return.add(s);
                }
                for (final String s : CmdEdit.ConfigOptionsInteger) {
                    Return.add(s);
                }
                for (final String s : CmdEdit.ConfigOptionsArrayString) {
                    Return.add(s);
                }
            }
            else if (args.length > 2) {
                if (CmdEdit.ConfigOptionsBoolean.contains(args[1])) {
                    Return.add("true");
                    Return.add("false");
                }
                else if (CmdEdit.ConfigOptionsArrayString.contains(args[1])) {
                    if (args.length == 3) {
                        Return.add("add");
                        Return.add("clear");
                        Return.add("remove");
                        Return.add("<position>");
                        Return.add("1");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_commands")) {
                        Return.add("0:STONE:0:/help:Help:Description;Second Line");
                        Return.add("0:STONE<next>COBBLESTONE:0:/help:Title 1<next>Title2:Description;Second Line");
                        Return.add("0:ITEM:0:%openiconmenu%/anothercommand:T:D");
                        Return.add("0:ITEM:0:%stayopen%:T:D");
                        Return.add("0:ITEM:0:%close%:T:D");
                        final MyCommand mycmd = LoadCommands.returnCommandByName(args[0]);
                        if (mycmd != null) {
                            for (final String s2 : mycmd.getIconmenuCommands()) {
                                Return.add(s2);
                            }
                        }
                    }
                    else if (args[2].equalsIgnoreCase("scoreboard_text")) {
                        Return.add("0:Name");
                    }
                    else if (args[1].equalsIgnoreCase("allowed_worlds")) {
                        for (final World world : Bukkit.getWorlds()) {
                            Return.add(world.getName());
                        }
                    }
                    else if (args[1].equalsIgnoreCase("text")) {
                        Return.add("YourText");
                        Return.add("$delay$");
                        Return.add("$delay$<60>");
                        Return.add("$delay$YourText");
                        Return.add("%Repeat%10%Text");
                        Return.add("raw_message;hovermessage");
                        final MyCommand mycmd = LoadCommands.returnCommandByName(args[0]);
                        if (mycmd != null) {
                            for (final String s2 : mycmd.getText()) {
                                Return.add(s2);
                            }
                        }
                    }
                    else if (args[1].equalsIgnoreCase("runcmd") || args[1].equalsIgnoreCase("anvil_commands")) {
                        Return.add("/yourcommand");
                        Return.add("$arg1");
                        Return.add("$multiargs");
                        Return.add("$Script$");
                        Return.add("$delay$");
                        Return.add("$delay$/command");
                        Return.add("%PlayerOptions%");
                        Return.add("%Repeat%10%/command");
                        if (args[1].equalsIgnoreCase("runcmd")) {
                            final MyCommand mycmd = LoadCommands.returnCommandByName(args[0]);
                            if (mycmd != null) {
                                for (final String s2 : mycmd.getCommandsToRun()) {
                                    Return.add(s2);
                                }
                            }
                        }
                    }
                    else if (args[1].equalsIgnoreCase("pattern_material")) {
                        Return.add("X:OAK_PLANKS");
                    }
                    else if (args[1].equalsIgnoreCase("pattern")) {
                        Return.add("XOXOXOX");
                    }
                    else if (args[1].equalsIgnoreCase("merchant_items")) {
                        Return.add("ITEM_TO_SELL:AMOUNT<cost>ITEM_NEEDED:AMOUNT<max_uses>5");
                        Return.add("IRON_BLOCK:1<cost>EMERALD:1<cost>GOLD_INGOT:1");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_itemflags")) {
                        Return.add("HIDE_ATTRIBUTES");
                        Return.add("HIDE_DESTROYS");
                        Return.add("HIDE_ENCHANTS");
                        Return.add("HIDE_PLACED_ON");
                        Return.add("HIDE_POTION_EFFECTS");
                        Return.add("HIDE_UNBREAKABLE");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_options")) {
                        Return.add("ALLOW_RIGHT_CLICK");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_autofill")) {
                        Return.add("ITEM:DATENCHATED TRUE OR FALSE:TITLE:LORE");
                    }
                }
                else if (CmdEdit.ConfigOptionsInteger.contains(args[1])) {
                    if (args[1].equalsIgnoreCase("cost")) {
                        Return.add("0");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_size")) {
                        Return.add("9");
                        Return.add("18");
                        Return.add("27");
                        Return.add("36");
                        Return.add("45");
                        Return.add("54");
                        Return.add("63");
                    }
                    else {
                        Return.add("0");
                    }
                }
                else if (CmdEdit.ConfigOptionsString.contains(args[1])) {
                    if (args[1].equalsIgnoreCase("type")) {
                        for (final String s : CmdEdit.AllCommandsTypes) {
                            Return.add(s);
                        }
                    }
                    else if (args[1].equalsIgnoreCase("command")) {
                        for (final String cmd : Main.COMMANDS_NAME.keySet()) {
                            if (Main.COMMANDS_NAME.get(cmd).equalsIgnoreCase(args[0])) {
                                Return.add(cmd);
                                break;
                            }
                        }
                        Return.add("/newcommandname");
                    }
                    else if (args[1].equalsIgnoreCase("delaytimer_format")) {
                        Return.add("TICKS");
                        Return.add("SECONDS");
                    }
                    else if (args[1].equalsIgnoreCase("executefor")) {
                        for (final String s : CmdEdit.ExecuteForTypes) {
                            Return.add(s);
                        }
                    }
                    else if (args[1].equalsIgnoreCase("execute_mode")) {
                        for (final String s : CmdEdit.ExecuteModeTypes) {
                            Return.add(s);
                        }
                    }
                    else if (args[1].equalsIgnoreCase("itemcost")) {
                        Return.add("ITEM_NAME:AMOUNT");
                        Return.add("ITEM_1:AMOUNT_1;ITEM_2:AMOUNT_2");
                        Return.add("STONE:1");
                        Return.add("IRON_SWORD:1:ItemName");
                    }
                    else if (args[1].equalsIgnoreCase("permission-node")) {
                        Return.add("mypermission.node");
                    }
                    else if (args[1].equalsIgnoreCase("bar_color")) {
                        Return.add("BLUE");
                        Return.add("RED");
                        Return.add("GREEN");
                        Return.add("PINK");
                        Return.add("PURPLE");
                        Return.add("WHITE");
                        Return.add("YELLOW");
                    }
                    else if (args[1].equalsIgnoreCase("bar_flag")) {
                        Return.add("PLAY_BOSS_MUSIC");
                        Return.add("DARKEN_SKY");
                        Return.add("CREATE_FOG");
                    }
                    else if (args[1].equalsIgnoreCase("bar_style")) {
                        Return.add("SEGMENTED_6");
                        Return.add("SEGMENTED_10");
                        Return.add("SEGMENTED_12");
                        Return.add("SEGMENTED_20");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_mode")) {
                        Return.add("NORMAL");
                        Return.add("DYNAMIC");
                        Return.add("PLAYER_LIST");
                        Return.add("EFFECTS");
                    }
                    else if (args[1].equalsIgnoreCase("iconmenu_type")) {
                        Return.add("CHEST");
                        Return.add("ANVIL");
                        Return.add("BREWING");
                        Return.add("DISPENSER");
                        Return.add("DROPPER");
                        Return.add("ENCHANTING");
                        Return.add("ENDER_CHEST");
                        Return.add("FURNACE");
                        Return.add("HOPPER");
                        Return.add("PLAYER");
                        Return.add("WORKBENCH");
                    }
                    else if (args[1].equalsIgnoreCase("scoreboard_rendertype")) {
                        Return.add("INTEGER");
                        Return.add("HEARTS");
                    }
                    else if (args[1].equalsIgnoreCase("placeholders_replace_mode")) {
                        Return.add("NORMAL_MODE");
                        Return.add("ONLY_ARGUMENTS");
                        Return.add("NO_COLORCODE");
                        Return.add("ONLY_COLORCODE");
                        Return.add("ONLY_PLACEHOLDER_API");
                        Return.add("NO_CUSTOM_VARIABLES");
                        Return.add("NO_REPLACE");
                        Return.add("NO_PLACEHOLDER_API");
                    }
                    else if (args[1].equalsIgnoreCase("anvil_left_item")) {
                        Return.add("ITEM_NAME: AMOUNT : ENCHANTED true or false : lores ; line 2...");
                        Return.add("STONE:1:true:Write Here your lore;Line 2");
                    }
                    else if (args[1].equalsIgnoreCase("tab_completer_display_mode")) {
                        Return.add("SHOW_ALL");
                        Return.add("CHARACTER_BASED");
                    }
                    else if (args[1].equalsIgnoreCase("regex_pattern")) {
                        Return.add("^[-a-zA-Z0-9._]+");
                        Return.add("^[0-9]+");
                        Return.add("^[-a-zA-Z]+");
                    }
                    else {
                        Return.add("<YourTextHere>");
                    }
                }
            }
            else {
                Return.add("info");
                Return.add("examples");
                Return.add("remove");
                Return.add("autogenerate");
                Return.add("<command_name-or-ID>");
                for (final String s : Main.COMMANDS_NAME.values()) {
                    Return.add(s);
                }
            }
        }
        for (final String s : Return) {
            if (args.length > 0) {
                if (!s.toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
                    continue;
                }
                list.add(s);
            }
            else {
                if (!s.toLowerCase().startsWith(args[0].toLowerCase())) {
                    continue;
                }
                list.add(s);
            }
        }
        return list;
    }
}
