// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.code.data;

import org.bukkit.Material;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Collection;
import java.util.ArrayList;
import org.bukkit.block.data.BlockData;
import org.bukkit.configuration.file.YamlConfiguration;
import java.util.HashMap;
import java.util.Arrays;
import java.util.Locale;
import java.util.List;
import java.util.Map;
import xuan.cat.fartherviewdistance.code.data.viewmap.ViewMapMode;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.configuration.file.FileConfiguration;

public final class ConfigData
{
    private FileConfiguration fileConfiguration;
    private final JavaPlugin plugin;
    public ViewMapMode viewDistanceMode;
    public int serverViewDistance;
    public boolean autoAdaptPlayerNetworkSpeed;
    public double playerNetworkSpeedUseDegree;
    public int asyncThreadAmount;
    private int serverSendSecondMaxBytes;
    public int serverTickMaxGenerateAmount;
    private World worldDefault;
    private Map<String, World> worlds;
    public boolean calculateMissingHeightMap;
    public boolean disableFastProcess;
    public List<Map.Entry<String, Integer>> permissionsNodeList;
    public long permissionsPeriodicMillisecondCheck;
    
    public ConfigData(final JavaPlugin plugin, final FileConfiguration fileConfiguration) {
        this.plugin = plugin;
        this.fileConfiguration = fileConfiguration;
        this.load();
    }
    
    public void reload() {
        this.plugin.reloadConfig();
        this.fileConfiguration = this.plugin.getConfig();
        this.load();
    }
    
    public int getServerSendTickMaxBytes() {
        return this.serverSendSecondMaxBytes / 20;
    }
    
    public World getWorld(final String worldName) {
        return this.worlds.getOrDefault(worldName, this.worldDefault);
    }
    
    private void load() {
        final String viewDistanceModeString = this.fileConfiguration.getString("view-distance-mode", "X31");
        ViewMapMode viewDistanceMode;
        try {
            viewDistanceMode = ViewMapMode.valueOf(viewDistanceModeString.toUpperCase(Locale.ROOT));
        }
        catch (final Exception exception) {
            throw new NullPointerException("config.yml>view-distance-mode Non-existent option: " + viewDistanceModeString + " , allowed options: " + Arrays.toString(ViewMapMode.values()));
        }
        final int serverViewDistance = this.fileConfiguration.getInt("server-view-distance", -1);
        final boolean autoAdaptPlayerNetworkSpeed = this.fileConfiguration.getBoolean("auto-adapt-player-network-speed", true);
        final double playerNetworkSpeedUseDegree = this.fileConfiguration.getDouble("player-network-speed-use-degree", 0.6);
        final int asyncThreadAmount = this.fileConfiguration.getInt("async-thread-amount", 2);
        final int serverSendSecondMaxBytes = this.fileConfiguration.getInt("server-send-second-max-bytes", 20971520);
        final int serverTickMaxGenerateAmount = this.fileConfiguration.getInt("server-tick-max-generate-amount", 2);
        final boolean calculateMissingHeightMap = this.fileConfiguration.getBoolean("calculate-missing-height-map", false);
        final boolean disableFastProcess = this.fileConfiguration.getBoolean("disable-fast-process", false);
        final ConfigurationSection permissionsConfiguration = this.fileConfiguration.getConfigurationSection("permissions");
        if (permissionsConfiguration == null) {
            throw new NullPointerException("config.yml>permissions");
        }
        final Map<String, Integer> permissionsNodeMap = new HashMap<String, Integer>();
        for (final String line : permissionsConfiguration.getStringList("node-list")) {
            final String[] lineSplit = line.split(";", 2);
            if (lineSplit.length != 2) {
                throw new NullPointerException("config.yml>permissions->node-list Can't find the separator \";\": " + line);
            }
            permissionsNodeMap.put(lineSplit[1], Integer.parseInt(lineSplit[0]));
        }
        final long permissionsPeriodicMillisecondCheck = permissionsConfiguration.getLong("periodic-millisecond-check", 60000L);
        final ConfigurationSection worldsConfiguration = this.fileConfiguration.getConfigurationSection("worlds");
        final Map<String, World> worlds = new HashMap<String, World>();
        if (worldsConfiguration == null) {
            throw new NullPointerException("config.yml>worlds");
        }
        ConfigurationSection worldDefaultConfiguration = worldsConfiguration.getConfigurationSection("default");
        if (worldDefaultConfiguration == null) {
            worldDefaultConfiguration = (ConfigurationSection)new YamlConfiguration();
        }
        final World worldDefault = new World(viewDistanceMode, "", worldDefaultConfiguration.getBoolean("enable", true), worldDefaultConfiguration.getInt("max-view-distance", 31), worldDefaultConfiguration.getInt("world-tick-max-generate-amount", 2), worldDefaultConfiguration.getBoolean("send-title-data", true), worldDefaultConfiguration.getInt("world-send-second-max-bytes", 10485760), worldDefaultConfiguration.getInt("player-send-second-max-bytes", 2097152), worldDefaultConfiguration.getBoolean("read-server-loaded-chunk", true), worldDefaultConfiguration.getInt("delay-before-send", 5000), this.parsePreventXray(worldDefaultConfiguration.getConfigurationSection("prevent-xray"), "default", null), worldDefaultConfiguration.getDouble("speeding-not-send", 1.2));
        for (final String worldName : worldsConfiguration.getKeys(false)) {
            if (worldName.equals("default")) {
                continue;
            }
            final ConfigurationSection worldConfiguration = worldsConfiguration.getConfigurationSection(worldName);
            if (worldConfiguration == null) {
                continue;
            }
            worlds.put(worldName, new World(viewDistanceMode, worldName, worldConfiguration.getBoolean("enable", worldDefault.enable), worldConfiguration.getInt("max-view-distance", worldDefault.maxViewDistance), worldConfiguration.getInt("world-tick-max-generate-amount", worldDefault.worldTickMaxGenerateAmount), worldConfiguration.getBoolean("send-title-data", worldDefault.sendTitleData), worldConfiguration.getInt("world-send-second-max-bytes", worldDefault.worldSendSecondMaxBytes), worldConfiguration.getInt("player-send-second-max-bytes", worldDefault.playerSendSecondMaxBytes), worldConfiguration.getBoolean("read-server-loaded-chunk", worldDefault.readServerLoadedChunk), worldConfiguration.getInt("delay-before-send", worldDefault.delayBeforeSend), this.parsePreventXray(worldConfiguration.getConfigurationSection("prevent-xray"), worldName, worldDefault.preventXray), worldConfiguration.getDouble("speeding-not-send", worldDefault.speedingNotSend)));
        }
        this.viewDistanceMode = viewDistanceMode;
        this.serverViewDistance = serverViewDistance;
        this.autoAdaptPlayerNetworkSpeed = autoAdaptPlayerNetworkSpeed;
        this.playerNetworkSpeedUseDegree = playerNetworkSpeedUseDegree;
        this.asyncThreadAmount = asyncThreadAmount;
        this.serverSendSecondMaxBytes = serverSendSecondMaxBytes;
        this.serverTickMaxGenerateAmount = serverTickMaxGenerateAmount;
        this.calculateMissingHeightMap = calculateMissingHeightMap;
        this.disableFastProcess = disableFastProcess;
        this.permissionsNodeList = new ArrayList<Map.Entry<String, Integer>>(permissionsNodeMap.entrySet());
        this.permissionsPeriodicMillisecondCheck = permissionsPeriodicMillisecondCheck;
        this.worldDefault = worldDefault;
        this.worlds = worlds;
    }
    
    private Map<BlockData, BlockData[]> parsePreventXray(final ConfigurationSection preventXrayConfiguration, final String worldName, final Map<BlockData, BlockData[]> defaultValue) {
        if (preventXrayConfiguration == null) {
            return defaultValue;
        }
        final Map<BlockData, BlockData[]> preventXrayConversionMap = new HashMap<BlockData, BlockData[]>();
        if (preventXrayConfiguration.getBoolean("enable", true)) {
            final ConfigurationSection conversionConfiguration = preventXrayConfiguration.getConfigurationSection("conversion-list");
            if (conversionConfiguration != null) {
                for (final String toString : conversionConfiguration.getKeys(false)) {
                    final Material toMaterial = Material.getMaterial(toString.toUpperCase());
                    if (toMaterial == null) {
                        this.plugin.getLogger().warning("worlds->" + worldName + "->prevent-xray->conversion-list Can't find this material: " + toString);
                    }
                    else {
                        final List<Material> hitMaterials = new ArrayList<Material>();
                        for (final String hitString : conversionConfiguration.getStringList(toString)) {
                            final Material targetMaterial = Material.getMaterial(hitString.toUpperCase());
                            if (targetMaterial == null) {
                                this.plugin.getLogger().warning("worlds->" + worldName + "->prevent-xray->conversion-list Can't find this material: " + hitString);
                            }
                            else {
                                hitMaterials.add(targetMaterial);
                            }
                        }
                        final BlockData[] materials = new BlockData[hitMaterials.size()];
                        for (int i = 0; i < materials.length; ++i) {
                            materials[i] = hitMaterials.get(i).createBlockData();
                        }
                        preventXrayConversionMap.put(toMaterial.createBlockData(), materials);
                    }
                }
            }
        }
        return preventXrayConversionMap;
    }
    
    public class World
    {
        public final String worldName;
        public final boolean enable;
        public final int maxViewDistance;
        public final int worldTickMaxGenerateAmount;
        public final boolean sendTitleData;
        private final int worldSendSecondMaxBytes;
        private final int playerSendSecondMaxBytes;
        public final boolean readServerLoadedChunk;
        public final int delayBeforeSend;
        public final Map<BlockData, BlockData[]> preventXray;
        public final double speedingNotSend;
        
        public World(final ViewMapMode viewDistanceMode, final String worldName, final boolean enable, final int maxViewDistance, final int worldTickMaxGenerateAmount, final boolean sendTitleData, final int worldSendSecondMaxBytes, final int playerSendSecondMaxBytes, final boolean readServerLoadedChunk, final int delayBeforeSend, final Map<BlockData, BlockData[]> preventXray, final double speedingNotSend) {
            this.worldName = worldName;
            this.enable = enable;
            this.maxViewDistance = maxViewDistance;
            if (maxViewDistance > viewDistanceMode.getExtend()) {
                ConfigData.this.plugin.getLogger().warning("`max-view-distance: " + maxViewDistance + "` exceeded the maximum distance allowed by `view-distance-mode: " + viewDistanceMode.name() + "`");
            }
            this.worldTickMaxGenerateAmount = worldTickMaxGenerateAmount;
            this.sendTitleData = sendTitleData;
            this.worldSendSecondMaxBytes = worldSendSecondMaxBytes;
            this.playerSendSecondMaxBytes = playerSendSecondMaxBytes;
            this.readServerLoadedChunk = readServerLoadedChunk;
            this.delayBeforeSend = delayBeforeSend;
            this.preventXray = preventXray;
            this.speedingNotSend = speedingNotSend;
        }
        
        public int getPlayerSendTickMaxBytes() {
            return this.playerSendSecondMaxBytes / 20;
        }
        
        public int getWorldSendTickMaxBytes() {
            return this.worldSendSecondMaxBytes / 20;
        }
    }
}
