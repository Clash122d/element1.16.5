// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service;

import java.util.Collection;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import java.util.Iterator;
import java.io.InputStream;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfigurationOptions;
import org.bukkit.configuration.Configuration;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;
import java.util.ArrayList;
import dev.geco.gsit.GSitMain;
import java.util.List;
import org.bukkit.Material;
import java.util.HashMap;

public class ConfigService
{
    public String L_LANG;
    public boolean L_CLIENT_LANG;
    public boolean CHECK_FOR_UPDATE;
    public boolean DEBUG;
    public boolean GET_UP_DAMAGE;
    public boolean GET_UP_SNEAK;
    public boolean GET_UP_RETURN;
    public boolean GET_UP_BREAK;
    public boolean ALLOW_UNSAFE;
    public boolean SAME_BLOCK_REST;
    public boolean CENTER_BLOCK;
    public boolean CUSTOM_MESSAGE;
    public final HashMap<Material, Double> S_SITMATERIALS;
    public boolean S_BOTTOM_PART_ONLY;
    public boolean S_EMPTY_HAND_ONLY;
    public double S_MAX_DISTANCE;
    public boolean S_DEFAULT_SIT_MODE;
    public boolean PS_ALLOW_SIT;
    public boolean PS_ALLOW_SIT_NPC;
    public long PS_MAX_STACK;
    public boolean PS_SNEAK_EJECTS;
    public boolean PS_BOTTOM_RETURN;
    public boolean PS_EMPTY_HAND_ONLY;
    public double PS_MAX_DISTANCE;
    public boolean PS_DEFAULT_SIT_MODE;
    public boolean P_INTERACT;
    public boolean P_LAY_REST;
    public boolean P_LAY_SNORING_SOUNDS;
    public boolean P_LAY_SNORING_NIGHT_ONLY;
    public boolean P_LAY_NIGHT_SKIP;
    public boolean C_GET_UP_SNEAK;
    public boolean C_DOUBLE_SNEAK;
    public boolean C_DEFAULT_CRAWL_MODE;
    public boolean TRUSTED_REGION_ONLY;
    public List<String> WORLDBLACKLIST;
    public List<String> WORLDWHITELIST;
    public final List<Material> MATERIALBLACKLIST;
    public List<String> COMMANDBLACKLIST;
    public boolean ENHANCED_COMPATIBILITY;
    public List<String> FEATUREFLAGS;
    private final GSitMain gSitMain;
    
    public ConfigService(final GSitMain gSitMain) {
        this.S_SITMATERIALS = new HashMap<Material, Double>();
        this.WORLDBLACKLIST = new ArrayList<String>();
        this.WORLDWHITELIST = new ArrayList<String>();
        this.MATERIALBLACKLIST = new ArrayList<Material>();
        this.COMMANDBLACKLIST = new ArrayList<String>();
        this.FEATUREFLAGS = new ArrayList<String>();
        this.gSitMain = gSitMain;
        if (!gSitMain.getVersionManager().isNewerOrVersion(18, 2)) {
            try {
                final File configFile = new File(gSitMain.getDataFolder(), "config.yml");
                final FileConfiguration config = (FileConfiguration)YamlConfiguration.loadConfiguration(configFile);
                final InputStream configSteam = gSitMain.getResource("config.yml");
                if (configSteam != null) {
                    final FileConfiguration configSteamConfig = (FileConfiguration)YamlConfiguration.loadConfiguration((Reader)new InputStreamReader(configSteam, StandardCharsets.UTF_8));
                    if (!config.getKeys(true).equals(configSteamConfig.getKeys(true))) {
                        config.setDefaults((Configuration)configSteamConfig);
                        final YamlConfigurationOptions options = (YamlConfigurationOptions)config.options();
                        options.parseComments(true).copyDefaults(true).width(500);
                        config.loadFromString(config.saveToString());
                        for (final String comments : config.getKeys(true)) {
                            config.setComments(comments, configSteamConfig.getComments(comments));
                        }
                        config.save(configFile);
                    }
                }
                else {
                    gSitMain.saveDefaultConfig();
                }
            }
            catch (final Throwable e) {
                gSitMain.saveDefaultConfig();
            }
        }
        else {
            gSitMain.saveDefaultConfig();
        }
        this.reload();
    }
    
    public void reload() {
        this.gSitMain.reloadConfig();
        this.L_LANG = this.gSitMain.getConfig().getString("Lang.lang", "en_us").toLowerCase();
        this.L_CLIENT_LANG = this.gSitMain.getConfig().getBoolean("Lang.client-lang", true);
        this.CHECK_FOR_UPDATE = this.gSitMain.getConfig().getBoolean("Options.check-for-update", true);
        this.DEBUG = this.gSitMain.getConfig().getBoolean("Options.debug", false);
        this.GET_UP_DAMAGE = this.gSitMain.getConfig().getBoolean("Options.get-up-damage", false);
        this.GET_UP_SNEAK = this.gSitMain.getConfig().getBoolean("Options.get-up-sneak", true);
        this.GET_UP_RETURN = this.gSitMain.getConfig().getBoolean("Options.get-up-return", false);
        this.GET_UP_BREAK = this.gSitMain.getConfig().getBoolean("Options.get-up-break", true);
        this.ALLOW_UNSAFE = this.gSitMain.getConfig().getBoolean("Options.allow-unsafe", false);
        this.SAME_BLOCK_REST = this.gSitMain.getConfig().getBoolean("Options.same-block-rest", false);
        this.CENTER_BLOCK = this.gSitMain.getConfig().getBoolean("Options.center-block", true);
        this.CUSTOM_MESSAGE = this.gSitMain.getConfig().getBoolean("Options.custom-message", true);
        this.S_SITMATERIALS.clear();
        for (final String material : this.gSitMain.getConfig().getStringList("Options.Sit.SitMaterials")) {
            try {
                final String[] materialAndOffset = material.split(";");
                if (materialAndOffset[0].startsWith("#")) {
                    for (final Material tagMaterial : Bukkit.getTag("blocks", NamespacedKey.minecraft(materialAndOffset[0].substring(1).toLowerCase()), (Class)Material.class).getValues()) {
                        this.S_SITMATERIALS.put(tagMaterial, (materialAndOffset.length > 1) ? Double.parseDouble(materialAndOffset[1]) : 0.0);
                    }
                }
                else {
                    this.S_SITMATERIALS.put(materialAndOffset[0].equalsIgnoreCase("*") ? Material.AIR : Material.valueOf(materialAndOffset[0].toUpperCase()), (materialAndOffset.length > 1) ? Double.parseDouble(materialAndOffset[1]) : 0.0);
                }
            }
            catch (final Throwable t) {}
        }
        this.S_BOTTOM_PART_ONLY = this.gSitMain.getConfig().getBoolean("Options.Sit.bottom-part-only", true);
        this.S_EMPTY_HAND_ONLY = this.gSitMain.getConfig().getBoolean("Options.Sit.empty-hand-only", true);
        this.S_MAX_DISTANCE = this.gSitMain.getConfig().getDouble("Options.Sit.max-distance", 0.0);
        this.S_DEFAULT_SIT_MODE = this.gSitMain.getConfig().getBoolean("Options.Sit.default-sit-mode", true);
        this.PS_ALLOW_SIT = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.allow-sit", true);
        this.PS_ALLOW_SIT_NPC = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.allow-sit-npc", true);
        this.PS_MAX_STACK = this.gSitMain.getConfig().getLong("Options.PlayerSit.max-stack", 0L);
        this.PS_SNEAK_EJECTS = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.sneak-ejects", true);
        this.PS_BOTTOM_RETURN = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.bottom-return", false);
        this.PS_EMPTY_HAND_ONLY = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.empty-hand-only", true);
        this.PS_MAX_DISTANCE = this.gSitMain.getConfig().getDouble("Options.PlayerSit.max-distance", 0.0);
        this.PS_DEFAULT_SIT_MODE = this.gSitMain.getConfig().getBoolean("Options.PlayerSit.default-sit-mode", true);
        this.P_INTERACT = this.gSitMain.getConfig().getBoolean("Options.Pose.interact", false);
        this.P_LAY_REST = this.gSitMain.getConfig().getBoolean("Options.Pose.lay-rest", true);
        this.P_LAY_SNORING_SOUNDS = this.gSitMain.getConfig().getBoolean("Options.Pose.lay-snoring-sounds", false);
        this.P_LAY_SNORING_NIGHT_ONLY = this.gSitMain.getConfig().getBoolean("Options.Pose.lay-snoring-night-only", true);
        this.P_LAY_NIGHT_SKIP = this.gSitMain.getConfig().getBoolean("Options.Pose.lay-night-skip", true);
        this.C_GET_UP_SNEAK = this.gSitMain.getConfig().getBoolean("Options.Crawl.get-up-sneak", true);
        this.C_DOUBLE_SNEAK = this.gSitMain.getConfig().getBoolean("Options.Crawl.double-sneak", false);
        this.C_DEFAULT_CRAWL_MODE = this.gSitMain.getConfig().getBoolean("Options.Crawl.default-crawl-mode", true);
        this.TRUSTED_REGION_ONLY = this.gSitMain.getConfig().getBoolean("Options.trusted-region-only", false);
        this.WORLDBLACKLIST = this.gSitMain.getConfig().getStringList("Options.WorldBlacklist");
        this.WORLDWHITELIST = this.gSitMain.getConfig().getStringList("Options.WorldWhitelist");
        this.MATERIALBLACKLIST.clear();
        for (final String material : this.gSitMain.getConfig().getStringList("Options.MaterialBlacklist")) {
            try {
                if (material.startsWith("#")) {
                    this.MATERIALBLACKLIST.addAll(Bukkit.getTag("blocks", NamespacedKey.minecraft(material.substring(1).toLowerCase()), (Class)Material.class).getValues());
                }
                else {
                    this.MATERIALBLACKLIST.add(Material.valueOf(material.toUpperCase()));
                }
            }
            catch (final Throwable t2) {}
        }
        this.COMMANDBLACKLIST = this.gSitMain.getConfig().getStringList("Options.CommandBlacklist");
        this.ENHANCED_COMPATIBILITY = this.gSitMain.getConfig().getBoolean("Options.enhanced-compatibility", false);
        this.FEATUREFLAGS = this.gSitMain.getConfig().getStringList("Options.FeatureFlags");
    }
}
