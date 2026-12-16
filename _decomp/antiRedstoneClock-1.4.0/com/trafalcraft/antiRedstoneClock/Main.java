// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock;

import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.Collection;
import com.trafalcraft.antiRedstoneClock.commands.CreateSignWhenClockIsBreak;
import com.trafalcraft.antiRedstoneClock.commands.AutoRemoveDetectedClock;
import com.trafalcraft.antiRedstoneClock.commands.NotifyAdmin;
import com.trafalcraft.antiRedstoneClock.commands.SetDelay;
import com.trafalcraft.antiRedstoneClock.commands.SetMaxPulses;
import com.trafalcraft.antiRedstoneClock.commands.CheckList;
import com.trafalcraft.antiRedstoneClock.commands.Reload;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.trafalcraft.antiRedstoneClock.listener.RedstoneListener;
import com.trafalcraft.antiRedstoneClock.listener.PistonListener;
import com.trafalcraft.antiRedstoneClock.listener.ObserverListener;
import com.trafalcraft.antiRedstoneClock.listener.ComparatorListener;
import org.bukkit.Material;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.trafalcraft.antiRedstoneClock.util.plotSquared.VersionPlotSquared;
import com.trafalcraft.antiRedstoneClock.util.CheckTPS;
import org.yaml.snakeyaml.error.YAMLException;
import com.trafalcraft.antiRedstoneClock.util.Msg;
import org.bukkit.plugin.Plugin;
import com.trafalcraft.antiRedstoneClock.util.bukkit.Metrics;
import com.trafalcraft.antiRedstoneClock.util.worldGuard.VersionWG;
import java.util.ArrayList;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin
{
    private static Main instance;
    private static final ArrayList<String> ignoredWorlds;
    private static final ArrayList<String> ignoredRegions;
    
    public void onLoad() {
        super.onLoad();
        (Main.instance = this).saveDefaultConfig();
        Main.instance.getConfig().options().copyDefaults(true);
        Main.instance.saveConfig();
        Main.instance.reloadConfig();
        if (VersionWG.getInstance().getWG() != null) {
            this.getLogger().info(String.format("WorldGuard %s found", VersionWG.getInstance().getWG().getVersion()));
            if (VersionWG.getInstance().getWG().registerFlag()) {
                this.getLogger().info("Flag antiredstoneclock registered");
            }
            else {
                this.getLogger().severe("An error occurred while registering antiredstoneclock flag");
            }
        }
    }
    
    public void onEnable() {
        final long startTime = System.currentTimeMillis();
        if (Main.instance.getConfig().getBoolean("metrics")) {
            this.getLogger().info("Enabling Metrics");
            try {
                Class.forName("com.trafalcraft.antiRedstoneClock.util.bukkit.Metrics");
                final Metrics metrics = new Metrics((Plugin)this, 3091);
                this.initMetricsChart(metrics);
                this.getLogger().info("Metrics loaded");
            }
            catch (final Exception e) {
                this.getLogger().info("An error occured while trying to enable metrics. Skipping...");
            }
        }
        try {
            Msg.load();
        }
        catch (final YAMLException e2) {
            e2.printStackTrace();
        }
        this.registerPluginEvents();
        CheckTPS.initCheckTPS(Main.instance.getConfig().getInt("checkTPS.minimumTPS"), Main.instance.getConfig().getInt("checkTPS.maximumTPS"), Main.instance.getConfig().getInt("checkTPS.intervalInSecond"));
        if (VersionPlotSquared.getInstance().getPlotSquared() != null) {
            VersionPlotSquared.getInstance().getPlotSquared().init();
            this.getLogger().info(String.format("PlotSquared %s found and flag loaded", VersionPlotSquared.getInstance().getPlotSquared().getVersion()));
        }
        final long endTime = System.currentTimeMillis();
        final long duration = endTime - startTime;
        this.getLogger().info(String.format("Plugin loaded in %d ms", duration));
    }
    
    private void registerPluginEvents() {
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PlayerListener(), (Plugin)this);
        if (Main.instance.getConfig().getBoolean("checkedClock.comparator")) {
            Material comparator = Material.getMaterial("COMPARATOR");
            if (comparator != null) {
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new ComparatorListener(comparator), (Plugin)this);
            }
            else {
                comparator = Material.getMaterial("REDSTONE_COMPARATOR_OFF");
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new ComparatorListener(comparator), (Plugin)this);
                final Material comparator2 = Material.getMaterial("REDSTONE_COMPARATOR_ON");
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new ComparatorListener(comparator2), (Plugin)this);
            }
        }
        if (Material.getMaterial("OBSERVER") != null && Main.instance.getConfig().getBoolean("checkedClock.observer")) {
            Bukkit.getServer().getPluginManager().registerEvents((Listener)new ObserverListener(), (Plugin)this);
        }
        if (Main.instance.getConfig().getBoolean("checkedClock.piston")) {
            Bukkit.getServer().getPluginManager().registerEvents((Listener)new PistonListener(), (Plugin)this);
        }
        if (Main.instance.getConfig().getBoolean("checkedClock.redstoneAndRepeater")) {
            Material repeater = Material.getMaterial("REPEATER");
            if (repeater != null) {
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new RedstoneListener(repeater), (Plugin)this);
            }
            else {
                repeater = Material.getMaterial("DIODE_BLOCK_ON");
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new RedstoneListener(repeater), (Plugin)this);
                final Material repeater2 = Material.getMaterial("DIODE_BLOCK_OFF");
                Bukkit.getServer().getPluginManager().registerEvents((Listener)new RedstoneListener(repeater2), (Plugin)this);
            }
        }
    }
    
    public void onDisable() {
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        boolean validCMD = true;
        if (cmd.getName().equalsIgnoreCase("antiredstoneclock")) {
            if (sender.isOp() || sender.hasPermission("antiRedstoneClock.Admin")) {
                if (args.length == 0) {
                    Msg.getHelp(sender);
                    validCMD = false;
                }
                else {
                    final String upperCase = args[0].toUpperCase();
                    switch (upperCase) {
                        case "RELOAD": {
                            Reload.getInstance().performCMD(sender);
                            break;
                        }
                        case "CHECKLIST": {
                            CheckList.getInstance().performCMD(sender, args);
                            break;
                        }
                        case "SETMAXPULSES": {
                            SetMaxPulses.getInstance().performCMD(sender, args);
                            break;
                        }
                        case "SETDELAY": {
                            SetDelay.getInstance().performCMD(sender, args);
                            break;
                        }
                        case "NOTIFYADMIN": {
                            NotifyAdmin.getInstance().performCMD(sender, args);
                            break;
                        }
                        case "AUTOREMOVEDETECTEDCLOCK": {
                            AutoRemoveDetectedClock.getInstance().performCMD(sender, args);
                            break;
                        }
                        case "CREATESIGNWHENCLOCKISBREAK": {
                            CreateSignWhenClockIsBreak.getInstance().performCMD(sender, args);
                            break;
                        }
                        default: {
                            Msg.getHelp(sender);
                            validCMD = false;
                            break;
                        }
                    }
                }
            }
            else {
                sender.sendMessage(Msg.UNKNOWN_CMD.toString());
                validCMD = false;
            }
        }
        else {
            sender.sendMessage(Msg.UNKNOWN_CMD.toString());
            validCMD = false;
        }
        return validCMD;
    }
    
    public static Main getInstance() {
        return Main.instance;
    }
    
    public static Collection<String> getIgnoredWorlds() {
        return Main.ignoredWorlds;
    }
    
    public static Collection<String> getIgnoredRegions() {
        return Main.ignoredRegions;
    }
    
    public void initMetricsChart(final Metrics metrics) {
        metrics.addCustomChart(new Metrics.SimplePie("worldguard_version", new Callable<String>() {
            @Override
            public String call() throws Exception {
                return VersionWG.getInstance().getWG().getVersion();
            }
        }));
        metrics.addCustomChart(new Metrics.SimplePie("plotsquared_version", new Callable<String>() {
            @Override
            public String call() throws Exception {
                return VersionPlotSquared.getInstance().getPlotSquared().getVersion();
            }
        }));
        metrics.addCustomChart(new Metrics.DrilldownPie("config_maxpulses", () -> {
            final HashMap<String, Map<String, Integer>> map = (HashMap<String, Map<String, Integer>>)new HashMap<String, HashMap<String, Integer>>();
            final HashMap<String, Integer> entry = new HashMap<String, Integer>();
            final int maxPulses = getInstance().getConfig().getInt("MaxPulses");
            if (maxPulses < 100) {
                entry.put(Integer.toString(maxPulses), 1);
                map.put("<100", entry);
            }
            else if (maxPulses < 500) {
                entry.put(Integer.toString(maxPulses), 1);
                map.put("<500", entry);
            }
            else if (maxPulses < 1000) {
                entry.put(Integer.toString(maxPulses), 1);
                map.put("<1000", entry);
            }
            else if (maxPulses < 10000) {
                entry.put(Integer.toString(maxPulses), 1);
                map.put("<10000", entry);
            }
            return map;
        }));
        metrics.addCustomChart(new Metrics.DrilldownPie("config_delay", () -> {
            final HashMap<String, Map<String, Integer>> map2 = (HashMap<String, Map<String, Integer>>)new HashMap<String, HashMap<String, Integer>>();
            final HashMap<String, Integer> entry2 = new HashMap<String, Integer>();
            final int delay = getInstance().getConfig().getInt("Delay");
            if (delay < 100) {
                entry2.put(Integer.toString(delay), 1);
                map2.put("<100", entry2);
            }
            else if (delay < 500) {
                entry2.put(Integer.toString(delay), 1);
                map2.put("<500", entry2);
            }
            else if (delay < 1000) {
                entry2.put(Integer.toString(delay), 1);
                map2.put("<1000", entry2);
            }
            else if (delay < 10000) {
                entry2.put(Integer.toString(delay), 1);
                map2.put("<10000", entry2);
            }
            return map2;
        }));
    }
    
    static {
        ignoredWorlds = new ArrayList<String>();
        ignoredRegions = new ArrayList<String>();
    }
}
