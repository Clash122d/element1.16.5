// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import com.sk89q.util.StringUtil;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.FileOutputStream;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.registry.LegacyMapper;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.Set;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.nio.file.Path;
import java.io.File;
import java.util.Properties;
import com.sk89q.worldedit.util.report.Unreported;
import org.apache.logging.log4j.Logger;
import com.sk89q.worldedit.LocalConfiguration;

public class PropertiesConfiguration extends LocalConfiguration
{
    @Unreported
    private static final Logger LOGGER;
    @Unreported
    protected Properties properties;
    @Unreported
    protected File path;
    
    public PropertiesConfiguration(final Path path) {
        this.path = path.toFile();
        this.properties = new Properties();
    }
    
    @Deprecated
    public PropertiesConfiguration(final File path) {
        this(path.toPath());
    }
    
    @Override
    public void load() {
        try (final InputStream stream = new FileInputStream(this.path)) {
            this.properties.load(stream);
        }
        catch (final FileNotFoundException ex) {}
        catch (final IOException e) {
            PropertiesConfiguration.LOGGER.warn("Failed to read configuration", (Throwable)e);
        }
        this.loadExtra();
        this.profile = this.getBool("profile", this.profile);
        this.traceUnflushedSessions = this.getBool("trace-unflushed-sessions", this.traceUnflushedSessions);
        this.disallowedBlocks = this.getStringSet("disallowed-blocks", this.getDefaultDisallowedBlocks()).stream().map(s -> s.contains(":") ? s.toLowerCase(Locale.ROOT) : ("minecraft:" + s).toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        this.defaultChangeLimit = this.getInt("default-max-changed-blocks", this.defaultChangeLimit);
        this.maxChangeLimit = this.getInt("max-changed-blocks", this.maxChangeLimit);
        this.defaultVerticalHeight = this.getInt("default-vertical-height", this.defaultVerticalHeight);
        this.defaultMaxPolygonalPoints = this.getInt("default-max-polygon-points", this.defaultMaxPolygonalPoints);
        this.maxPolygonalPoints = this.getInt("max-polygon-points", this.maxPolygonalPoints);
        this.defaultMaxPolyhedronPoints = this.getInt("default-max-polyhedron-points", this.defaultMaxPolyhedronPoints);
        this.maxPolyhedronPoints = this.getInt("max-polyhedron-points", this.maxPolyhedronPoints);
        this.shellSaveType = this.getString("shell-save-type", this.shellSaveType);
        this.maxRadius = this.getInt("max-radius", this.maxRadius);
        this.maxSuperPickaxeSize = this.getInt("max-super-pickaxe-size", this.maxSuperPickaxeSize);
        this.maxBrushRadius = this.getInt("max-brush-radius", this.maxBrushRadius);
        this.logCommands = this.getBool("log-commands", this.logCommands);
        this.logFile = this.getString("log-file", this.logFile);
        this.logFormat = this.getString("log-format", this.logFormat);
        this.registerHelp = this.getBool("register-help", this.registerHelp);
        this.wandItem = this.getString("wand-item", this.wandItem).toLowerCase(Locale.ROOT);
        try {
            this.wandItem = LegacyMapper.getInstance().getItemFromLegacy(Integer.parseInt(this.wandItem)).getId();
        }
        catch (final Throwable t2) {}
        this.superPickaxeDrop = this.getBool("super-pickaxe-drop-items", this.superPickaxeDrop);
        this.superPickaxeManyDrop = this.getBool("super-pickaxe-many-drop-items", this.superPickaxeManyDrop);
        this.useInventory = this.getBool("use-inventory", this.useInventory);
        this.useInventoryOverride = this.getBool("use-inventory-override", this.useInventoryOverride);
        this.useInventoryCreativeOverride = this.getBool("use-inventory-creative-override", this.useInventoryCreativeOverride);
        this.navigationWand = this.getString("nav-wand-item", this.navigationWand).toLowerCase(Locale.ROOT);
        try {
            this.navigationWand = LegacyMapper.getInstance().getItemFromLegacy(Integer.parseInt(this.navigationWand)).getId();
        }
        catch (final Throwable t3) {}
        this.navigationWandMaxDistance = this.getInt("nav-wand-distance", this.navigationWandMaxDistance);
        this.navigationUseGlass = this.getBool("nav-use-glass", this.navigationUseGlass);
        this.scriptTimeout = this.getInt("scripting-timeout", this.scriptTimeout);
        this.calculationTimeout = this.getInt("calculation-timeout", this.calculationTimeout);
        this.maxCalculationTimeout = this.getInt("max-calculation-timeout", this.maxCalculationTimeout);
        this.saveDir = this.getString("schematic-save-dir", this.saveDir);
        this.scriptsDir = this.getString("craftscript-dir", this.scriptsDir);
        this.butcherDefaultRadius = this.getInt("butcher-default-radius", this.butcherDefaultRadius);
        this.butcherMaxRadius = this.getInt("butcher-max-radius", this.butcherMaxRadius);
        this.allowSymlinks = this.getBool("allow-symbolic-links", this.allowSymlinks);
        this.serverSideCUI = this.getBool("server-side-cui", this.serverSideCUI);
        this.extendedYLimit = this.getBool("extended-y-limit", this.extendedYLimit);
        this.setDefaultLocaleName(this.getString("default-locale", this.defaultLocaleName));
        LocalSession.MAX_HISTORY_SIZE = Math.max(15, this.getInt("history-size", 15));
        final String snapshotsDir = this.getString("snapshots-dir", "");
        final boolean experimentalSnapshots = this.getBool("snapshots-experimental", false);
        this.initializeSnapshotConfiguration(snapshotsDir, experimentalSnapshots);
        this.path.getParentFile().mkdirs();
        try (final OutputStream output = new FileOutputStream(this.path)) {
            this.properties.store(output, "Don't put comments; they get removed");
        }
        catch (final IOException e2) {
            PropertiesConfiguration.LOGGER.warn("Failed to write configuration", (Throwable)e2);
        }
    }
    
    protected void loadExtra() {
    }
    
    protected String getString(final String key, String def) {
        if (def == null) {
            def = "";
        }
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, def);
            return def;
        }
        return val;
    }
    
    protected boolean getBool(final String key, final boolean def) {
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, def ? "true" : "false");
            return def;
        }
        return val.equalsIgnoreCase("true") || val.equals("1");
    }
    
    protected int getInt(final String key, final int def) {
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, String.valueOf(def));
            return def;
        }
        try {
            return Integer.parseInt(val);
        }
        catch (final NumberFormatException e) {
            this.properties.setProperty(key, String.valueOf(def));
            return def;
        }
    }
    
    protected double getDouble(final String key, final double def) {
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, String.valueOf(def));
            return def;
        }
        try {
            return Double.parseDouble(val);
        }
        catch (final NumberFormatException e) {
            this.properties.setProperty(key, String.valueOf(def));
            return def;
        }
    }
    
    protected Set<Integer> getIntSet(final String key, final int[] def) {
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, StringUtil.joinString(def, ",", 0));
            final Set<Integer> set = new HashSet<Integer>();
            for (final int i : def) {
                set.add(i);
            }
            return set;
        }
        final Set<Integer> set = new HashSet<Integer>();
        final String[] split;
        final String[] parts = split = val.split(",");
        for (final String part : split) {
            try {
                final int v = Integer.parseInt(part.trim());
                set.add(v);
            }
            catch (final NumberFormatException ex) {}
        }
        return set;
    }
    
    protected Set<String> getStringSet(final String key, final String[] def) {
        final String val = this.properties.getProperty(key);
        if (val == null) {
            this.properties.setProperty(key, StringUtil.joinString(def, ",", 0));
            return new HashSet<String>(Arrays.asList(def));
        }
        final Set<String> set = new HashSet<String>();
        final String[] split;
        final String[] parts = split = val.split(",");
        for (final String part : split) {
            try {
                final String v = part.trim();
                set.add(v);
            }
            catch (final NumberFormatException ex) {}
        }
        return set;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
