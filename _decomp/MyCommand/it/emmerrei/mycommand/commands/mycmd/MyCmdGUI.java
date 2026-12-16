// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.utilities.enums.CommandsType;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Iterator;
import it.emmerrei.mycommand.MyCommand;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import it.emmerrei.mycommand.LoadCommands;
import org.bukkit.event.inventory.InventoryType;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.command.CommandSender;
import java.util.List;
import it.emmerrei.mycommand.commands.CmdEdit;
import it.emmerrei.mycommand.utilities.anvilgui.AnvilGUI;
import org.bukkit.plugin.Plugin;
import org.bukkit.inventory.meta.ItemMeta;
import net.md_5.bungee.api.chat.BaseComponent;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.logging.Logger;
import it.emmerrei.mycommand.utilities.IconMenu;
import java.util.HashMap;

public class MyCmdGUI
{
    public static HashMap<String, IconMenu> menulist;
    static Logger log;
    
    static {
        MyCmdGUI.menulist = new HashMap<String, IconMenu>();
        MyCmdGUI.log = Logger.getLogger("Minecraft");
    }
    
    public static void Open_Book(final Player fp, final String content) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    final ItemStack libro = new ItemStack(Material.WRITTEN_BOOK, 1);
                    final BookMeta bm = (BookMeta)libro.getItemMeta();
                    bm.setAuthor("emmerrei");
                    bm.setTitle("Donate to MyCommand");
                    final BaseComponent[] bc = RawText.sendRaw(fp, content, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, true, false);
                    bm.spigot().addPage(new BaseComponent[][] { bc });
                    libro.setItemMeta((ItemMeta)bm);
                    fp.openBook(libro);
                }
                catch (final Exception ex) {}
            }
        }, 2L);
    }
    
    public static void OpenBackTheGUI(final Player fp) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (MyCmdGUI.menulist.containsKey(fp.getName())) {
                        MyCmdGUI.menulist.get(fp.getName()).open(fp);
                    }
                }
                catch (final Exception ex) {}
            }
        }, 2L);
    }
    
    public static void CreateAnvilGUI(final Player player, final String title, final String text_to_show, final String command) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    new AnvilGUI.Builder().onClick((slot, stateSnapshot) -> {
                        final Object val$command = command;
                        final Player player = stateSnapshot.getPlayer();
                        final String text = stateSnapshot.getText();
                        if (CmdEdit.ConfigOptionsInteger.contains(s.split(" ")[2])) {
                            final int input = 0;
                            try {
                                final int input2 = Integer.valueOf(text);
                                final String message = s.replace("$output", text);
                                player.chat(message);
                                AnvilGUI.Response.close();
                                MyCmdGUI.OpenBackTheGUI(player);
                                return AnvilGUI.Response.close();
                            }
                            catch (final NumberFormatException e1) {
                                return AnvilGUI.Response.text("§cThis field must be a number!");
                            }
                        }
                        final String message2 = s.replace("$output", text);
                        player.chat(message2);
                        MyCmdGUI.OpenBackTheGUI(player);
                        return AnvilGUI.Response.close();
                    }).text(text_to_show).itemLeft(new ItemStack(Material.IRON_SWORD)).itemRight(new ItemStack(Material.IRON_SWORD)).title(title).plugin((Plugin)Main.instance).open(player);
                }
                catch (final Exception ex) {}
            }
        }, 2L);
    }
    
    public static boolean Run(final CommandSender sender, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (player == null) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.DENY_CONSOLE_EXECUTION);
            return false;
        }
        if (!Main.instance.checkPermissions(player, "mycommand.gui")) {
            sender.sendMessage(Language.NO_PERMISSIONS);
            return false;
        }
        if (MyCmdGUI.menulist.containsKey(player.getName())) {
            MyCmdGUI.menulist.get(player.getName()).destroy();
            MyCmdGUI.menulist.remove(player.getName());
        }
        final Player fp = player;
        String title = "§aM§2y§n§6C§eo§dm§5m§4a§cn§6d §r§o§3by §ce§6mm§ce§5rr§ce§4i    §ev§o" + Main.PLUGIN_VERSION;
        if (Main.FIX_FOR_VERY_OLDS_VERSION) {
            title = "§6§oMyCommand §3v§3" + Main.PLUGIN_VERSION;
        }
        final IconMenu GUIMenu = new IconMenu(title, fp.getName(), 45, InventoryType.CHEST, false, new IconMenu.OptionClickEventHandler() {
            @Override
            public void onOptionClick(final IconMenu.OptionClickEvent event) {
                if (event.getName().startsWith("LIST")) {
                    MyCmdGUI.UpdatePages(fp, 1);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("OPEN_BOOK")) {
                    final String content = event.getName().split("<>")[1];
                    MyCmdGUI.Open_Book(fp, content);
                    event.setWillClose(true);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("OPEN_ANVIL")) {
                    final String title = event.getName().split("<>")[1];
                    final String text = event.getName().split("<>")[2];
                    final String command = event.getName().split("<>")[3];
                    MyCmdGUI.CreateAnvilGUI(fp, title, text, command);
                    event.setWillClose(true);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("CHANGE_PAGE")) {
                    final String newpage = event.getName().split(":")[1];
                    MyCmdGUI.UpdatePages(fp, Integer.valueOf(newpage));
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().equalsIgnoreCase("MAIN_MENU")) {
                    MyCmdGUI.MainMenu(fp, false);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().equalsIgnoreCase("MAIN_MENU_2")) {
                    MyCmdGUI.MainMenu_SubMenu(fp);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().equalsIgnoreCase("RELOAD")) {
                    fp.performCommand("mycmd-reload commands");
                    event.setWillClose(true);
                    event.setWillDestroy(true);
                }
                else if (event.getName().startsWith("COMMAND_ACTIONS")) {
                    final String CommandName = event.getName().split(":")[1];
                    MyCmdGUI.CommandActions(fp, CommandName);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("CHECK_COMMANDS")) {
                    final String CommandName = event.getName().split(":")[1];
                    MyCmdGUI.CheckInsideACommand(fp, CommandName);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("EDIT")) {
                    final String Command = event.getName().split("<>")[1];
                    final String Field = event.getName().split("<>")[2];
                    final String StringContent = event.getName().split("<>")[3];
                    MyCmdGUI.EditCommand(fp, Command, Field, StringContent);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("RAW_TEXT")) {
                    final String Command = event.getName().split("<>")[1];
                    if (Main.RUNNING_ON_SPIGOT) {
                        RawText.sendRaw(fp, Command, ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    }
                    else {
                        fp.sendMessage("§cBukkit-based servers aren't supported.");
                    }
                    event.setWillClose(true);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("$RUN_COMMAND$")) {
                    final String cmd = event.getName().replace("$RUN_COMMAND$", "");
                    fp.chat(cmd);
                    event.setWillClose(true);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("$RUN_COMMAND_STAY_OPEN$")) {
                    final String cmd = event.getName().replace("$RUN_COMMAND_STAY_OPEN$", "");
                    fp.chat(cmd);
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("STAY_OPEN")) {
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
                else if (event.getName().startsWith("CLOSE")) {
                    event.setWillClose(true);
                    event.setWillDestroy(true);
                }
                else {
                    event.setWillClose(false);
                    event.setWillDestroy(false);
                }
            }
        }, (Plugin)Main.instance);
        MyCmdGUI.menulist.put(player.getName(), GUIMenu);
        MainMenu(player, true);
        GUIMenu.open(player);
        return true;
    }
    
    public static boolean MainMenu(final Player player, final boolean start) {
        ClearPositions(player);
        Material list_mat = Material.COMPASS;
        if (!Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            list_mat = Material.END_CRYSTAL;
        }
        MyCmdGUI.menulist.get(player.getName()).setOption(11, new ItemStack(list_mat), "LIST", "§b§lShow all the §3§l" + LoadCommands.Plugin_Commands.size() + " §b§lcreated commands", "", "§aNavigate through all the", "§acreated commands", "");
        MyCmdGUI.menulist.get(player.getName()).setOption(13, new ItemStack(Material.ENDER_CHEST), "MAIN_MENU_2", "§c§lMyCommand Features", "", "§eHere you can find all", "§ethe shortcuts of", "§6MyCommand", "");
        MyCmdGUI.menulist.get(player.getName()).setOption(15, new ItemStack(Material.PAINTING), "RELOAD", "§4§lReload", "", "§aClick here to", "§areload the §2command files.", "");
        MyCmdGUI.menulist.get(player.getName()).setOption(31, new ItemStack(Material.BOOK), "RAW_TEXT<>$OPEN_URL$&6Click here to open the documentation of §eMyCommand;&eClick to open;https://dev.bukkit.org/projects/mycommand/pages/getstarted", "§6§oDocumentation", "", "§aGo on the bukkitdev", "§adocumentation pages.", "");
        final ItemStack dis = new ItemStack(Material.GOLD_BLOCK);
        final ItemMeta im = dis.getItemMeta();
        im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        im.addEnchant(Enchantment.FIRE_ASPECT, 1, true);
        dis.setItemMeta(im);
        if (Main.BOOK_COMMAND_TYPE_SUPPORTED) {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, dis, "OPEN_BOOK<> &a&lM &2&ly &6&lC &e&lo &d&lm &5&lm &4&la &c&ln &6&ld\n\n         &3&lv&b&l" + Main.PLUGIN_VERSION + "\n\n     &8&lby &c&le&6&lmm&c&le&5&lrr&c&le&4&li  \n\n\n\n\n\n;&6You're running MyCommand!<and>$OPEN_URL$    &6&l&nClick here to\n        &6&l&nDONATE;&eThank You!;https://www.paypal.me/emmerrei", "§eDonate to Mycommand", "", "§6Show your appreciation", "§6donating something to", "§6the developer :D", "");
        }
        else {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, dis, "RAW_TEXT<>$OPEN_URL$&6Click here to donate to MyCommand!;&eClick and go;https://www.paypal.me/emmerrei", "§eDonate to Mycommand", "", "§6Show your appreciation", "§6donating something to", "§6the developer :D", "");
        }
        MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.BARRIER), "CLOSE", "§cClose this menu", "", "§cGoodbye!", "");
        if (!start) {
            MyCmdGUI.menulist.get(player.getName()).update(player);
        }
        return true;
    }
    
    public static boolean MainMenu_SubMenu(final Player player) {
        ClearPositions(player);
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            final ItemStack Itemset = new ItemStack(Material.getMaterial("DIAMOND_SWORD"), 1);
            final ItemMeta im = Itemset.getItemMeta();
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
            Itemset.setItemMeta(im);
            MyCmdGUI.menulist.get(player.getName()).setOption(0, new ItemStack(Material.getMaterial("NAME_TAG")), "RAW_TEXT<>§eMyCommand §6> §8[§3TELL§8];&eSuggest the /mycmd tell command;/mycmd tell <and> §8[§3TELL_TO§8];&eSuggest the /mycmd tellto command;/mycmd tellto <and> §8[§3BTELL§8];&eSuggest the /mycmd btell command;/mycmd btell ;/mycmd tellto <and> §8[§3TELLNEAR§8];&eSuggest the /mycmd tellnear command;/mycmd tellnear ", "§1§lMessaging commands", "", "§etell > §dTest syntax with a message to you", "§etellto > §dText to a specific player", "§ebtell > §dBroadcast a message to all players", "§ebtellnear > §dBroadcast a message to all nearby players", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(1, new ItemStack(Material.getMaterial("STONE")), "RAW_TEXT<>§eMyCommand §6> §8[§3PLAYER_OPTIONS§8];&eSuggest the /mycmd playeroptions command;/mycmd playeroptions ", "§b§lPlayerOptions", "", "§6Test and debug", "§6functions with command", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(2, new ItemStack(Material.getMaterial("SKULL_ITEM"), 1, (short)3), "$RUN_COMMAND$/mycmd-runas", "§c§lSudo functions", "", "§aRun commands as somebody else", "§athe console, or team or tag groups.");
            MyCmdGUI.menulist.get(player.getName()).setOption(7, new ItemStack(Material.getMaterial("LAVA_BUCKET")), "$RUN_COMMAND$/mycmd-variables", "§b§lVariables", "", "§7Create and manage", "§7global variables/custom placeholder", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(8, new ItemStack(Material.getMaterial("ENDER_CHEST")), "$RUN_COMMAND$/mycmd-playerdata", "§9§lPlayerData", "", "§bCreate and manage custom", "§bplayer database to store", "§bany value you want", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(18, new ItemStack(Material.getMaterial("STAINED_GLASS"), 1, (short)3), "$RUN_COMMAND$/mycmd hologram", "§b§lHolograms", "", "§dRun commands through §5Holograms", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(19, new ItemStack(Material.getMaterial("EMERALD")), "$RUN_COMMAND$/mycmd-npcs", "§b§lNPC's features", "", "§4Create §cNPC's", "§4and run commands through them.", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(20, new ItemStack(Material.getMaterial("EMERALD_BLOCK")), "$RUN_COMMAND$/mycmd-blockset", "§b§lBlockSet", "", "§eRun command's through blocks", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(21, Itemset, "$RUN_COMMAND$/mycmd-itemset", "§b§lItemSet", "", "§9Run command's through item in hand", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(22, new ItemStack(Material.getMaterial("SIGN")), "$RUN_COMMAND$/mycmd-signset", "§b§lSignSet", "", "§bCreate a list of commands to be executed", "§bin §8[§aMYCMD§8]§b sign", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(23, new ItemStack(Material.getMaterial("WATCH")), "$RUN_COMMAND$/mycmd-scheduler", "§b§lScheduler", "", "§7Program when to run a command", "§8(Old feature§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(24, new ItemStack(Material.getMaterial("BOOK")), "$RUN_COMMAND$/mycmd books", "§bBooks", "", "§9Create books from existing commands", "§8(Old feature§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(25, new ItemStack(Material.getMaterial("STRING")), "$RUN_COMMAND$/mycmd placeholders", "§ePlaceholders", "", "§9Show a list of available", "§9placeholders", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(35, new ItemStack(Material.getMaterial("MAGMA_CREAM")), "$RUN_COMMAND$/mycmd editcooldown", "§eCooldown and Warmup", "", "§bManage on-going", "§bcooldown's and warmup applied", "§bto a command by MyCommand", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(34, new ItemStack(Material.getMaterial("MAGMA_CREAM")), "$RUN_COMMAND$/mycmd tasks", "§eTasks", "", "§3Manage on-going §5tasks", "§8(RUN_COMMAND_TASK§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "MAIN_MENU", "§7Return to the main menu", "", "§8 (§7Click to go§8)");
            MyCmdGUI.menulist.get(player.getName()).setOption(40, new ItemStack(Material.getMaterial("BEACON")), "STAY_OPEN", "§aMinecraft Color codes", "", "§11 §22 §33 §44 §55 §66 §77 §88 §99 §00 §aa §bb §cc §dd §ee §ff", "§nn§r §mm§r §ll§r §oo§r");
            MyCmdGUI.menulist.get(player.getName()).setOption(42, new ItemStack(Material.COMPASS), "$RUN_COMMAND$/mycmd compass", "§cPlayer Tracker", "", "§eTrack the nearest player", "§8(§e300block radius§8)");
            MyCmdGUI.menulist.get(player.getName()).setOption(43, new ItemStack(Material.getMaterial("FIREWORK_CHARGE")), "$RUN_COMMAND$/mycmd firework", "§cSpawn a random firework", "", "§e????? *Boom*", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.getMaterial("GOLDEN_APPLE")), "$RUN_COMMAND$/mycmd bungee", "§3§lMyCommand Bungee Bridge", "", "§6MyCommand for BungeeCord", "§6Install BMyCmd to use", "§6those functions");
        }
        else {
            final ItemStack Itemset = new ItemStack(Material.DIAMOND_SWORD, 1);
            final ItemMeta im = Itemset.getItemMeta();
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
            Itemset.setItemMeta(im);
            MyCmdGUI.menulist.get(player.getName()).setOption(0, new ItemStack(Material.BELL), "RAW_TEXT<>§eMyCommand §6> §8[§3TELL§8];&eSuggest the /mycmd tell command;/mycmd tell <and> §8[§3TELL_TO§8];&eSuggest the /mycmd tellto command;/mycmd tellto <and> §8[§3BTELL§8];&eSuggest the /mycmd btell command;/mycmd btell ;/mycmd tellto <and> §8[§3TELLNEAR§8];&eSuggest the /mycmd tellnear command;/mycmd tellnear ", "§1§lMessaging commands", "", "§etell > §dTest syntax with a message to you", "§etellto > §dText to a specific player", "§ebtell > §dBroadcast a message to all players", "§ebtellnear > §dBroadcast a message to all nearby players", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(1, new ItemStack(Material.PISTON), "RAW_TEXT<>§eMyCommand §6> §8[§3PLAYER_OPTIONS§8];&eSuggest the /mycmd playeroptions command;/mycmd playeroptions ", "§b§lPlayerOptions", "", "§6Test and debug", "§6functions with command", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(2, new ItemStack(Material.PLAYER_HEAD), "$RUN_COMMAND$/mycmd-runas", "§c§lSudo functions", "", "§aRun commands as somebody else", "§athe console, or team or tag groups.");
            MyCmdGUI.menulist.get(player.getName()).setOption(7, new ItemStack(Material.LAVA_BUCKET), "$RUN_COMMAND$/mycmd-variables", "§b§lVariables", "", "§7Create and manage", "§7global variables/custom placeholder", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(8, new ItemStack(Material.ENDER_CHEST), "$RUN_COMMAND$/mycmd-playerdata", "§9§lPlayerData", "", "§bCreate and manage custom", "§bplayer database to store", "§bany value you want", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(18, new ItemStack(Material.LIGHT_BLUE_STAINED_GLASS), "$RUN_COMMAND$/mycmd hologram", "§b§lHolograms", "", "§dRun commands through §5Holograms", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(19, new ItemStack(Material.CREEPER_HEAD), "$RUN_COMMAND$/mycmd-npcs", "§b§lNPC's features", "", "§4Create §cNPC's", "§4and run commands through them.", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(20, new ItemStack(Material.EMERALD_BLOCK), "$RUN_COMMAND$/mycmd-blockset", "§b§lBlockSet", "", "§eRun command's through blocks", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(21, Itemset, "$RUN_COMMAND$/mycmd-itemset", "§b§lItemSet", "", "§9Run command's through item in hand", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(22, new ItemStack(Material.OAK_SIGN), "$RUN_COMMAND$/mycmd-signset", "§b§lSignSet", "", "§bCreate a list of commands to be executed", "§bin §8[§aMYCMD§8]§b sign", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(23, new ItemStack(Material.CLOCK), "$RUN_COMMAND$/mycmd-scheduler", "§b§lScheduler", "", "§7Program when to run a command", "§8(Old feature§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(24, new ItemStack(Material.BOOK), "$RUN_COMMAND$/mycmd books", "§bBooks", "", "§9Create books from existing commands", "§8(Old feature§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(25, new ItemStack(Material.COMPOSTER), "$RUN_COMMAND$/mycmd placeholders", "§ePlaceholders", "", "§9Show a list of available", "§9placeholders", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(35, new ItemStack(Material.MAGMA_CREAM), "$RUN_COMMAND$/mycmd editcooldown", "§eCooldown and Warmup", "", "§bManage on-going", "§bcooldown's and warmup applied", "§bto a command by MyCommand", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(34, new ItemStack(Material.BREWING_STAND), "$RUN_COMMAND$/mycmd tasks", "§eTasks", "", "§3Manage on-going §5tasks", "§8(RUN_COMMAND_TASK§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.OAK_DOOR), "MAIN_MENU", "§7Return to the main menu", "", "§8 (§7Click to go§8)");
            MyCmdGUI.menulist.get(player.getName()).setOption(40, new ItemStack(Material.LIME_GLAZED_TERRACOTTA), "STAY_OPEN", "§aMinecraft Color codes", "", "§11 §22 §33 §44 §55 §66 §77 §88 §99 §00 §aa §bb §cc §dd §ee §ff", "§nn§r §mm§r §ll§r §oo§r");
            MyCmdGUI.menulist.get(player.getName()).setOption(42, new ItemStack(Material.COMPASS), "$RUN_COMMAND$/mycmd compass", "§cPlayer Tracker", "", "§eTrack the nearest player", "§8(§e300block radius§8)");
            MyCmdGUI.menulist.get(player.getName()).setOption(43, new ItemStack(Material.FIREWORK_ROCKET), "$RUN_COMMAND$/mycmd firework", "§cSpawn a random firework", "", "§e????? *Boom*", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.HONEYCOMB), "$RUN_COMMAND$/mycmd bungee", "§3§lMyCommand Bungee Bridge", "", "§6MyCommand for BungeeCord", "§6Install BMyCmd to use", "§6those functions");
        }
        MyCmdGUI.menulist.get(player.getName()).update(player);
        return true;
    }
    
    public static void ClearPositions(final Player player) {
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            for (int i = 0; i <= 44; ++i) {
                MyCmdGUI.menulist.get(player.getName()).setOption(i, new ItemStack(Material.AIR, 0), "", "", new String[0]);
            }
        }
        else {
            final ItemStack Itemset = new ItemStack(Material.BLACK_STAINED_GLASS_PANE, 1);
            final ItemMeta im = Itemset.getItemMeta();
            im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ATTRIBUTES });
            Itemset.setItemMeta(im);
            for (int j = 0; j <= 44; ++j) {
                MyCmdGUI.menulist.get(player.getName()).setOption(j, Itemset, " ", " ", new String[0]);
            }
        }
    }
    
    public static void CommandActions(final Player player, final String CommandName) {
        ClearPositions(player);
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getName().equalsIgnoreCase(CommandName)) {
                if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                    MyCmdGUI.menulist.get(player.getName()).setOption(11, new ItemStack(Material.getMaterial("WOOL"), 1, (short)13), "$RUN_COMMAND$" + mycmd.getCommand(), "§aRun this command", "", "§bCommand : §3" + mycmd.getCommand(), "", "§8 (§7Click to run§8)", "");
                    MyCmdGUI.menulist.get(player.getName()).setOption(13, new ItemStack(Material.getMaterial("WOOL"), 1, (short)6), "RAW_TEXT<>&6MyCommand > §eClick here to suggest the command;&8Click here;" + mycmd.getCommand(), "§eSuggest the command in the chat", "", "§bCommand : §3" + mycmd.getCommand(), "", "§8 (§7Click to run§8)", "");
                    MyCmdGUI.menulist.get(player.getName()).setOption(15, new ItemStack(Material.getMaterial("BOOK")), "CHECK_COMMANDS:" + mycmd.getName(), "§aManage the command", "", "§8Give a look at the code.", "§8and modify it.", "", "§8(§7Click to run§8)", "");
                    break;
                }
                MyCmdGUI.menulist.get(player.getName()).setOption(11, new ItemStack(Material.CHAIN_COMMAND_BLOCK), "$RUN_COMMAND$" + mycmd.getCommand(), "§aRun this command", "", "§bCommand : §3" + mycmd.getCommand(), "", "§8 (§7Click to run§8)", "");
                MyCmdGUI.menulist.get(player.getName()).setOption(13, new ItemStack(Material.COMMAND_BLOCK), "RAW_TEXT<>&6MyCommand > §eClick here to suggest the command;&8Click here;" + mycmd.getCommand(), "§eSuggest the command in the chat", "", "§bCommand : §3" + mycmd.getCommand(), "", "§8 (§7Click to run§8)", "");
                MyCmdGUI.menulist.get(player.getName()).setOption(15, new ItemStack(Material.WRITTEN_BOOK), "CHECK_COMMANDS:" + mycmd.getName(), "§aManage the command", "", "§8Give a look at the code.", "§8and modify it.", "", "§8(§7Click to run§8)", "");
                break;
            }
        }
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "CHANGE_PAGE:1", "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
        }
        else {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.OAK_DOOR), "CHANGE_PAGE:1", "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
        }
        MyCmdGUI.menulist.get(player.getName()).update(player);
    }
    
    public static void EditCommand(final Player player, final String CommandName, final String Field, final String oldStringContent) {
        ClearPositions(player);
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getName().equalsIgnoreCase(CommandName)) {
                MyCmdGUI.menulist.get(player.getName()).setOption(13, new ItemStack(Material.WRITTEN_BOOK), "RAW_TEXT<>&6Click here to edit the command : §e " + CommandName + ";&eClick and go;/mycmd-edit " + CommandName + " " + Field + " ", "§fGo to mycmd-edit", "", "§eEdit this parameter in the chat", "");
                if (CmdEdit.ConfigOptionsArrayString.contains(Field) || CmdEdit.ConfigOptionsString.contains(Field) || CmdEdit.ConfigOptionsInteger.contains(Field) || CmdEdit.ConfigOptionsBoolean.contains(Field)) {
                    if (CmdEdit.ConfigOptionsArrayString.contains(Field)) {
                        MyCmdGUI.menulist.get(player.getName()).setOption(29, new ItemStack(Material.ANVIL), "OPEN_ANVIL<>&eAdd line to §6" + Field + " §e<>text to add<>/mycmd-edit " + CommandName + " " + Field + " add $output", "§2§l+ §aAdd a line", "", "§eEdit this parameter in the", "§6AnvilGUI style");
                        MyCmdGUI.menulist.get(player.getName()).setOption(33, new ItemStack(Material.ANVIL), "OPEN_ANVIL<>&eAdd line to §6" + Field + " §e<>text to remove<>/mycmd-edit " + CommandName + " " + Field + " remove $output", "§c§l- §4Remove line", "", "§eEdit this parameter in the", "§6AnvilGUI style");
                    }
                    else if (CmdEdit.ConfigOptionsString.contains(Field) || CmdEdit.ConfigOptionsInteger.contains(Field)) {
                        MyCmdGUI.menulist.get(player.getName()).setOption(22, new ItemStack(Material.ANVIL), "OPEN_ANVIL<>§eEditing the §6" + Field + " §e<>" + oldStringContent + "<>/mycmd-edit " + CommandName + " " + Field + " $output", "Open AnvilGUI", "", "§eEdit this parameter in the", "§6AnvilGUI style");
                    }
                    else {
                        if (!CmdEdit.ConfigOptionsBoolean.contains(Field)) {
                            continue;
                        }
                        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                            MyCmdGUI.menulist.get(player.getName()).setOption(29, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "$RUN_COMMAND_STAY_OPEN$/mycmd-edit " + CommandName + " " + Field + " false", "§cSet §4false", "", "§cSet " + Field + " to §lfalse", "");
                            MyCmdGUI.menulist.get(player.getName()).setOption(33, new ItemStack(Material.getMaterial("WOOL"), 1, (short)13), "$RUN_COMMAND_STAY_OPEN$/mycmd-edit " + CommandName + " " + Field + " true", "§aSet §2true", "", "§aSet " + Field + " to §ltrue", "");
                        }
                        else {
                            MyCmdGUI.menulist.get(player.getName()).setOption(29, new ItemStack(Material.RED_WOOL), "$RUN_COMMAND_STAY_OPEN$/mycmd-edit " + CommandName + " " + Field + " false", "§cSet §4false", "", "§cSet " + Field + " to §lfalse", "");
                            MyCmdGUI.menulist.get(player.getName()).setOption(33, new ItemStack(Material.GREEN_WOOL), "$RUN_COMMAND_STAY_OPEN$/mycmd-edit " + CommandName + " " + Field + " true", "§aSet §2true", "", "§aSet " + Field + " to §ltrue", "");
                        }
                    }
                }
                else {
                    MyCmdGUI.menulist.get(player.getName()).setOption(13, new ItemStack(Material.BARRIER), "STAY_OPEN", "§cInvalid Field", "", "§cNothing to do", "");
                }
            }
        }
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "CHECK_COMMANDS:" + CommandName, "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
        }
        else {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.OAK_DOOR), "CHECK_COMMANDS:" + CommandName, "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
        }
        MyCmdGUI.menulist.get(player.getName()).update(player);
    }
    
    public static void CheckInsideACommand(final Player player, final String CommandName) {
        ClearPositions(player);
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (mycmd.getName().equalsIgnoreCase(CommandName)) {
                ItemStack ISMain = new ItemStack(Material.AIR);
                if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                    ISMain = new ItemStack(Material.STONE);
                }
                else {
                    ISMain = new ItemStack(Material.CHAIN_COMMAND_BLOCK);
                }
                final ItemMeta im = ISMain.getItemMeta();
                im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                im.addEnchant(Enchantment.FIRE_ASPECT, 1, true);
                ISMain.setItemMeta(im);
                MyCmdGUI.menulist.get(player.getName()).setOption(0, ISMain, "STAY_OPEN", "§aYou're watching the command : ", "§3Name : §b" + mycmd.getName(), "§3situated in the command file", "§b" + mycmd.getFileName());
                final String[] command_fields = Main.instance.commands_Configuration.get(mycmd.getFileName()).getConfigurationSection(mycmd.getName()).getKeys(false).toArray(new String[0]);
                int index = 1;
                String[] array;
                for (int length = (array = command_fields).length, j = 0; j < length; ++j) {
                    final String cf = array[j];
                    final Material m = GetIconByField(cf);
                    if (CmdEdit.ConfigOptionsArrayString.contains(cf)) {
                        final List<String> al = Main.instance.commands_Configuration.get(mycmd.getFileName()).getStringList(String.valueOf(mycmd.getName()) + "." + cf);
                        if (!al.isEmpty()) {
                            final String[] description = new String[al.size() + 3];
                            description[0] = "§b" + cf + " lines : §3" + al.size();
                            description[1] = "";
                            int i = 2;
                            for (String s : al) {
                                if (s.length() > 60) {
                                    s = s.substring(0, 60);
                                    s = String.valueOf(s) + "...";
                                }
                                description[i] = " §8- §7" + s;
                                ++i;
                            }
                            description[i] = "";
                            MyCmdGUI.menulist.get(player.getName()).setOption(index, new ItemStack(m), "EDIT<>" + mycmd.getName() + "<>" + cf + "<>array_here", cf, description);
                        }
                    }
                    else if (CmdEdit.ConfigOptionsString.contains(cf) || CmdEdit.ConfigOptionsInteger.contains(cf) || CmdEdit.ConfigOptionsBoolean.contains(cf)) {
                        final String content = Main.instance.commands_Configuration.get(mycmd.getFileName()).getString(String.valueOf(mycmd.getName()) + "." + cf);
                        MyCmdGUI.menulist.get(player.getName()).setOption(index, new ItemStack(m), "EDIT<>" + mycmd.getName() + "<>" + cf + "<>" + content, cf, "", "§3" + content, "");
                    }
                    else {
                        MyCmdGUI.menulist.get(player.getName()).setOption(index, new ItemStack(Material.BARRIER), "EDIT<>" + mycmd.getName() + "<>" + cf + "<>", "§cINVALID : " + cf, "", "§cInvalid command field", "");
                    }
                    if (index > 35) {
                        break;
                    }
                    ++index;
                }
                break;
            }
        }
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "COMMAND_ACTIONS:" + CommandName, "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(40, new ItemStack(Material.getMaterial("WOOL"), 1, (short)4), "RAW_TEXT<>&6Click here to edit the command : §e " + CommandName + ";&eClick and go;/mycmd-edit " + CommandName + " ", "§fAdd a new command field", "", "§eAdd a new command field", "§eediting this command in the gamechat", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.getMaterial("WOOL"), 1, (short)13), "$RUN_COMMAND$/mycmd check " + CommandName, "§aExpand", "§aShow the parameters", "§ain the gamechat", "", "§8 (§7Click to go§8)");
        }
        else {
            MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.OAK_DOOR), "COMMAND_ACTIONS:" + CommandName, "§7Return to the previous menu", "", "§8 (§7Click to go§8)", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(40, new ItemStack(Material.WRITTEN_BOOK), "RAW_TEXT<>&6Click here to edit the command : §e " + CommandName + ";&eClick and go;/mycmd-edit " + CommandName + " ", "§fAdd a new command field", "", "§eAdd a new command field", "§eediting this command in the gamechat", "");
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.GREEN_WOOL), "$RUN_COMMAND$/mycmd check " + CommandName, "§aExpand", "§aShow the parameters", "§ain the gamechat", "", "§8 (§7Click to go§8)");
        }
        MyCmdGUI.menulist.get(player.getName()).update(player);
    }
    
    public static boolean UpdatePages(final Player player, final int page) {
        ClearPositions(player);
        boolean pageempty = true;
        int valoreint = 0;
        int valoreintiniziale = 0;
        int valoreintfinale = 0;
        int valorepag = 1;
        try {
            if (page > 1) {
                valoreint = page;
                valoreintfinale = valoreint * 36;
                valoreintiniziale = valoreintfinale - 36;
                valorepag = valoreint + 1;
            }
            else {
                valoreintfinale = 36;
                valoreintiniziale = 0;
                valorepag = 2;
            }
        }
        catch (final NumberFormatException e) {
            return false;
        }
        int indice = 1;
        int pos = 0;
        for (final MyCommand mycmd : LoadCommands.Plugin_Commands) {
            if (indice > valoreintiniziale) {
                if (pageempty) {
                    pageempty = false;
                }
                final Material mt = GetIconByType(mycmd.getTypes());
                final ItemStack is = new ItemStack(mt);
                if (mycmd.isRegistered()) {
                    final ItemMeta im = is.getItemMeta();
                    im.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
                    im.addEnchant(Enchantment.FIRE_ASPECT, 1, true);
                    is.setItemMeta(im);
                }
                MyCmdGUI.menulist.get(player.getName()).setOption(pos, is, "COMMAND_ACTIONS:" + mycmd.getName(), "§7§l" + indice + "§8: §f§l" + mycmd.getName(), "", "§bCommand : §3" + mycmd.getCommand(), "§bType(s) : §3" + mycmd.getTypes().toString(), "", "§bSource : §7" + mycmd.getFileName(), "", "§8 (§7Click for more info§8)", "");
                ++pos;
            }
            if (++indice > valoreintfinale) {
                break;
            }
        }
        if (page == 1) {
            if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "MAIN_MENU", "§7Return to the main menu", "", "§8 (§7Click to go§8)");
            }
            else {
                MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.OAK_DOOR), "MAIN_MENU", "§7Return to the main menu", "", "§8 (§7Click to go§8)");
            }
        }
        else {
            final int previouspage = valorepag - 2;
            if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
                MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.getMaterial("WOOL"), 1, (short)14), "CHANGE_PAGE:" + previouspage, "§7Go to the previous page : §3" + previouspage, "", "§8 (§7Click to go§8)");
            }
            else {
                MyCmdGUI.menulist.get(player.getName()).setOption(36, new ItemStack(Material.RED_WOOL), "CHANGE_PAGE:" + previouspage, "§7Go to the previous page : §3" + previouspage, "", "§8 (§7Click to go§8)");
            }
        }
        if (pageempty) {
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.BARRIER), "STAY_OPEN:", "§cThere are no more pages", new String[0]);
        }
        else if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.getMaterial("WOOL"), 1, (short)13), "CHANGE_PAGE:" + valorepag, "§7Go to the next page : §3" + valorepag, "", "§8 (§7Click to go§8)");
        }
        else {
            MyCmdGUI.menulist.get(player.getName()).setOption(44, new ItemStack(Material.GREEN_WOOL), "CHANGE_PAGE:" + valorepag, "§7Go to the next page : §3" + valorepag, "", "§8 (§7Click to go§8)");
        }
        MyCmdGUI.menulist.get(player.getName()).update(player);
        return true;
    }
    
    private static Material GetIconByField(final String field_name) {
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            return Material.getMaterial("WOOL");
        }
        if (field_name.equalsIgnoreCase("command")) {
            return Material.CHAIN_COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("type")) {
            return Material.NAME_TAG;
        }
        if (field_name.equalsIgnoreCase("permission-node")) {
            return Material.COMPARATOR;
        }
        if (field_name.equalsIgnoreCase("permission-error")) {
            return Material.REPEATER;
        }
        if (field_name.equalsIgnoreCase("error-message")) {
            return Material.REDSTONE;
        }
        if (field_name.equalsIgnoreCase("success-message")) {
            return Material.SLIME_BALL;
        }
        if (field_name.equalsIgnoreCase("cooldown-message")) {
            return Material.CLOCK;
        }
        if (field_name.equalsIgnoreCase("itemcost")) {
            return Material.GOLD_INGOT;
        }
        if (field_name.equalsIgnoreCase("alias")) {
            return Material.NAME_TAG;
        }
        if (field_name.equalsIgnoreCase("iconmenu_title")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("iconmenu_type")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("iconmenu_autofill")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("iconmenu_mode")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("scoreboard_name")) {
            return Material.BOOKSHELF;
        }
        if (field_name.equalsIgnoreCase("scoreboard_rendertype")) {
            return Material.BOOKSHELF;
        }
        if (field_name.equalsIgnoreCase("server_name")) {
            return Material.BIRCH_DOOR;
        }
        if (field_name.equalsIgnoreCase("executefor")) {
            return Material.PLAYER_HEAD;
        }
        if (field_name.equalsIgnoreCase("execute_mode")) {
            return Material.SMOKER;
        }
        if (field_name.equalsIgnoreCase("delaytimer_format")) {
            return Material.CLOCK;
        }
        if (field_name.equalsIgnoreCase("url")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("user_agent")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("bar_color")) {
            return Material.DRAGON_HEAD;
        }
        if (field_name.equalsIgnoreCase("bar_style")) {
            return Material.DRAGON_HEAD;
        }
        if (field_name.equalsIgnoreCase("bar_flag")) {
            return Material.DRAGON_HEAD;
        }
        if (field_name.equalsIgnoreCase("broadcast_message_permission_node")) {
            return Material.FLOWER_BANNER_PATTERN;
        }
        if (field_name.equalsIgnoreCase("merchant_title")) {
            return Material.EMERALD;
        }
        if (field_name.equalsIgnoreCase("answer")) {
            return Material.REPEATER;
        }
        if (field_name.equalsIgnoreCase("playerdata_value")) {
            return Material.MAP;
        }
        if (field_name.equalsIgnoreCase("leaderboard_text")) {
            return Material.MAP;
        }
        if (field_name.equalsIgnoreCase("disable_on_length")) {
            return Material.HOPPER_MINECART;
        }
        if (field_name.equalsIgnoreCase("get_json_string")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("get_run_command")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("get_output")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("show_output_ingame")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("http_request_method")) {
            return Material.DAYLIGHT_DETECTOR;
        }
        if (field_name.equalsIgnoreCase("delaytimer")) {
            return Material.CLOCK;
        }
        if (field_name.equalsIgnoreCase("cost")) {
            return Material.GOLD_INGOT;
        }
        if (field_name.equalsIgnoreCase("iconmenu_size")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("bar_percentage")) {
            return Material.DRAGON_HEAD;
        }
        if (field_name.equalsIgnoreCase("bar_seconds")) {
            return Material.DRAGON_HEAD;
        }
        if (field_name.equalsIgnoreCase("cooldown")) {
            return Material.CLOCK;
        }
        if (field_name.equalsIgnoreCase("task_repeat_every_sec")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("task_run_n_times")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("required_args")) {
            return Material.HOPPER_MINECART;
        }
        if (field_name.equalsIgnoreCase("scoreboard_refresh_ticks")) {
            return Material.BOOKSHELF;
        }
        if (field_name.equalsIgnoreCase("title.fadein")) {
            return Material.PAPER;
        }
        if (field_name.equalsIgnoreCase("title.fadeout")) {
            return Material.PAPER;
        }
        if (field_name.equalsIgnoreCase("title.effect_type")) {
            return Material.PAPER;
        }
        if (field_name.equalsIgnoreCase("leaderboard_size")) {
            return Material.MAP;
        }
        if (field_name.equalsIgnoreCase("text")) {
            return Material.OAK_SIGN;
        }
        if (field_name.equalsIgnoreCase("text_style")) {
            return Material.DARK_OAK_SIGN;
        }
        if (field_name.equalsIgnoreCase("runcmd")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("iconmenu_commands")) {
            return Material.PAINTING;
        }
        if (field_name.equalsIgnoreCase("scoreboard_text")) {
            return Material.BOOKSHELF;
        }
        if (field_name.equalsIgnoreCase("allowed_worlds")) {
            return Material.HEART_OF_THE_SEA;
        }
        if (field_name.equalsIgnoreCase("tab_completer")) {
            return Material.FIRE_CHARGE;
        }
        if (field_name.equalsIgnoreCase("allowed_wg_regions")) {
            return Material.FIREWORK_STAR;
        }
        if (field_name.equalsIgnoreCase("blocked_wg_regions")) {
            return Material.FIREWORK_STAR;
        }
        if (field_name.equalsIgnoreCase("pattern")) {
            return Material.COBBLESTONE;
        }
        if (field_name.equalsIgnoreCase("pattern_material")) {
            return Material.COBBLESTONE;
        }
        if (field_name.equalsIgnoreCase("merchant_items")) {
            return Material.EMERALD;
        }
        if (field_name.equalsIgnoreCase("disable_on")) {
            return Material.TNT_MINECART;
        }
        if (field_name.equalsIgnoreCase("permission-required")) {
            return Material.REPEATER;
        }
        if (field_name.equalsIgnoreCase("register")) {
            return Material.NETHER_STAR;
        }
        if (field_name.equalsIgnoreCase("require_all_arguments")) {
            return Material.HOPPER_MINECART;
        }
        if (field_name.equalsIgnoreCase("task_run_immediately")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("task_run_when_offline")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("task_show_debug")) {
            return Material.COMMAND_BLOCK;
        }
        if (field_name.equalsIgnoreCase("overlay")) {
            return Material.PINK_STAINED_GLASS_PANE;
        }
        if (field_name.equalsIgnoreCase("show_bypass_message")) {
            return Material.PURPLE_STAINED_GLASS_PANE;
        }
        if (field_name.equalsIgnoreCase("log_filename")) {
            return Material.OAK_LOG;
        }
        if (field_name.equalsIgnoreCase("book_title")) {
            return Material.BOOK;
        }
        if (field_name.equalsIgnoreCase("book_author")) {
            return Material.BOOK;
        }
        if (field_name.equalsIgnoreCase("book_add_to_inventory")) {
            return Material.BOOK;
        }
        if (field_name.equalsIgnoreCase("anvil_title")) {
            return Material.ANVIL;
        }
        if (field_name.equalsIgnoreCase("anvil_slot_text")) {
            return Material.ANVIL;
        }
        if (field_name.equalsIgnoreCase("anvil_left_item")) {
            return Material.ANVIL;
        }
        if (field_name.equalsIgnoreCase("anvil_right_item")) {
            return Material.ANVIL;
        }
        if (field_name.equalsIgnoreCase("anvil_commands")) {
            return Material.ANVIL;
        }
        return Material.WHITE_WOOL;
    }
    
    private static Material GetIconByType(final List<CommandsType> type) {
        if (Main.FIX_FOR_OLD_VERSION_ITEMNAMES) {
            if (type.contains(CommandsType.TEXT)) {
                return Material.getMaterial("SIGN");
            }
            if (type.contains(CommandsType.RUN_COMMAND) || type.contains(CommandsType.RUN_COMMAND_RANDOM) || type.contains(CommandsType.RUN_COMMAND_TASK) || type.contains(CommandsType.RUN_CONSOLE) || type.contains(CommandsType.RUN_CONSOLE_RANDOM)) {
                return Material.STONE;
            }
            if (type.contains(CommandsType.ICON_MENU)) {
                return Material.getMaterial("PAINTING");
            }
            if (type.contains(CommandsType.ALIAS)) {
                return Material.getMaterial("NAME_TAG");
            }
            if (type.contains(CommandsType.ADD_COST)) {
                return Material.getMaterial("GOLD_BLOCK");
            }
            if (type.contains(CommandsType.ADD_PERMISSION)) {
                return Material.getMaterial("REDSTONE_ORE");
            }
            if (type.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                return Material.getMaterial("IRON_BARS");
            }
            if (type.contains(CommandsType.BROADCAST_HOLOGRAPHIC_TEXT) || type.contains(CommandsType.BROADCAST_RAW_TEXT) || type.contains(CommandsType.BROADCAST_TITLE) || type.contains(CommandsType.BROADCAST_TEXT)) {
                return Material.getMaterial("PAPER");
            }
            return Material.getMaterial("WOOL");
        }
        else {
            if (type.contains(CommandsType.TEXT)) {
                return Material.OAK_SIGN;
            }
            if (type.contains(CommandsType.RUN_COMMAND)) {
                return Material.COMMAND_BLOCK;
            }
            if (type.contains(CommandsType.RUN_COMMAND_RANDOM)) {
                return Material.COMMAND_BLOCK;
            }
            if (type.contains(CommandsType.RUN_COMMAND_TASK)) {
                return Material.COMMAND_BLOCK;
            }
            if (type.contains(CommandsType.RUN_CONSOLE)) {
                return Material.CHAIN_COMMAND_BLOCK;
            }
            if (type.contains(CommandsType.RUN_CONSOLE_RANDOM)) {
                return Material.CHAIN_COMMAND_BLOCK;
            }
            if (type.contains(CommandsType.BUNGEE_TP)) {
                return Material.BIRCH_DOOR;
            }
            if (type.contains(CommandsType.ACTION_BAR)) {
                return Material.IRON_BARS;
            }
            if (type.contains(CommandsType.ADD_COST)) {
                return Material.GOLD_INGOT;
            }
            if (type.contains(CommandsType.ADD_PERMISSION)) {
                return Material.REDSTONE_ORE;
            }
            if (type.contains(CommandsType.ALIAS)) {
                return Material.NAME_TAG;
            }
            if (type.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                return Material.DRAGON_HEAD;
            }
            if (type.contains(CommandsType.BAR_API_TEXT)) {
                return Material.DRAGON_HEAD;
            }
            if (type.contains(CommandsType.BLOCK_PATTERN)) {
                return Material.COBBLESTONE;
            }
            if (type.contains(CommandsType.BOOK)) {
                return Material.WRITTEN_BOOK;
            }
            if (type.contains(CommandsType.BROADCAST_ACTION_BAR)) {
                return Material.IRON_BARS;
            }
            if (type.contains(CommandsType.BROADCAST_HOLOGRAPHIC_TEXT)) {
                return Material.LIGHT_BLUE_STAINED_GLASS;
            }
            if (type.contains(CommandsType.BROADCAST_RAW_TEXT)) {
                return Material.FLOWER_BANNER_PATTERN;
            }
            if (type.contains(CommandsType.BROADCAST_TEXT)) {
                return Material.FLOWER_BANNER_PATTERN;
            }
            if (type.contains(CommandsType.BROADCAST_TITLE)) {
                return Material.PAPER;
            }
            if (type.contains(CommandsType.CALL_URL)) {
                return Material.DAYLIGHT_DETECTOR;
            }
            if (type.contains(CommandsType.COOLDOWN)) {
                return Material.CLOCK;
            }
            if (type.contains(CommandsType.WARMUP)) {
                return Material.CLOCK;
            }
            if (type.contains(CommandsType.WARMUP_AND_COOLDOWN)) {
                return Material.CLOCK;
            }
            if (type.contains(CommandsType.EXP_BAR)) {
                return Material.EXPERIENCE_BOTTLE;
            }
            if (type.contains(CommandsType.HOLOGRAPHIC_TEXT)) {
                return Material.LIGHT_BLUE_STAINED_GLASS;
            }
            if (type.contains(CommandsType.ICON_MENU)) {
                return Material.PAINTING;
            }
            if (type.contains(CommandsType.INVALID_TYPE)) {
                return Material.BARRIER;
            }
            if (type.contains(CommandsType.LEADERBOARD)) {
                return Material.MAP;
            }
            if (type.contains(CommandsType.LIVE_CHAT)) {
                return Material.REPEATER;
            }
            if (type.contains(CommandsType.MERCHANT)) {
                return Material.EMERALD;
            }
            if (type.contains(CommandsType.RAW_BOOK)) {
                return Material.WRITTEN_BOOK;
            }
            if (type.contains(CommandsType.RAW_TEXT)) {
                return Material.FLOWER_BANNER_PATTERN;
            }
            if (type.contains(CommandsType.RUN_AS_OPERATOR)) {
                return Material.REDSTONE_BLOCK;
            }
            if (type.contains(CommandsType.SCOREBOARD)) {
                return Material.BOOKSHELF;
            }
            if (type.contains(CommandsType.TITLE)) {
                return Material.PAPER;
            }
            if (type.contains(CommandsType.ANVIL_GUI)) {
                return Material.ANVIL;
            }
            return Material.WHITE_WOOL;
        }
    }
}
