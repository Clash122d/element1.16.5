// 
// Decompiled by Procyon v0.6.0
// 

package io.github.galaipa.sr;

import io.github.galaipa.sr.anvilListeners.AnvilListener;
import io.github.galaipa.sr.anvilListeners.AnvilListenerAlternative;
import org.bukkit.event.Listener;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.Reader;
import java.io.InputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.File;
import org.bukkit.Bukkit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.plugin.PluginDescriptionFile;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;
import io.github.galaipa.sr.bukkit.MetricsLite;
import java.util.List;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;

public class SimpleRename extends JavaPlugin
{
    public static final Logger log;
    String prefix;
    String language;
    YamlConfiguration messages;
    List<String> nameBlackList;
    List<String> itemBlackList;
    int characterLimit;
    MobRenamer mobRenamer;
    boolean overrideDefaultFormat;
    private static final String[][] CHARACTERS;
    
    public void onDisable() {
        SimpleRename.log.info("SimpleRename disabled!");
    }
    
    public void onEnable() {
        this.getConfig().options().copyDefaults(true);
        this.saveConfig();
        this.prefix = this.getConfig().getString("Prefix");
        this.language = this.getConfig().getString("Language");
        this.messages = this.loadTranslation(this.language);
        if (this.getConfig().getBoolean("Metrics")) {
            new MetricsLite((Plugin)this);
        }
        this.characterLimit = this.getConfig().getInt("CharacterLimit");
        this.nameBlackList = this.getConfig().getStringList("BlackList");
        this.itemBlackList = this.getConfig().getStringList("BlackListID");
        this.overrideDefaultFormat = this.getConfig().getBoolean("OverrideDefaultFormat", true);
        this.registerEvents();
        SimpleRename.log.info("SimpleRename enabled!");
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (!(sender instanceof ConsoleCommandSender)) {
            final Player player = (Player)sender;
            final String name;
            final String command = name = cmd.getName();
            switch (name) {
                case "rename": {
                    this.cmdRename(player, args);
                    break;
                }
                case "addlore": {
                    this.cmdAddLore(player, args);
                    break;
                }
                case "removelore": {
                    this.cmdRemoveLore(player, args);
                    break;
                }
                case "relore": {
                    this.cmdRelore(player, args);
                    break;
                }
                case "sr": {
                    this.cmdSR(player, args);
                    break;
                }
                default: {
                    this.cmdInvalid(player);
                    break;
                }
            }
            return true;
        }
        if (args.length == 1 && cmd.getName().equalsIgnoreCase("sr") && args[0].equalsIgnoreCase("reload")) {
            this.reloadConfig();
            this.onEnable();
            sender.sendMessage(this.prefix + "Plugin reloaded");
            return true;
        }
        sender.sendMessage(this.prefix + "Commands can only be run by players");
        return true;
    }
    
    public void cmdRename(final Player player, final String[] args) {
        if (this.checkEverything(player, Utils.extractArgs(0, args), "sr.name", 1, player.getItemInHand())) {
            Methods.setName(player.getItemInHand(), Utils.extractArgs(0, args), this.overrideDefaultFormat);
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdAddLore(final Player player, final String[] args) {
        if (this.checkEverything(player, Utils.extractArgs(0, args), "sr.lore", 1, player.getItemInHand())) {
            Methods.addLore(player.getItemInHand(), Utils.extractArgs(0, args), this.overrideDefaultFormat);
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdRemoveLore(final Player player, final String[] args) {
        if (this.checkEverything(player, null, "sr.removeLore", 0, player.getItemInHand())) {
            if (args.length != 0 && Utils.isInt(args[0])) {
                Methods.removeLore(player.getItemInHand(), Integer.parseInt(args[0]) - 1);
            }
            else {
                Methods.removeLore(player.getItemInHand(), -1);
            }
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
            player.updateInventory();
        }
    }
    
    public void cmdRelore(final Player player, final String[] args) {
        if (this.checkEverything(player, Utils.extractArgs(0, args), "sr.lore", 1, player.getItemInHand())) {
            Methods.setLore(player.getItemInHand(), Utils.extractArgs(0, args), this.overrideDefaultFormat);
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdInvalid(final Player player) {
        player.sendMessage(this.prefix + ChatColor.RED + " Unknown command. Type /sr help ");
    }
    
    public void cmdHelp(final Player player) {
        final PluginDescriptionFile pdfFile = this.getDescription();
        final String version1 = pdfFile.getVersion();
        Methods.helpInfo(player, version1);
    }
    
    public void cmdSR(final Player player, final String[] args) {
        try {
            final String lowerCase = args[0].toLowerCase();
            switch (lowerCase) {
                case "book": {
                    this.cmdBook(player, args);
                    break;
                }
                case "clear": {
                    this.cmdClear(player);
                    break;
                }
                case "duplicate": {
                    this.cmdDuplicate(player, args);
                    break;
                }
                case "getamount": {
                    this.cmdGetAmount(player, args);
                    break;
                }
                case "copy": {
                    this.cmdCopy(player, args);
                    break;
                }
                case "paste": {
                    this.cmdPaste(player, args);
                    break;
                }
                case "reload": {
                    this.cmdReload(player);
                    break;
                }
                case "getskull": {
                    this.cmdSkull(player, args);
                    break;
                }
                case "glow": {
                    this.cmdGlow(player);
                    break;
                }
                case "unglow": {
                    this.cmdUnGlow(player);
                    break;
                }
                case "breakable": {
                    this.cmdBreakable(player);
                    break;
                }
                case "unbreakable": {
                    this.cmdUnbreakable(player);
                    break;
                }
                case "mob": {
                    this.cmdMob(player, args);
                    break;
                }
                case "hideflags": {
                    this.cmdHideFlags(player);
                    break;
                }
                case "showflags": {
                    this.cmdShowFlags(player);
                    break;
                }
                case "characters":
                case "character": {
                    this.cmdCharacters(player);
                    break;
                }
                case "info": {
                    this.cmdInfo(player);
                    break;
                }
                case "help": {
                    this.cmdHelp(player);
                    break;
                }
                default: {
                    this.cmdInvalid(player);
                    break;
                }
            }
        }
        catch (final NullPointerException | ArrayIndexOutOfBoundsException e) {
            this.cmdInvalid(player);
        }
    }
    
    public void cmdBook(final Player player, final String[] args) {
        if (player.getItemInHand().getType() != Material.WRITTEN_BOOK) {
            player.sendMessage(ChatColor.RED + this.getTranslation("16"));
        }
        else if (this.checkEverything(player, Utils.extractArgs(2, args), "sr.book", 0, null)) {
            final String lowerCase = args[1].toLowerCase();
            switch (lowerCase) {
                case "setauthor": {
                    Methods.setBookAuthor(player.getItemInHand(), Utils.extractArgs(2, args));
                    player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
                    break;
                }
                case "settitle": {
                    Methods.setBookTitle(player.getItemInHand(), Utils.extractArgs(2, args));
                    player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
                    break;
                }
                case "unsign": {
                    player.getInventory().setItem(player.getInventory().getHeldItemSlot(), Methods.unSignBook(player.getItemInHand()));
                    player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
                    break;
                }
                default: {
                    this.cmdInvalid(player);
                    break;
                }
            }
        }
    }
    
    public void cmdClear(final Player player) {
        if (this.checkEverything(player, null, "sr.clear", 0, player.getItemInHand())) {
            Methods.clearItem(player.getItemInHand());
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdDuplicate(final Player player, final String[] args) {
        if (this.checkEverything(player, null, "sr.duplicate", 0, player.getItemInHand())) {
            if (args.length >= 2 && Utils.isInt(args[1])) {
                Methods.duplicateItem(player.getItemInHand(), Integer.parseInt(args[1]));
            }
            else {
                Methods.duplicateItem(player.getItemInHand(), 2);
            }
            player.sendMessage(ChatColor.GREEN + this.getTranslation("10"));
        }
    }
    
    public void cmdGetAmount(final Player player, final String[] args) {
        if (this.checkEverything(player, null, "sr.duplicate", 1, player.getItemInHand())) {
            try {
                Methods.getAmountItem(player.getItemInHand(), Integer.parseInt(args[1]));
                player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
            }
            catch (final NumberFormatException e) {
                player.sendMessage(ChatColor.GREEN + this.getTranslation("3"));
            }
        }
    }
    
    public void cmdCopy(final Player player, final String[] args) {
        if (this.checkEverything(player, player.getItemInHand().getItemMeta().getDisplayName(), "sr.copy", 1, player.getItemInHand())) {
            Methods.copyMeta(player);
            player.sendMessage(ChatColor.GREEN + this.getTranslation("11"));
        }
    }
    
    public void cmdPaste(final Player player, final String[] args) {
        if (this.checkEverything(player, null, "sr.copy", 1, player.getItemInHand())) {
            Methods.pasteMeta(player);
        }
    }
    
    public void cmdReload(final Player player) {
        if (this.checkEverything(player, null, "sr.reload", 1, null)) {
            this.reloadConfig();
            this.onEnable();
            player.sendMessage(ChatColor.BLUE + "SimpleRename reloaded");
        }
    }
    
    public void cmdSkull(final Player player, final String[] args) {
        if (this.checkEverything(player, null, "sr.skull", 1, null)) {
            final ItemStack skull = Methods.getSkull(args[1]);
            player.getInventory().addItem(new ItemStack[] { skull });
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdMob(final Player player, final String[] args) {
        final String name = Utils.extractArgs(1, args);
        if (this.checkEverything(player, name, "sr.mob", 1, null)) {
            this.mobRenamer.addToQueue(player, name);
            player.sendMessage(ChatColor.GREEN + this.getTranslation("17"));
        }
    }
    
    public void cmdGlow(final Player player) {
        if (this.checkEverything(player, null, "sr.glow", 1, player.getItemInHand())) {
            Methods.glowItem(player.getItemInHand());
            player.updateInventory();
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdUnGlow(final Player player) {
        if (this.checkEverything(player, null, "sr.glow", 1, player.getItemInHand())) {
            Methods.unGlowItem(player.getItemInHand());
            player.updateInventory();
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdHideFlags(final Player player) {
        if (this.checkEverything(player, null, "sr.hide", 1, player.getItemInHand())) {
            Methods.hideFlags(player.getItemInHand());
            player.updateInventory();
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdShowFlags(final Player player) {
        if (this.checkEverything(player, null, "sr.show", 1, player.getItemInHand())) {
            Methods.showFlags(player.getItemInHand());
            player.updateInventory();
            player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
        }
    }
    
    public void cmdBreakable(final Player player) {
        if (this.checkEverything(player, null, "sr.unbreakable", 1, player.getItemInHand())) {
            final String version = Bukkit.getServer().getBukkitVersion().split("-")[0];
            if ((Integer.parseInt(version.split("\\.")[1]) < 9 && Bukkit.getPluginManager().getPlugin("ProtocolLib") != null) || Integer.parseInt(version.split("\\.")[1]) >= 9) {
                Methods.makeUnbreakable(player.getItemInHand(), false);
                player.updateInventory();
                player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
            }
            else if (player.hasPermission("sr.*")) {
                player.sendMessage(ChatColor.RED + "ProtocolLib is required to use this feature in version " + version);
            }
            else {
                player.sendMessage(ChatColor.RED + this.getTranslation("22"));
            }
        }
    }
    
    public void cmdUnbreakable(final Player player) {
        if (this.checkEverything(player, null, "sr.unbreakable", 1, player.getItemInHand())) {
            final String version = Bukkit.getServer().getBukkitVersion().split("-")[0];
            if ((Integer.parseInt(version.split("\\.")[1]) < 9 && Bukkit.getPluginManager().getPlugin("ProtocolLib") != null) || Integer.parseInt(version.split("\\.")[1]) >= 9) {
                Methods.makeUnbreakable(player.getItemInHand(), true);
                player.updateInventory();
                player.sendMessage(ChatColor.GREEN + this.getTranslation("5"));
            }
            else if (player.hasPermission("sr.*")) {
                player.sendMessage(ChatColor.RED + "ProtocolLib is required to use this feature in version " + version);
            }
            else {
                player.sendMessage(ChatColor.RED + this.getTranslation("22"));
            }
        }
    }
    
    public void cmdInfo(final Player player) {
        final PluginDescriptionFile pdfFile = this.getDescription();
        final String version1 = pdfFile.getVersion();
        player.sendMessage(ChatColor.GREEN + "Simple Rename");
        player.sendMessage(ChatColor.BLUE + "Author: " + ChatColor.GREEN + "Galaipa & EnergizerBEAST1");
        player.sendMessage(ChatColor.BLUE + "Version: " + ChatColor.GREEN + version1);
        player.sendMessage(ChatColor.BLUE + "BukkitDev: " + ChatColor.GREEN + "http://dev.bukkit.org/bukkit-plugins/simple-rename/");
        player.sendMessage(ChatColor.BLUE + "Metrics: " + ChatColor.GREEN + "https://bstats.org/plugin/bukkit/SimpleRename");
    }
    
    public void cmdCharacters(final Player player) {
        player.sendMessage(ChatColor.RED + "" + ChatColor.UNDERLINE + "SPECIAL CHARACTERS");
        for (final String[] character : SimpleRename.CHARACTERS) {
            player.sendMessage(ChatColor.WHITE + String.format("%-5s", character[1]) + ChatColor.RED + "|   " + ChatColor.BLUE + character[0]);
        }
    }
    
    private YamlConfiguration loadTranslation(final String language) {
        this.copyTranslation("custom");
        YamlConfiguration yaml = null;
        if (language.equalsIgnoreCase("custom")) {
            final File languageFile = new File(this.getDataFolder() + File.separator + "lang" + File.separator + language + ".yml");
            yaml = YamlConfiguration.loadConfiguration(languageFile);
        }
        else {
            final InputStream defaultStream = this.getResource(language + ".yml");
            try (final Reader r = new InputStreamReader(defaultStream)) {
                yaml = YamlConfiguration.loadConfiguration(r);
            }
            catch (final IOException e) {
                SimpleRename.log.info("[SimpleRename] Could not read language file");
            }
        }
        return yaml;
    }
    
    private void copyTranslation(final String trans) {
        final File file = new File(this.getDataFolder().getAbsolutePath() + File.separator + "lang" + File.separator + trans + ".yml");
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            copy(this.getResource(trans + ".yml"), file);
        }
    }
    
    public static void copy(final InputStream in, final File file) {
        try (final OutputStream out = new FileOutputStream(file)) {
            final byte[] buf = new byte[1024];
            int len;
            while ((len = in.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            in.close();
        }
        catch (final Exception e) {
            SimpleRename.log.info("[SimpleRename] Could not copy language file");
        }
    }
    
    public String getTranslation(final String path) {
        String msg;
        if (this.messages.getString(path) == null) {
            msg = "Message missing in the lang file. Contact Admin (N." + path + ")";
        }
        else {
            msg = this.prefix + " " + this.messages.getString(path);
            msg = ChatColor.translateAlternateColorCodes('&', msg);
        }
        return msg;
    }
    
    public void registerEvents() {
        this.mobRenamer = new MobRenamer();
        this.getServer().getPluginManager().registerEvents((Listener)this.mobRenamer, (Plugin)this);
        if (this.getConfig().getBoolean("AnvilFeatures", true)) {
            if (this.getServer().getBukkitVersion().contains("1.8")) {
                this.getServer().getPluginManager().registerEvents((Listener)new AnvilListenerAlternative(this), (Plugin)this);
            }
            else {
                this.getServer().getPluginManager().registerEvents((Listener)new AnvilListener(this), (Plugin)this);
            }
        }
    }
    
    public boolean checkEverything(final Player p, String message, final String perm, final int length, final ItemStack item) {
        if (message == null) {
            message = "";
        }
        if (!Utils.checkPermissions(perm, p, item)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("6"));
            return false;
        }
        if (message.matches(".*[§&][0-9a-f-A-F].*") && !Utils.checkPermissions("sr.color", p, item)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("7"));
            return false;
        }
        if (message.matches(".*[§&][l-rL-R].*") && !Utils.checkPermissions("sr.format", p, item)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("20"));
            return false;
        }
        if (message.matches(".*[§&][kK].*") && !Utils.checkPermissions("sr.magic", p, item)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("21"));
            return false;
        }
        if (message.split(" ").length < length) {
            p.sendMessage(ChatColor.RED + this.getTranslation("3"));
            return false;
        }
        if (this.characterLimit != 0 && Utils.removeColorCodes(message).length() > this.characterLimit) {
            p.sendMessage(ChatColor.RED + this.getTranslation("19") + this.characterLimit);
            return false;
        }
        if (item != null && item.getType().equals((Object)Material.AIR)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("4"));
            return false;
        }
        if (!p.hasPermission("sr.blacklist") && !Utils.checkName(this.nameBlackList, message)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("14"));
            return false;
        }
        if (item != null && !Utils.checkItem(this.itemBlackList, p, item)) {
            p.sendMessage(ChatColor.RED + this.getTranslation("15"));
            return false;
        }
        return true;
    }
    
    public boolean isOverrideDefaultFormat() {
        return this.overrideDefaultFormat;
    }
    
    static {
        log = Logger.getLogger("Minecraft");
        CHARACTERS = new String[][] { { "[<3]", "\u2764" }, { "[ARROW]", "\u279c" }, { "[TICK]", "\u2714" }, { "[X]", "\u2716" }, { "[STAR]", "\u2605" }, { "[POINT]", "\u25cf" }, { "[FLOWER]", "\u273f" }, { "[XD]", "\u263b" }, { "[DANGER]", "\u26a0" }, { "[MAIL]", "\u2709" }, { "[ARROW2]", "\u27a4" }, { "[ROUND_STAR]", "\u2730" }, { "[SUIT]", "\u2666" }, { "[+]", "\u2726" }, { "[CIRCLE]", "\u25cf" }, { "[SUN]", "\u2739" } };
    }
}
