// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.messageannouncer;

import java.util.ArrayList;
import org.bukkit.ChatColor;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.entity.Player;
import org.bukkit.configuration.file.FileConfiguration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.List;
import me.clip.messageannouncer.compatibility.AnnouncerLatest;
import me.clip.messageannouncer.compatibility.Announcer_1_16_R3;
import me.clip.messageannouncer.compatibility.Announcer_1_16_R2;
import me.clip.messageannouncer.compatibility.Announcer_1_16_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_15_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_14_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_13_R2;
import me.clip.messageannouncer.compatibility.Announcer_1_13_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_12_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_11_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_10_R1;
import me.clip.messageannouncer.compatibility.Announcer_1_9_2;
import me.clip.messageannouncer.compatibility.Announcer_1_9_1;
import me.clip.messageannouncer.compatibility.Announcer_1_8_4;
import me.clip.messageannouncer.compatibility.Announcer_1_8_3;
import me.clip.messageannouncer.compatibility.Announcer_1_8_1;
import me.clip.messageannouncer.compatibility.Announcer_1_7_10;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandExecutor;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import me.clip.messageannouncer.compatibility.Announcer;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class MessageAnnouncer extends JavaPlugin implements Listener
{
    protected static int announceInterval;
    protected static int announcementLength;
    protected static boolean random;
    protected static BukkitTask iTask;
    private final MessageAnnouncerCommands commands;
    private static Announcer announcer;
    private static boolean placeholderHook;
    protected static int last;
    private static boolean soundEnabled;
    private static Sound sound;
    private static int volume;
    private static int pitch;
    
    public MessageAnnouncer() {
        this.commands = new MessageAnnouncerCommands(this);
    }
    
    public void onEnable() {
        if (this.setupCompatibility()) {
            this.loadCfg();
            this.loadSettings();
            MessageAnnouncer.placeholderHook = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
            if (MessageAnnouncer.placeholderHook) {
                this.getLogger().info("PlaceholderAPI integration was successful!");
            }
            if (this.getConfig().getBoolean("announcer_enabled")) {
                this.startAnnouncements();
            }
            this.getCommand("msa").setExecutor((CommandExecutor)this.commands);
        }
    }
    
    public void onDisable() {
        this.stopAnnouncements();
        Announcements.unload();
        this.getServer().getScheduler().cancelTasks((Plugin)this);
    }
    
    private boolean setupCompatibility() {
        String version;
        try {
            version = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
        }
        catch (final ArrayIndexOutOfBoundsException var3) {
            this.getLogger().log(Level.SEVERE, "There was an error trying to find the server version!", var3);
            return false;
        }
        final String s = version;
        switch (s) {
            case "v1_7_R4": {
                MessageAnnouncer.announcer = new Announcer_1_7_10();
                break;
            }
            case "v1_8_R1": {
                MessageAnnouncer.announcer = new Announcer_1_8_1();
                break;
            }
            case "v1_8_R2": {
                MessageAnnouncer.announcer = new Announcer_1_8_3();
                break;
            }
            case "v1_8_R3": {
                MessageAnnouncer.announcer = new Announcer_1_8_4();
                break;
            }
            case "v1_9_R1": {
                MessageAnnouncer.announcer = new Announcer_1_9_1();
                break;
            }
            case "v1_9_R2": {
                MessageAnnouncer.announcer = new Announcer_1_9_2();
                break;
            }
            case "v1_10_R1": {
                MessageAnnouncer.announcer = new Announcer_1_10_R1();
                break;
            }
            case "v1_11_R1": {
                MessageAnnouncer.announcer = new Announcer_1_11_R1();
                break;
            }
            case "v1_12_R1": {
                MessageAnnouncer.announcer = new Announcer_1_12_R1();
                break;
            }
            case "v1_13_R1": {
                MessageAnnouncer.announcer = new Announcer_1_13_R1();
                break;
            }
            case "v1_13_R2": {
                MessageAnnouncer.announcer = new Announcer_1_13_R2();
                break;
            }
            case "v1_14_R1": {
                MessageAnnouncer.announcer = new Announcer_1_14_R1();
                break;
            }
            case "v1_15_R1": {
                MessageAnnouncer.announcer = new Announcer_1_15_R1();
                break;
            }
            case "v1_16_R1": {
                MessageAnnouncer.announcer = new Announcer_1_16_R1();
                break;
            }
            case "v1_16_R2": {
                MessageAnnouncer.announcer = new Announcer_1_16_R2();
                break;
            }
            case "v1_16_R3": {
                MessageAnnouncer.announcer = new Announcer_1_16_R3();
                break;
            }
            default: {
                MessageAnnouncer.announcer = new AnnouncerLatest(this);
                break;
            }
        }
        return true;
    }
    
    private void loadSettings() {
        MessageAnnouncer.random = this.getConfig().getBoolean("announcer_random");
        MessageAnnouncer.announceInterval = this.getConfig().getInt("announce_interval");
        MessageAnnouncer.announcementLength = this.getConfig().getInt("announcement_length");
        this.loadAnnouncements();
        this.loadSound();
    }
    
    private void loadSound() {
        if (!this.getConfig().getBoolean("sound.enabled")) {
            MessageAnnouncer.soundEnabled = false;
        }
        else {
            final String s = this.getConfig().getString("sound.sound_name").toUpperCase();
            try {
                MessageAnnouncer.sound = Sound.valueOf(s);
                if (MessageAnnouncer.sound == null) {
                    MessageAnnouncer.soundEnabled = false;
                }
                MessageAnnouncer.soundEnabled = true;
            }
            catch (final Exception var3) {
                this.getLogger().warning("Your sound " + s + " is invalid!");
                this.getLogger().info("Valid sound names can be found at the following link:");
                this.getLogger().info("https://hub.spigotmc.org/javadocs/spigot/org/bukkit/Sound.html");
                this.getLogger().info("Sound on message will be disabled!");
                MessageAnnouncer.soundEnabled = false;
            }
            MessageAnnouncer.volume = this.getConfig().getInt("sound.volume");
            MessageAnnouncer.pitch = this.getConfig().getInt("sound.pitch");
        }
    }
    
    private int loadAnnouncements() {
        Announcements.unload();
        if (this.getConfig().isConfigurationSection("announcements")) {
            final Set<String> keys = this.getConfig().getConfigurationSection("announcements").getKeys(false);
            if (keys != null && !keys.isEmpty()) {
                for (final String key : keys) {
                    if (this.getConfig().isList("announcements." + key)) {
                        Announcements.addAnnouncement(key, this.getConfig().getStringList("announcements." + key));
                    }
                }
            }
        }
        Announcements.setIntervalAnnouncements(this.getConfig().getStringList("interval_announcement_list"));
        return Announcements.getSize();
    }
    
    private void loadCfg() {
        final FileConfiguration c = this.getConfig();
        c.options().header("MessageAnnouncer v" + this.getDescription().getVersion() + " Main configuration");
        if (c.contains("deluxechat_placeholders")) {
            c.set("deluxechat_placeholders", (Object)null);
        }
        c.addDefault("announcer_enabled", (Object)true);
        c.addDefault("announcer_random", (Object)true);
        c.addDefault("announce_interval", (Object)60);
        c.addDefault("sound.enabled", (Object)true);
        c.addDefault("sound.sound_name", (Object)"BLOCK_NOTE_BLOCK_PLING");
        c.addDefault("sound.volume", (Object)10);
        c.addDefault("sound.pitch", (Object)1);
        c.addDefault("interval_announcement_list", (Object)Arrays.asList("default", "vote"));
        if (!c.isConfigurationSection("announcements")) {
            c.addDefault("announcements.default", (Object)Arrays.asList("{\"text\": \"--------\"}", "{\"text\": \"This is a JSON auto announcement!\"}", "{\"text\": \"--------\"}"));
            c.addDefault("announcements.vote", (Object)Arrays.asList("{\"text\": \"--------\"}", "{\"text\": \"Be sure to vote for the server!\"}", "{\"text\": \"--------\"}"));
        }
        c.options().copyDefaults(true);
        this.saveConfig();
    }
    
    protected void relCfg() {
        this.stopAnnouncements();
        this.reloadConfig();
        this.saveConfig();
        this.loadSettings();
        if (this.getConfig().getBoolean("announcer_enabled")) {
            this.startAnnouncements();
        }
    }
    
    protected void startAnnouncements() {
        if (MessageAnnouncer.iTask == null) {
            MessageAnnouncer.iTask = this.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this, (Runnable)new IntervalTask(this), 20L * MessageAnnouncer.announceInterval, 20L * MessageAnnouncer.announceInterval);
        }
        else {
            MessageAnnouncer.iTask.cancel();
            MessageAnnouncer.iTask = null;
            MessageAnnouncer.iTask = this.getServer().getScheduler().runTaskTimerAsynchronously((Plugin)this, (Runnable)new IntervalTask(this), 20L * MessageAnnouncer.announceInterval, 20L * MessageAnnouncer.announceInterval);
        }
    }
    
    protected void stopAnnouncements() {
        if (MessageAnnouncer.iTask != null) {
            MessageAnnouncer.iTask.cancel();
            MessageAnnouncer.iTask = null;
        }
    }
    
    protected static void sendPlayerSpecificAnnouncement(final Player p, List<String> lines, final Player placeholders) {
        if (lines != null && !lines.isEmpty()) {
            if (MessageAnnouncer.placeholderHook) {
                lines = PlaceholderAPI.setPlaceholders(placeholders, (List)lines);
            }
            if (lines != null) {
                for (String line : lines) {
                    if (line.contains("%player%")) {
                        line = line.replace("%player%", placeholders.getName());
                    }
                    if (line.contains("%displayname%")) {
                        line = line.replace("%displayname%", placeholders.getDisplayName());
                    }
                    if (line.contains("%online%")) {
                        line = line.replace("%online%", String.valueOf(Bukkit.getOnlinePlayers().size()));
                    }
                    if (line.startsWith("[text]")) {
                        line = line.replace("[text]", "");
                        p.sendMessage(ChatColor.translateAlternateColorCodes('&', line));
                    }
                    else if (!line.contains("&&")) {
                        MessageAnnouncer.announcer.send(p, line);
                    }
                    else {
                        final String[] parts = line.split("&&");
                        final List<String> components = new ArrayList<String>();
                        final String[] var5 = parts;
                        for (int var6 = parts.length, var7 = 0; var7 < var6; ++var7) {
                            final String part = var5[var7];
                            components.add(part);
                        }
                        MessageAnnouncer.announcer.send(p, components);
                    }
                }
                if (MessageAnnouncer.soundEnabled && MessageAnnouncer.sound != null) {
                    p.playSound(p.getLocation(), MessageAnnouncer.sound, (float)MessageAnnouncer.volume, (float)MessageAnnouncer.pitch);
                }
            }
        }
    }
    
    protected static void sendAnnouncement(final Player p, List<String> lines) {
        if (lines != null && !lines.isEmpty()) {
            if (MessageAnnouncer.placeholderHook) {
                lines = PlaceholderAPI.setPlaceholders(p, (List)lines);
            }
            if (lines != null) {
                for (String line : lines) {
                    if (line.contains("%player%")) {
                        line = line.replace("%player%", p.getName());
                    }
                    if (line.contains("%displayname%")) {
                        line = line.replace("%displayname%", p.getDisplayName());
                    }
                    if (line.contains("%online%")) {
                        line = line.replace("%online%", String.valueOf(Bukkit.getOnlinePlayers().size()));
                    }
                    if (line.startsWith("[text]")) {
                        line = line.replace("[text]", "");
                        p.sendMessage(ChatColor.translateAlternateColorCodes('&', line));
                    }
                    else if (!line.contains("&&")) {
                        MessageAnnouncer.announcer.send(p, line);
                    }
                    else {
                        final String[] parts = line.split("&&");
                        final List<String> components = new ArrayList<String>();
                        final String[] var4 = parts;
                        for (int var5 = parts.length, var6 = 0; var6 < var5; ++var6) {
                            final String part = var4[var6];
                            components.add(part);
                        }
                        MessageAnnouncer.announcer.send(p, components);
                    }
                }
                if (MessageAnnouncer.soundEnabled && MessageAnnouncer.sound != null) {
                    p.playSound(p.getLocation(), MessageAnnouncer.sound, (float)MessageAnnouncer.volume, (float)MessageAnnouncer.pitch);
                }
            }
        }
    }
}
