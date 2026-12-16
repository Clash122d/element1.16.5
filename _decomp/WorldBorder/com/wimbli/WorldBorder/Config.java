// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import java.util.LinkedHashSet;
import java.util.Collections;
import org.bukkit.configuration.ConfigurationSection;
import java.util.logging.Level;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.World;
import org.bukkit.Effect;
import org.bukkit.Location;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.HashSet;
import java.util.UUID;
import java.util.Set;
import java.util.Map;
import java.text.DecimalFormat;
import java.util.logging.Logger;
import org.bukkit.configuration.file.FileConfiguration;

public class Config
{
    private static WorldBorder plugin;
    private static FileConfiguration cfg;
    private static Logger wbLog;
    public static volatile DecimalFormat coord;
    private static int borderTask;
    public static volatile WorldFillTask fillTask;
    public static volatile WorldTrimTask trimTask;
    private static final Runtime rt;
    private static boolean shapeRound;
    private static final Map<String, BorderData> borders;
    private static final Set<UUID> bypassPlayers;
    private static String message;
    private static String messageFmt;
    private static String messageClean;
    private static boolean DEBUG;
    private static double knockBack;
    private static int timerTicks;
    private static boolean whooshEffect;
    private static boolean portalRedirection;
    private static boolean dynmapEnable;
    private static String dynmapMessage;
    private static int dynmapPriority;
    private static boolean dynmapHideByDefault;
    private static int remountDelayTicks;
    private static boolean killPlayer;
    private static boolean denyEnderpearl;
    private static int fillAutosaveFrequency;
    private static int fillMemoryTolerance;
    private static boolean preventBlockPlace;
    private static boolean preventMobSpawn;
    private static final int currentCfgVersion = 11;
    
    public static long Now() {
        return System.currentTimeMillis();
    }
    
    public static void setBorder(final String world, final BorderData border, final boolean logIt) {
        Config.borders.put(world, border);
        if (logIt) {
            log("Border set. " + BorderDescription(world));
        }
        save(true);
        DynMapFeatures.showBorder(world, border);
    }
    
    public static void setBorder(final String world, final BorderData border) {
        setBorder(world, border, true);
    }
    
    public static void setBorder(final String world, final int radiusX, final int radiusZ, final double x, final double z, final Boolean shapeRound) {
        final BorderData old = Border(world);
        final boolean oldWrap = old != null && old.getWrapping();
        setBorder(world, new BorderData(x, z, radiusX, radiusZ, shapeRound, oldWrap), true);
    }
    
    public static void setBorder(final String world, final int radiusX, final int radiusZ, final double x, final double z) {
        final BorderData old = Border(world);
        final Boolean oldShape = (old == null) ? null : old.getShape();
        final boolean oldWrap = old != null && old.getWrapping();
        setBorder(world, new BorderData(x, z, radiusX, radiusZ, oldShape, oldWrap), true);
    }
    
    public static void setBorder(final String world, final int radius, final double x, final double z, final Boolean shapeRound) {
        setBorder(world, new BorderData(x, z, radius, radius, shapeRound), true);
    }
    
    public static void setBorder(final String world, final int radius, final double x, final double z) {
        setBorder(world, radius, radius, x, z);
    }
    
    public static void setBorderCorners(final String world, final double x1, final double z1, final double x2, final double z2, final Boolean shapeRound, final boolean wrap) {
        final double radiusX = Math.abs(x1 - x2) / 2.0;
        final double radiusZ = Math.abs(z1 - z2) / 2.0;
        final double x3 = Math.min(x1, x2) + radiusX;
        final double z3 = Math.min(z1, z2) + radiusZ;
        setBorder(world, new BorderData(x3, z3, (int)Math.round(radiusX), (int)Math.round(radiusZ), shapeRound, wrap), true);
    }
    
    public static void setBorderCorners(final String world, final double x1, final double z1, final double x2, final double z2, final Boolean shapeRound) {
        setBorderCorners(world, x1, z1, x2, z2, shapeRound, false);
    }
    
    public static void setBorderCorners(final String world, final double x1, final double z1, final double x2, final double z2) {
        final BorderData old = Border(world);
        final Boolean oldShape = (old == null) ? null : old.getShape();
        final boolean oldWrap = old != null && old.getWrapping();
        setBorderCorners(world, x1, z1, x2, z2, oldShape, oldWrap);
    }
    
    public static void removeBorder(final String world) {
        Config.borders.remove(world);
        log("Removed border for world \"" + world + "\".");
        save(true);
        DynMapFeatures.removeBorder(world);
    }
    
    public static void removeAllBorders() {
        Config.borders.clear();
        log("Removed all borders for all worlds.");
        save(true);
        DynMapFeatures.removeAllBorders();
    }
    
    public static String BorderDescription(final String world) {
        final BorderData border = Config.borders.get(world);
        if (border == null) {
            return "No border was found for the world \"" + world + "\".";
        }
        return "World \"" + world + "\" has border " + border.toString();
    }
    
    public static Set<String> BorderDescriptions() {
        final Set<String> output = new HashSet<String>();
        for (final String worldName : Config.borders.keySet()) {
            output.add(BorderDescription(worldName));
        }
        return output;
    }
    
    public static BorderData Border(final String world) {
        return Config.borders.get(world);
    }
    
    public static Map<String, BorderData> getBorders() {
        return new LinkedHashMap<String, BorderData>(Config.borders);
    }
    
    public static void setMessage(final String msg) {
        updateMessage(msg);
        save(true);
    }
    
    public static void updateMessage(final String msg) {
        Config.message = msg;
        Config.messageFmt = replaceAmpColors(msg);
        Config.messageClean = stripAmpColors(msg);
    }
    
    public static String Message() {
        return Config.messageFmt;
    }
    
    public static String MessageRaw() {
        return Config.message;
    }
    
    public static String MessageClean() {
        return Config.messageClean;
    }
    
    public static void setShape(final boolean round) {
        Config.shapeRound = round;
        log("Set default border shape to " + ShapeName());
        save(true);
        DynMapFeatures.showAllBorders();
    }
    
    public static boolean ShapeRound() {
        return Config.shapeRound;
    }
    
    public static String ShapeName() {
        return ShapeName(Config.shapeRound);
    }
    
    public static String ShapeName(final Boolean round) {
        if (round == null) {
            return "default";
        }
        return round ? "elliptic/round" : "rectangular/square";
    }
    
    public static void setDebug(final boolean debugMode) {
        Config.DEBUG = debugMode;
        log("Debug mode " + (Config.DEBUG ? "enabled" : "disabled"));
        save(true);
    }
    
    public static boolean Debug() {
        return Config.DEBUG;
    }
    
    public static void setWhooshEffect(final boolean enable) {
        Config.whooshEffect = enable;
        log("\"Whoosh\" knockback effect " + (enable ? "enabled" : "disabled"));
        save(true);
    }
    
    public static boolean whooshEffect() {
        return Config.whooshEffect;
    }
    
    public static void showWhooshEffect(final Location loc) {
        if (!whooshEffect()) {
            return;
        }
        final World world = loc.getWorld();
        world.playEffect(loc, Effect.ENDER_SIGNAL, 0);
        world.playEffect(loc, Effect.ENDER_SIGNAL, 0);
        world.playEffect(loc, Effect.SMOKE, 4);
        world.playEffect(loc, Effect.SMOKE, 4);
        world.playEffect(loc, Effect.SMOKE, 4);
        world.playEffect(loc, Effect.GHAST_SHOOT, 0);
    }
    
    public static void setPreventBlockPlace(final boolean enable) {
        if (Config.preventBlockPlace != enable) {
            WorldBorder.plugin.enableBlockPlaceListener(enable);
        }
        Config.preventBlockPlace = enable;
        log("prevent block place " + (enable ? "enabled" : "disabled"));
        save(true);
    }
    
    public static void setPreventMobSpawn(final boolean enable) {
        if (Config.preventMobSpawn != enable) {
            WorldBorder.plugin.enableMobSpawnListener(enable);
        }
        Config.preventMobSpawn = enable;
        log("prevent mob spawn " + (enable ? "enabled" : "disabled"));
        save(true);
    }
    
    public static boolean preventBlockPlace() {
        return Config.preventBlockPlace;
    }
    
    public static boolean preventMobSpawn() {
        return Config.preventMobSpawn;
    }
    
    public static boolean getIfPlayerKill() {
        return Config.killPlayer;
    }
    
    public static boolean getDenyEnderpearl() {
        return Config.denyEnderpearl;
    }
    
    public static void setDenyEnderpearl(final boolean enable) {
        Config.denyEnderpearl = enable;
        log("Direct cancellation of ender pearls thrown past the border " + (enable ? "enabled" : "disabled"));
        save(true);
    }
    
    public static void setPortalRedirection(final boolean enable) {
        Config.portalRedirection = enable;
        log("Portal redirection " + (enable ? "enabled" : "disabled"));
        save(true);
    }
    
    public static boolean portalRedirection() {
        return Config.portalRedirection;
    }
    
    public static void setKnockBack(final double numBlocks) {
        Config.knockBack = numBlocks;
        log("Knockback set to " + Config.knockBack + " blocks inside the border.");
        save(true);
    }
    
    public static double KnockBack() {
        return Config.knockBack;
    }
    
    public static void setTimerTicks(final int ticks) {
        Config.timerTicks = ticks;
        log("Timer delay set to " + Config.timerTicks + " tick(s). That is roughly " + Config.timerTicks * 50 + "ms / " + Config.timerTicks * 50.0 / 1000.0 + " seconds.");
        StartBorderTimer();
        save(true);
    }
    
    public static int TimerTicks() {
        return Config.timerTicks;
    }
    
    public static void setRemountTicks(final int ticks) {
        Config.remountDelayTicks = ticks;
        if (Config.remountDelayTicks == 0) {
            log("Remount delay set to 0. Players will be left dismounted when knocked back from the border while on a vehicle.");
        }
        else {
            log("Remount delay set to " + Config.remountDelayTicks + " tick(s). That is roughly " + Config.remountDelayTicks * 50 + "ms / " + Config.remountDelayTicks * 50.0 / 1000.0 + " seconds.");
            if (ticks < 10) {
                logWarn("setting the remount delay to less than 10 (and greater than 0) is not recommended. This can lead to nasty client glitches.");
            }
        }
        save(true);
    }
    
    public static int RemountTicks() {
        return Config.remountDelayTicks;
    }
    
    public static void setFillAutosaveFrequency(final int seconds) {
        Config.fillAutosaveFrequency = seconds;
        if (Config.fillAutosaveFrequency == 0) {
            log("World autosave frequency during Fill process set to 0, disabling it. Note that much progress can be lost this way if there is a bug or crash in the world generation process from Bukkit or any world generation plugin you use.");
        }
        else {
            log("World autosave frequency during Fill process set to " + Config.fillAutosaveFrequency + " seconds (rounded to a multiple of 5). New chunks generated by the Fill process will be forcibly saved to disk this often to prevent loss of progress due to bugs or crashes in the world generation process.");
        }
        save(true);
    }
    
    public static int FillAutosaveFrequency() {
        return Config.fillAutosaveFrequency;
    }
    
    public static void setDynmapBorderEnabled(final boolean enable) {
        Config.dynmapEnable = enable;
        log("DynMap border display is now " + (enable ? "enabled" : "disabled"));
        save(true);
        DynMapFeatures.showAllBorders();
    }
    
    public static boolean DynmapBorderEnabled() {
        return Config.dynmapEnable;
    }
    
    public static void setDynmapMessage(final String msg) {
        Config.dynmapMessage = msg;
        log("DynMap border label is now set to: " + msg);
        save(true);
        DynMapFeatures.showAllBorders();
    }
    
    public static String DynmapMessage() {
        return Config.dynmapMessage;
    }
    
    public static boolean DynmapHideByDefault() {
        return Config.dynmapHideByDefault;
    }
    
    public static int DynmapPriority() {
        return Config.dynmapPriority;
    }
    
    public static void setPlayerBypass(final UUID player, final boolean bypass) {
        if (bypass) {
            Config.bypassPlayers.add(player);
        }
        else {
            Config.bypassPlayers.remove(player);
        }
        save(true);
    }
    
    public static boolean isPlayerBypassing(final UUID player) {
        return Config.bypassPlayers.contains(player);
    }
    
    public static ArrayList<UUID> getPlayerBypassList() {
        return new ArrayList<UUID>(Config.bypassPlayers);
    }
    
    private static void importBypassStringList(final List<String> strings) {
        for (final String string : strings) {
            Config.bypassPlayers.add(UUID.fromString(string));
        }
    }
    
    private static ArrayList<String> exportBypassStringList() {
        final ArrayList<String> strings = new ArrayList<String>();
        for (final UUID uuid : Config.bypassPlayers) {
            strings.add(uuid.toString());
        }
        return strings;
    }
    
    public static boolean isBorderTimerRunning() {
        return Config.borderTask != -1 && (Config.plugin.getServer().getScheduler().isQueued(Config.borderTask) || Config.plugin.getServer().getScheduler().isCurrentlyRunning(Config.borderTask));
    }
    
    public static void StartBorderTimer() {
        StopBorderTimer(false);
        Config.borderTask = Config.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Config.plugin, (Runnable)new BorderCheckTask(), (long)Config.timerTicks, (long)Config.timerTicks);
        if (Config.borderTask == -1) {
            logWarn("Failed to start timed border-checking task! This will prevent the plugin from working. Try restarting Bukkit.");
        }
        logConfig("Border-checking timed task started.");
    }
    
    public static void StopBorderTimer() {
        StopBorderTimer(true);
    }
    
    public static void StopBorderTimer(final boolean logIt) {
        if (Config.borderTask == -1) {
            return;
        }
        Config.plugin.getServer().getScheduler().cancelTask(Config.borderTask);
        Config.borderTask = -1;
        if (logIt) {
            logConfig("Border-checking timed task stopped.");
        }
    }
    
    public static void StopFillTask() {
        if (Config.fillTask != null && Config.fillTask.valid()) {
            Config.fillTask.cancel();
        }
    }
    
    public static void StoreFillTask() {
        save(false, true);
    }
    
    public static void UnStoreFillTask() {
        save(false);
    }
    
    public static void RestoreFillTask(final String world, final int fillDistance, final int chunksPerRun, final int tickFrequency, final int x, final int z, final int length, final int total, final boolean forceLoad) {
        Config.fillTask = new WorldFillTask(Config.plugin.getServer(), null, world, fillDistance, chunksPerRun, tickFrequency, forceLoad);
        if (Config.fillTask.valid()) {
            Config.fillTask.continueProgress(x, z, length, total);
            final int task = Config.plugin.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Config.plugin, (Runnable)Config.fillTask, 20L, (long)tickFrequency);
            Config.fillTask.setTaskID(task);
        }
    }
    
    public static void RestoreFillTask(final String world, final int fillDistance, final int chunksPerRun, final int tickFrequency, final int x, final int z, final int length, final int total) {
        RestoreFillTask(world, fillDistance, chunksPerRun, tickFrequency, x, z, length, total, false);
    }
    
    public static void StopTrimTask() {
        if (Config.trimTask != null && Config.trimTask.valid()) {
            Config.trimTask.cancel();
        }
    }
    
    public static int AvailableMemory() {
        return (int)((Config.rt.maxMemory() - Config.rt.totalMemory() + Config.rt.freeMemory()) / 1048576L);
    }
    
    public static boolean AvailableMemoryTooLow() {
        return AvailableMemory() < Config.fillMemoryTolerance;
    }
    
    public static boolean HasPermission(final Player player, final String request) {
        return HasPermission(player, request, true);
    }
    
    public static boolean HasPermission(final Player player, final String request, final boolean notify) {
        if (player == null) {
            return true;
        }
        if (player.hasPermission("worldborder." + request)) {
            return true;
        }
        if (notify) {
            player.sendMessage("You do not have sufficient permissions.");
        }
        return false;
    }
    
    public static String replaceAmpColors(final String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
    
    public static String stripAmpColors(final String message) {
        return message.replaceAll("(?i)&([a-fk-or0-9])", "");
    }
    
    public static void log(final Level lvl, final String text) {
        Config.wbLog.log(lvl, text);
    }
    
    public static void log(final String text) {
        log(Level.INFO, text);
    }
    
    public static void logWarn(final String text) {
        log(Level.WARNING, text);
    }
    
    public static void logConfig(final String text) {
        log(Level.INFO, "[CONFIG] " + text);
    }
    
    public static void load(final WorldBorder master, final boolean logIt) {
        Config.plugin = master;
        Config.wbLog = Config.plugin.getLogger();
        Config.plugin.reloadConfig();
        Config.cfg = Config.plugin.getConfig();
        final int cfgVersion = Config.cfg.getInt("cfg-version", 11);
        String msg = Config.cfg.getString("message");
        Config.shapeRound = Config.cfg.getBoolean("round-border", true);
        Config.DEBUG = Config.cfg.getBoolean("debug-mode", false);
        Config.whooshEffect = Config.cfg.getBoolean("whoosh-effect", true);
        Config.portalRedirection = Config.cfg.getBoolean("portal-redirection", true);
        Config.knockBack = Config.cfg.getDouble("knock-back-dist", 3.0);
        Config.timerTicks = Config.cfg.getInt("timer-delay-ticks", 5);
        Config.remountDelayTicks = Config.cfg.getInt("remount-delay-ticks", 0);
        Config.dynmapEnable = Config.cfg.getBoolean("dynmap-border-enabled", true);
        Config.dynmapMessage = Config.cfg.getString("dynmap-border-message", "The border of the world.");
        Config.dynmapHideByDefault = Config.cfg.getBoolean("dynmap-border-hideByDefault", false);
        Config.dynmapPriority = Config.cfg.getInt("dynmap-border-priority", 0);
        logConfig("Using " + ShapeName() + " border, knockback of " + Config.knockBack + " blocks, and timer delay of " + Config.timerTicks);
        Config.killPlayer = Config.cfg.getBoolean("player-killed-bad-spawn", false);
        Config.denyEnderpearl = Config.cfg.getBoolean("deny-enderpearl", true);
        Config.fillAutosaveFrequency = Config.cfg.getInt("fill-autosave-frequency", 30);
        importBypassStringList(Config.cfg.getStringList("bypass-list-uuids"));
        Config.fillMemoryTolerance = Config.cfg.getInt("fill-memory-tolerance", 500);
        Config.preventBlockPlace = Config.cfg.getBoolean("prevent-block-place");
        Config.preventMobSpawn = Config.cfg.getBoolean("prevent-mob-spawn");
        StartBorderTimer();
        Config.borders.clear();
        if (msg == null || msg.isEmpty()) {
            logConfig("Configuration not present, creating new file.");
            msg = "&cYou have reached the edge of this world.";
            updateMessage(msg);
            save(false);
            return;
        }
        if (cfgVersion < 8 && !msg.substring(0, 1).equals("&")) {
            updateMessage("&c" + msg);
        }
        else {
            updateMessage(msg);
        }
        if (cfgVersion < 10) {
            Config.denyEnderpearl = true;
        }
        if (cfgVersion < 11) {
            Config.cfg.set("bypass-list", (Object)null);
        }
        final ConfigurationSection worlds = Config.cfg.getConfigurationSection("worlds");
        if (worlds != null) {
            final Set<String> worldNames = worlds.getKeys(false);
            for (String worldName : worldNames) {
                final ConfigurationSection bord = worlds.getConfigurationSection(worldName);
                if (cfgVersion > 3) {
                    worldName = worldName.replace("<", ".");
                }
                if (bord.isSet("radius") && !bord.isSet("radiusX")) {
                    final int radius = bord.getInt("radius");
                    bord.set("radiusX", (Object)radius);
                    bord.set("radiusZ", (Object)radius);
                }
                final Boolean overrideShape = (Boolean)bord.get("shape-round");
                final boolean wrap = bord.getBoolean("wrapping", false);
                final BorderData border = new BorderData(bord.getDouble("x", 0.0), bord.getDouble("z", 0.0), bord.getInt("radiusX", 0), bord.getInt("radiusZ", 0), overrideShape, wrap);
                Config.borders.put(worldName, border);
                logConfig(BorderDescription(worldName));
            }
        }
        final ConfigurationSection storedFillTask = Config.cfg.getConfigurationSection("fillTask");
        if (storedFillTask != null) {
            final String worldName2 = storedFillTask.getString("world");
            final int fillDistance = storedFillTask.getInt("fillDistance", 176);
            final int chunksPerRun = storedFillTask.getInt("chunksPerRun", 5);
            final int tickFrequency = storedFillTask.getInt("tickFrequency", 20);
            final int fillX = storedFillTask.getInt("x", 0);
            final int fillZ = storedFillTask.getInt("z", 0);
            final int fillLength = storedFillTask.getInt("length", 0);
            final int fillTotal = storedFillTask.getInt("total", 0);
            final boolean forceLoad = storedFillTask.getBoolean("forceLoad", false);
            RestoreFillTask(worldName2, fillDistance, chunksPerRun, tickFrequency, fillX, fillZ, fillLength, fillTotal, forceLoad);
            save(false);
        }
        if (logIt) {
            logConfig("Configuration loaded.");
        }
        if (cfgVersion < 11) {
            save(false);
        }
    }
    
    public static void save(final boolean logIt) {
        save(logIt, false);
    }
    
    public static void save(final boolean logIt, final boolean storeFillTask) {
        if (Config.cfg == null) {
            return;
        }
        Config.cfg.set("cfg-version", (Object)11);
        Config.cfg.set("message", (Object)Config.message);
        Config.cfg.set("round-border", (Object)Config.shapeRound);
        Config.cfg.set("debug-mode", (Object)Config.DEBUG);
        Config.cfg.set("whoosh-effect", (Object)Config.whooshEffect);
        Config.cfg.set("portal-redirection", (Object)Config.portalRedirection);
        Config.cfg.set("knock-back-dist", (Object)Config.knockBack);
        Config.cfg.set("timer-delay-ticks", (Object)Config.timerTicks);
        Config.cfg.set("remount-delay-ticks", (Object)Config.remountDelayTicks);
        Config.cfg.set("dynmap-border-enabled", (Object)Config.dynmapEnable);
        Config.cfg.set("dynmap-border-message", (Object)Config.dynmapMessage);
        Config.cfg.set("dynmap-border-hideByDefault", (Object)Config.dynmapHideByDefault);
        Config.cfg.set("dynmap-border-priority", (Object)Config.dynmapPriority);
        Config.cfg.set("player-killed-bad-spawn", (Object)Config.killPlayer);
        Config.cfg.set("deny-enderpearl", (Object)Config.denyEnderpearl);
        Config.cfg.set("fill-autosave-frequency", (Object)Config.fillAutosaveFrequency);
        Config.cfg.set("bypass-list-uuids", (Object)exportBypassStringList());
        Config.cfg.set("fill-memory-tolerance", (Object)Config.fillMemoryTolerance);
        Config.cfg.set("prevent-block-place", (Object)Config.preventBlockPlace);
        Config.cfg.set("prevent-mob-spawn", (Object)Config.preventMobSpawn);
        Config.cfg.set("worlds", (Object)null);
        for (Map.Entry<String, BorderData> stringBorderDataEntry : Config.borders.entrySet()) {
            final String name = stringBorderDataEntry.getKey().replace(".", "<");
            final BorderData bord = stringBorderDataEntry.getValue();
            Config.cfg.set("worlds." + name + ".x", (Object)bord.getX());
            Config.cfg.set("worlds." + name + ".z", (Object)bord.getZ());
            Config.cfg.set("worlds." + name + ".radiusX", (Object)bord.getRadiusX());
            Config.cfg.set("worlds." + name + ".radiusZ", (Object)bord.getRadiusZ());
            Config.cfg.set("worlds." + name + ".wrapping", (Object)bord.getWrapping());
            if (bord.getShape() != null) {
                Config.cfg.set("worlds." + name + ".shape-round", (Object)bord.getShape());
            }
        }
        if (storeFillTask && Config.fillTask != null && Config.fillTask.valid()) {
            Config.cfg.set("fillTask.world", (Object)Config.fillTask.refWorld());
            Config.cfg.set("fillTask.fillDistance", (Object)Config.fillTask.refFillDistance());
            Config.cfg.set("fillTask.chunksPerRun", (Object)Config.fillTask.refChunksPerRun());
            Config.cfg.set("fillTask.tickFrequency", (Object)Config.fillTask.refTickFrequency());
            Config.cfg.set("fillTask.x", (Object)Config.fillTask.refX());
            Config.cfg.set("fillTask.z", (Object)Config.fillTask.refZ());
            Config.cfg.set("fillTask.length", (Object)Config.fillTask.refLength());
            Config.cfg.set("fillTask.total", (Object)Config.fillTask.refTotal());
            Config.cfg.set("fillTask.forceLoad", (Object)Config.fillTask.refForceLoad());
        }
        else {
            Config.cfg.set("fillTask", (Object)null);
        }
        Config.plugin.saveConfig();
        if (logIt) {
            logConfig("Configuration saved.");
        }
    }
    
    static {
        Config.cfg = null;
        Config.wbLog = null;
        Config.coord = new DecimalFormat("0.0");
        Config.borderTask = -1;
        Config.fillTask = null;
        Config.trimTask = null;
        rt = Runtime.getRuntime();
        Config.shapeRound = true;
        borders = Collections.synchronizedMap(new LinkedHashMap<String, BorderData>());
        bypassPlayers = Collections.synchronizedSet(new LinkedHashSet<UUID>());
        Config.DEBUG = false;
        Config.knockBack = 3.0;
        Config.timerTicks = 4;
        Config.whooshEffect = true;
        Config.portalRedirection = true;
        Config.dynmapEnable = true;
        Config.dynmapPriority = 0;
        Config.dynmapHideByDefault = false;
        Config.remountDelayTicks = 0;
        Config.killPlayer = false;
        Config.denyEnderpearl = false;
        Config.fillAutosaveFrequency = 30;
        Config.fillMemoryTolerance = 500;
        Config.preventBlockPlace = false;
        Config.preventMobSpawn = false;
    }
}
