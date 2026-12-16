// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.blacklist.BlacklistLoggerHandler;
import java.io.FileNotFoundException;
import com.sk89q.worldguard.blacklist.logger.FileHandler;
import com.sk89q.worldguard.blacklist.logger.ConsoleHandler;
import com.sk89q.worldguard.blacklist.logger.LoggerHandler;
import com.sk89q.worldguard.blacklist.logger.DatabaseHandler;
import com.sk89q.worldguard.blacklist.Blacklist;
import com.sk89q.worldedit.world.entity.EntityTypes;
import com.sk89q.worldedit.world.entity.EntityType;
import java.util.HashMap;
import com.sk89q.worldedit.world.item.ItemTypes;
import java.util.Collection;
import java.util.HashSet;
import com.sk89q.worldguard.commands.CommandUtils;
import org.yaml.snakeyaml.error.YAMLException;
import java.io.IOException;
import java.util.logging.Level;
import java.util.Iterator;
import com.sk89q.worldguard.blacklist.target.TargetMatcherParseException;
import java.util.ArrayList;
import java.util.List;
import com.sk89q.util.yaml.YAMLFormat;
import java.io.File;
import com.sk89q.worldguard.bukkit.chest.BukkitSignChestProtection;
import com.sk89q.util.yaml.YAMLProcessor;
import com.sk89q.worldguard.bukkit.internal.TargetMatcherSet;
import org.bukkit.potion.PotionEffectType;
import java.util.Set;
import com.sk89q.worldguard.chest.ChestProtection;
import com.sk89q.worldedit.util.report.Unreported;
import com.sk89q.worldguard.blacklist.target.TargetMatcherParser;
import com.sk89q.worldguard.config.YamlWorldConfiguration;

public class BukkitWorldConfiguration extends YamlWorldConfiguration
{
    private static final TargetMatcherParser matcherParser;
    @Unreported
    private String worldName;
    @Unreported
    private ChestProtection chestProtection;
    public Set<PotionEffectType> blockPotions;
    public TargetMatcherSet allowAllInteract;
    public TargetMatcherSet blockUseAtFeet;
    public boolean usePaperEntityOrigin;
    
    public BukkitWorldConfiguration(final WorldGuardPlugin plugin, final String worldName, final YAMLProcessor parentConfig) {
        this.chestProtection = new BukkitSignChestProtection();
        final File baseFolder = new File(plugin.getDataFolder(), "worlds/" + worldName);
        final File configFile = new File(baseFolder, "config.yml");
        this.blacklistFile = new File(baseFolder, "blacklist.txt");
        this.worldName = worldName;
        this.parentConfig = parentConfig;
        plugin.createDefaultConfiguration(configFile, "config_world.yml");
        plugin.createDefaultConfiguration(this.blacklistFile, "blacklist.txt");
        this.config = new YAMLProcessor(configFile, true, YAMLFormat.EXTENDED);
        this.loadConfiguration();
        if (this.summaryOnStart) {
            BukkitWorldConfiguration.log.info("Loaded configuration for world '" + worldName + "'");
        }
    }
    
    private TargetMatcherSet getTargetMatchers(final String node) {
        final TargetMatcherSet set = new TargetMatcherSet();
        List<String> inputs = this.parentConfig.getStringList(node, (List)null);
        if (inputs == null || inputs.isEmpty()) {
            this.parentConfig.setProperty(node, (Object)new ArrayList());
        }
        if (this.config.getProperty(node) != null) {
            inputs = this.config.getStringList(node, (List)null);
        }
        if (inputs == null || inputs.isEmpty()) {
            return set;
        }
        for (final String input : inputs) {
            try {
                set.add(BukkitWorldConfiguration.matcherParser.fromInput(input));
            }
            catch (final TargetMatcherParseException e) {
                BukkitWorldConfiguration.log.warning("Failed to parse the block / item type specified as '" + input + "'");
            }
        }
        return set;
    }
    
    @Override
    public void loadConfiguration() {
        try {
            this.config.load();
        }
        catch (final IOException e) {
            BukkitWorldConfiguration.log.log(Level.SEVERE, "Error reading configuration for world " + this.worldName + ": ", e);
        }
        catch (final YAMLException e2) {
            BukkitWorldConfiguration.log.severe("Error parsing configuration for world " + this.worldName + ". ");
            throw e2;
        }
        this.summaryOnStart = this.getBoolean("summary-on-start", true);
        this.opPermissions = this.getBoolean("op-permissions", true);
        this.buildPermissions = this.getBoolean("build-permission-nodes.enable", false);
        this.buildPermissionDenyMessage = CommandUtils.replaceColorMacros(this.getString("build-permission-nodes.deny-message", "&e\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u043d\u043e \u0437\u0434\u0435\u0441\u044c \u0432\u0430\u043c \u044d\u0442\u043e \u0437\u0430\u043f\u0440\u0435\u0449\u0435\u043d\u043e."));
        this.strictEntitySpawn = this.getBoolean("event-handling.block-entity-spawns-with-untraceable-cause", false);
        this.allowAllInteract = this.getTargetMatchers("event-handling.interaction-whitelist");
        this.blockUseAtFeet = this.getTargetMatchers("event-handling.emit-block-use-at-feet");
        this.ignoreHopperMoveEvents = this.getBoolean("event-handling.ignore-hopper-item-move-events", false);
        this.breakDeniedHoppers = this.getBoolean("event-handling.break-hoppers-on-denied-move", true);
        this.usePaperEntityOrigin = this.getBoolean("regions.use-paper-entity-origin", false);
        this.itemDurability = this.getBoolean("protection.item-durability", true);
        this.removeInfiniteStacks = this.getBoolean("protection.remove-infinite-stacks", false);
        this.disableExpDrops = this.getBoolean("protection.disable-xp-orb-drops", false);
        this.disableObsidianGenerators = this.getBoolean("protection.disable-obsidian-generators", false);
        this.useMaxPriorityAssociation = this.getBoolean("protection.use-max-priority-association", false);
        this.blockPotions = new HashSet<PotionEffectType>();
        for (final String potionName : this.getStringList("gameplay.block-potions", null)) {
            final PotionEffectType effect = PotionEffectType.getByName(potionName);
            if (effect == null) {
                BukkitWorldConfiguration.log.warning("Unknown potion effect type '" + potionName + "'");
            }
            else {
                this.blockPotions.add(effect);
            }
        }
        this.blockPotionsAlways = this.getBoolean("gameplay.block-potions-overly-reliably", false);
        this.disableConduitEffects = this.getBoolean("gameplay.disable-conduit-effects", false);
        this.simulateSponge = this.getBoolean("simulation.sponge.enable", false);
        this.spongeRadius = Math.max(1, this.getInt("simulation.sponge.radius", 3)) - 1;
        this.redstoneSponges = this.getBoolean("simulation.sponge.redstone", false);
        this.pumpkinScuba = this.getBoolean("default.pumpkin-scuba", false);
        this.disableHealthRegain = this.getBoolean("default.disable-health-regain", false);
        this.noPhysicsGravel = this.getBoolean("physics.no-physics-gravel", false);
        this.noPhysicsSand = this.getBoolean("physics.no-physics-sand", false);
        this.ropeLadders = this.getBoolean("physics.vine-like-rope-ladders", false);
        this.allowPortalAnywhere = this.getBoolean("physics.allow-portal-anywhere", false);
        this.preventWaterDamage = new HashSet<String>(this.convertLegacyBlocks(this.getStringList("physics.disable-water-damage-blocks", null)));
        this.blockTNTExplosions = this.getBoolean("ignition.block-tnt", false);
        this.blockTNTBlockDamage = this.getBoolean("ignition.block-tnt-block-damage", false);
        this.blockLighter = this.getBoolean("ignition.block-lighter", false);
        this.preventLavaFire = this.getBoolean("fire.disable-lava-fire-spread", false);
        this.disableFireSpread = this.getBoolean("fire.disable-all-fire-spread", false);
        this.disableFireSpreadBlocks = new HashSet<String>(this.convertLegacyBlocks(this.getStringList("fire.disable-fire-spread-blocks", null)));
        this.allowedLavaSpreadOver = new HashSet<String>(this.convertLegacyBlocks(this.getStringList("fire.lava-spread-blocks", null)));
        this.blockCreeperExplosions = this.getBoolean("mobs.block-creeper-explosions", false);
        this.blockCreeperBlockDamage = this.getBoolean("mobs.block-creeper-block-damage", false);
        this.blockWitherExplosions = this.getBoolean("mobs.block-wither-explosions", false);
        this.blockWitherBlockDamage = this.getBoolean("mobs.block-wither-block-damage", false);
        this.blockWitherSkullExplosions = this.getBoolean("mobs.block-wither-skull-explosions", false);
        this.blockWitherSkullBlockDamage = this.getBoolean("mobs.block-wither-skull-block-damage", false);
        this.blockEnderDragonBlockDamage = this.getBoolean("mobs.block-enderdragon-block-damage", false);
        this.blockEnderDragonPortalCreation = this.getBoolean("mobs.block-enderdragon-portal-creation", false);
        this.blockFireballExplosions = this.getBoolean("mobs.block-fireball-explosions", false);
        this.blockFireballBlockDamage = this.getBoolean("mobs.block-fireball-block-damage", false);
        this.antiWolfDumbness = this.getBoolean("mobs.anti-wolf-dumbness", false);
        this.allowTamedSpawns = this.getBoolean("mobs.allow-tamed-spawns", true);
        this.disableEndermanGriefing = this.getBoolean("mobs.disable-enderman-griefing", false);
        this.disableSnowmanTrails = this.getBoolean("mobs.disable-snowman-trails", false);
        this.blockEntityPaintingDestroy = this.getBoolean("mobs.block-painting-destroy", false);
        this.blockEntityItemFrameDestroy = this.getBoolean("mobs.block-item-frame-destroy", false);
        this.blockEntityArmorStandDestroy = this.getBoolean("mobs.block-armor-stand-destroy", false);
        this.blockPluginSpawning = this.getBoolean("mobs.block-plugin-spawning", true);
        this.blockGroundSlimes = this.getBoolean("mobs.block-above-ground-slimes", false);
        this.blockOtherExplosions = this.getBoolean("mobs.block-other-explosions", false);
        this.blockZombieDoorDestruction = this.getBoolean("mobs.block-zombie-door-destruction", false);
        this.blockEntityVehicleEntry = this.getBoolean("mobs.block-vehicle-entry", false);
        this.disableFallDamage = this.getBoolean("player-damage.disable-fall-damage", false);
        this.disableLavaDamage = this.getBoolean("player-damage.disable-lava-damage", false);
        this.disableFireDamage = this.getBoolean("player-damage.disable-fire-damage", false);
        this.disableLightningDamage = this.getBoolean("player-damage.disable-lightning-damage", false);
        this.disableDrowningDamage = this.getBoolean("player-damage.disable-drowning-damage", false);
        this.disableSuffocationDamage = this.getBoolean("player-damage.disable-suffocation-damage", false);
        this.disableContactDamage = this.getBoolean("player-damage.disable-contact-damage", false);
        this.teleportOnSuffocation = this.getBoolean("player-damage.teleport-on-suffocation", false);
        this.disableVoidDamage = this.getBoolean("player-damage.disable-void-damage", false);
        this.teleportOnVoid = this.getBoolean("player-damage.teleport-on-void-falling", false);
        this.safeFallOnVoid = this.getBoolean("player-damage.reset-fall-on-void-teleport", false);
        this.disableExplosionDamage = this.getBoolean("player-damage.disable-explosion-damage", false);
        this.disableMobDamage = this.getBoolean("player-damage.disable-mob-damage", false);
        this.disableDeathMessages = this.getBoolean("player-damage.disable-death-messages", false);
        this.signChestProtection = this.getBoolean("chest-protection.enable", false);
        this.disableSignChestProtectionCheck = this.getBoolean("chest-protection.disable-off-check", false);
        this.disableCreatureCropTrampling = this.getBoolean("crops.disable-creature-trampling", false);
        this.disablePlayerCropTrampling = this.getBoolean("crops.disable-player-trampling", false);
        this.disableCreatureTurtleEggTrampling = this.getBoolean("turtle-egg.disable-creature-trampling", false);
        this.disablePlayerTurtleEggTrampling = this.getBoolean("turtle-egg.disable-player-trampling", false);
        this.disallowedLightningBlocks = new HashSet<String>(this.convertLegacyBlocks(this.getStringList("weather.prevent-lightning-strike-blocks", null)));
        this.preventLightningFire = this.getBoolean("weather.disable-lightning-strike-fire", false);
        this.disableThunder = this.getBoolean("weather.disable-thunderstorm", false);
        this.disableWeather = this.getBoolean("weather.disable-weather", false);
        this.disablePigZap = this.getBoolean("weather.disable-pig-zombification", false);
        this.disableVillagerZap = this.getBoolean("weather.disable-villager-witchification", false);
        this.disableCreeperPower = this.getBoolean("weather.disable-powered-creepers", false);
        this.alwaysRaining = this.getBoolean("weather.always-raining", false);
        this.alwaysThundering = this.getBoolean("weather.always-thundering", false);
        this.disableMushroomSpread = this.getBoolean("dynamics.disable-mushroom-spread", false);
        this.disableIceMelting = this.getBoolean("dynamics.disable-ice-melting", false);
        this.disableSnowMelting = this.getBoolean("dynamics.disable-snow-melting", false);
        this.disableSnowFormation = this.getBoolean("dynamics.disable-snow-formation", false);
        this.disableIceFormation = this.getBoolean("dynamics.disable-ice-formation", false);
        this.disableLeafDecay = this.getBoolean("dynamics.disable-leaf-decay", false);
        this.disableGrassGrowth = this.getBoolean("dynamics.disable-grass-growth", false);
        this.disableMyceliumSpread = this.getBoolean("dynamics.disable-mycelium-spread", false);
        this.disableVineGrowth = this.getBoolean("dynamics.disable-vine-growth", false);
        this.disableCropGrowth = this.getBoolean("dynamics.disable-crop-growth", false);
        this.disableSoilDehydration = this.getBoolean("dynamics.disable-soil-dehydration", false);
        this.disableCoralBlockFade = this.getBoolean("dynamics.disable-coral-block-fade", false);
        this.allowedSnowFallOver = new HashSet<String>(this.convertLegacyBlocks(this.getStringList("dynamics.snow-fall-blocks", null)));
        this.useRegions = this.getBoolean("regions.enable", true);
        this.regionInvinciblityRemovesMobs = this.getBoolean("regions.invincibility-removes-mobs", false);
        this.regionCancelEmptyChatEvents = this.getBoolean("regions.cancel-chat-without-recipients", true);
        this.regionNetherPortalProtection = this.getBoolean("regions.nether-portal-protection", true);
        this.forceDefaultTitleTimes = this.config.getBoolean("regions.titles-always-use-default-times", true);
        this.fakePlayerBuildOverride = this.getBoolean("regions.fake-player-build-override", true);
        this.explosionFlagCancellation = this.getBoolean("regions.explosion-flags-block-entity-damage", true);
        this.highFreqFlags = this.getBoolean("regions.high-frequency-flags", false);
        this.checkLiquidFlow = this.getBoolean("regions.protect-against-liquid-flow", false);
        this.regionWand = this.convertLegacyItem(this.getString("regions.wand", ItemTypes.LEATHER.getId()));
        this.maxClaimVolume = this.getInt("regions.max-claim-volume", 30000);
        this.claimOnlyInsideExistingRegions = this.getBoolean("regions.claim-only-inside-existing-regions", false);
        this.boundedLocationFlags = this.getBoolean("regions.location-flags-only-inside-regions", false);
        this.maxRegionCountPerPlayer = this.getInt("regions.max-region-count-per-player.default", 7);
        (this.maxRegionCounts = new HashMap<String, Integer>()).put(null, this.maxRegionCountPerPlayer);
        for (final String key : this.getKeys("regions.max-region-count-per-player")) {
            if (!key.equalsIgnoreCase("default")) {
                final Object val = this.getProperty("regions.max-region-count-per-player." + key);
                if (!(val instanceof Number)) {
                    continue;
                }
                this.maxRegionCounts.put(key, ((Number)val).intValue());
            }
        }
        this.blockCreatureSpawn = new HashSet<EntityType>();
        for (final String creatureName : this.getStringList("mobs.block-creature-spawn", null)) {
            final EntityType creature = EntityTypes.get(creatureName.toLowerCase());
            if (creature == null) {
                BukkitWorldConfiguration.log.warning("\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 \u0442\u0438\u043f \u043e\u0431\u044a\u0435\u043a\u0442\u0430 '" + creatureName + "'");
            }
            else {
                this.blockCreatureSpawn.add(creature);
            }
        }
        final boolean useBlacklistAsWhitelist = this.getBoolean("blacklist.use-as-whitelist", false);
        final boolean logConsole = this.getBoolean("blacklist.logging.console.enable", true);
        final boolean logDatabase = this.getBoolean("blacklist.logging.database.enable", false);
        final String dsn = this.getString("blacklist.logging.database.dsn", "jdbc:mysql://localhost:3306/minecraft");
        final String user = this.getString("blacklist.logging.database.user", "root");
        final String pass = this.getString("blacklist.logging.database.pass", "");
        final String table = this.getString("blacklist.logging.database.table", "blacklist_events");
        final boolean logFile = this.getBoolean("blacklist.logging.file.enable", false);
        final String logFilePattern = this.getString("blacklist.logging.file.path", "worldguard/logs/%Y-%m-%d.log");
        final int logFileCacheSize = Math.max(1, this.getInt("blacklist.logging.file.open-files", 10));
        try {
            if (this.blacklist != null) {
                this.blacklist.getLogger().close();
            }
            final Blacklist blist = new Blacklist(useBlacklistAsWhitelist);
            blist.load(this.blacklistFile);
            if (blist.isEmpty()) {
                this.blacklist = null;
            }
            else {
                this.blacklist = blist;
                if (this.summaryOnStart) {
                    BukkitWorldConfiguration.log.log(Level.INFO, "({0}) Blacklist loaded with {1} entries.", new Object[] { this.worldName, this.blacklist.getItemCount() });
                }
                final BlacklistLoggerHandler blacklistLogger = blist.getLogger();
                if (logDatabase) {
                    blacklistLogger.addHandler(new DatabaseHandler(dsn, user, pass, table, this.worldName, BukkitWorldConfiguration.log));
                }
                if (logConsole) {
                    blacklistLogger.addHandler(new ConsoleHandler(this.worldName, BukkitWorldConfiguration.log));
                }
                if (logFile) {
                    final FileHandler handler = new FileHandler(logFilePattern, logFileCacheSize, this.worldName, BukkitWorldConfiguration.log);
                    blacklistLogger.addHandler(handler);
                }
            }
        }
        catch (final FileNotFoundException e3) {
            BukkitWorldConfiguration.log.log(Level.WARNING, "WorldGuard blacklist does not exist.");
        }
        catch (final IOException e4) {
            BukkitWorldConfiguration.log.log(Level.WARNING, "Could not load WorldGuard blacklist: " + e4.getMessage());
        }
        if (this.summaryOnStart) {
            BukkitWorldConfiguration.log.log(Level.INFO, this.blockTNTExplosions ? ("(" + this.worldName + ") TNT ignition is blocked.") : ("(" + this.worldName + ") TNT ignition is PERMITTED."));
            BukkitWorldConfiguration.log.log(Level.INFO, this.blockLighter ? ("(" + this.worldName + ") Lighters are blocked.") : ("(" + this.worldName + ") Lighters are PERMITTED."));
            BukkitWorldConfiguration.log.log(Level.INFO, this.preventLavaFire ? ("(" + this.worldName + ") Lava fire is blocked.") : ("(" + this.worldName + ") Lava fire is PERMITTED."));
            if (this.disableFireSpread) {
                BukkitWorldConfiguration.log.log(Level.INFO, "(" + this.worldName + ") All fire spread is disabled.");
            }
            else if (!this.disableFireSpreadBlocks.isEmpty()) {
                BukkitWorldConfiguration.log.log(Level.INFO, "(" + this.worldName + ") Fire spread is limited to " + this.disableFireSpreadBlocks.size() + " block types.");
            }
            else {
                BukkitWorldConfiguration.log.log(Level.INFO, "(" + this.worldName + ") Fire spread is UNRESTRICTED.");
            }
        }
        this.config.setHeader("#\r\n# WorldGuard's world configuration file\r\n#\r\n# This is a world configuration file. Anything placed into here will only\r\n# affect this world. If you don't put anything in this file, then the\r\n# settings will be inherited from the main configuration file.\r\n#\r\n# If you see {} below, that means that there are NO entries in this file.\r\n# Remove the {} and add your own entries.\r\n#\r\n");
        this.config.save();
    }
    
    public boolean isChestProtected(final Location block, final LocalPlayer player) {
        return this.signChestProtection && !player.hasPermission("worldguard.chest-protection.override") && !player.hasPermission("worldguard.override.chest-protection") && this.chestProtection.isProtected(block, player);
    }
    
    public boolean isChestProtected(final Location block) {
        return this.signChestProtection && this.chestProtection.isProtected(block, null);
    }
    
    public boolean isChestProtectedPlacement(final Location block, final LocalPlayer player) {
        return this.signChestProtection && !player.hasPermission("worldguard.chest-protection.override") && !player.hasPermission("worldguard.override.chest-protection") && this.chestProtection.isProtectedPlacement(block, player);
    }
    
    public boolean isAdjacentChestProtected(final Location block, final LocalPlayer player) {
        return this.signChestProtection && !player.hasPermission("worldguard.chest-protection.override") && !player.hasPermission("worldguard.override.chest-protection") && this.chestProtection.isAdjacentChestProtected(block, player);
    }
    
    public ChestProtection getChestProtection() {
        return this.chestProtection;
    }
    
    static {
        matcherParser = new TargetMatcherParser();
    }
}
