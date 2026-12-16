// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.listeners;

import java.text.ParseException;
import com.froobworld.saml.data.UnfreezeReason;
import com.froobworld.saml.events.SamlPreMobUnfreezeEvent;
import com.froobworld.saml.utils.EntityNerfer;
import com.froobworld.saml.utils.EntityFreezer;
import org.bukkit.entity.LivingEntity;
import com.froobworld.saml.events.SamlMobFreezeEvent;
import org.bukkit.ChatColor;
import org.bukkit.event.EventPriority;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.entity.Mob;
import java.util.function.Predicate;
import org.bukkit.entity.Animals;
import com.froobworld.saml.utils.CompatibilityUtils;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.EntityType;
import java.util.Collection;
import java.util.HashSet;
import org.bukkit.World;
import org.bukkit.Bukkit;
import java.util.function.Function;
import com.froobworld.saml.group.entity.EntityGroup;
import java.util.HashMap;
import com.froobworld.saml.data.FreezeReason;
import com.froobworld.saml.events.SamlPreMobFreezeEvent;
import org.bukkit.event.EventHandler;
import com.froobworld.saml.events.SamlConfigReloadEvent;
import com.froobworld.saml.Saml;
import org.bukkit.event.Listener;

public class SamlListener implements Listener
{
    private Saml saml;
    
    public SamlListener(final Saml saml) {
        this.saml = saml;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onSamlConfigReload(final SamlConfigReloadEvent event) {
        if (event.getConfig().getBoolean("use-advanced-config") && !this.saml.getAdvancedConfig().isLoaded()) {
            this.saml.getAdvancedConfig().loadFromFile();
        }
        if (event.getConfig().getBoolean("keep-frozen-chunk-cache")) {
            this.saml.createFrozenChunkCacheIfNotExist();
        }
        if ((!event.getConfig().getBoolean("unfreeze-on-shutdown") || !event.getConfig().getBoolean("unfreeze-on-unload")) && this.saml.getFrozenChunkCache() != null) {
            this.saml.getFrozenChunkCache().setShouldSaveOnExit();
        }
        this.saml.reloadTpsSupplier();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onSamlPreMobFreeze(final SamlPreMobFreezeEvent event) {
        event.getFreezeParametersBuilder().setDoAsync(this.saml.getSamlConfig().getBoolean("use-async-grouping"));
        event.getFreezeParametersBuilder().setMaximumOperationTime(this.saml.getSamlConfig().getLong("maximum-operation-time"));
        if (event.getReason() == FreezeReason.TPS) {
            final Map<String, EntityGroup> groupMap = new HashMap<String, EntityGroup>();
            for (final String group : this.saml.getSamlConfig().getStringList("tps-freeze-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().includeFreezeGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("tps-freeze-exclude-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().excludeFreezeGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("tps-nerf-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().includeNerfGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("tps-nerf-exclude-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().excludeNerfGroup(entityGroup);
                }
            }
            event.getFreezeParametersBuilder().setDoCleanup(this.saml.getSamlConfig().getBoolean("tps-do-cleanup"));
            event.getFreezeParametersBuilder().setMinimumFreezeTime(this.saml.getSamlConfig().getLong("tps-minimum-freeze-time"));
        }
        if (event.getReason() == FreezeReason.PASSIVE) {
            final Map<String, EntityGroup> groupMap = new HashMap<String, EntityGroup>();
            for (final String group : this.saml.getSamlConfig().getStringList("passive-freeze-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().includeFreezeGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("passive-freeze-exclude-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().excludeFreezeGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("passive-nerf-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().includeNerfGroup(entityGroup);
                }
            }
            for (final String group : this.saml.getSamlConfig().getStringList("passive-nerf-exclude-groups")) {
                final EntityGroup entityGroup = groupMap.computeIfAbsent(group, this::getGroupOrWarn);
                if (entityGroup != null) {
                    event.getFreezeParametersBuilder().excludeNerfGroup(entityGroup);
                }
            }
            event.getFreezeParametersBuilder().setDoCleanup(this.saml.getSamlConfig().getBoolean("passive-do-cleanup"));
        }
        for (final World world : Bukkit.getWorlds()) {
            if (!this.saml.getSamlConfig().getStringList("ignore-world").contains(world.getName())) {
                event.getFreezeParametersBuilder().addWorld(world);
            }
        }
        final boolean ignoreTamed = this.saml.getSamlConfig().getBoolean("ignore-tamed");
        final boolean ignoreNamed = this.saml.getSamlConfig().getBoolean("ignore-named");
        final boolean ignoreLeashed = this.saml.getSamlConfig().getBoolean("ignore-leashed");
        final boolean ignoreLoveMode = this.saml.getSamlConfig().getBoolean("ignore-love-mode");
        final Set<String> neverFreeze = new HashSet<String>(this.saml.getSamlConfig().getStringList("never-freeze"));
        final double ignorePlayerProximityDistanceSquared = Math.pow(this.saml.getSamlConfig().getDouble("ignore-player-proximity"), 2.0);
        final double ignoreYoungerThanTicks = this.saml.getSamlConfig().getDouble("ignore-younger-than-ticks");
        final boolean ignoreTargetPlayer = this.saml.getConfig().getBoolean("ignore-target-player");
        final double ignoreTamedTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-tamed-tps-threshold");
        final double ignoreNamedTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-named-tps-threshold");
        final double ignoreLeashedTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-leashed-tps-threshold");
        final double ignoreLoveModeTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-love-mode-tps-threshold");
        final double neverFreezeTpsThreshold = this.saml.getSamlConfig().getDouble("never-freeze-tps-threshold");
        final double ignorePlayerProximityTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-player-proximity-tps-threshold");
        final double ignoreYoungerThanTicksTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-younger-than-ticks-tps-threshold");
        final double ignoreTargetPlayerTpsThreshold = this.saml.getSamlConfig().getDouble("ignore-target-player-tps-threshold");
        final HashMap<EntityType, Boolean> typedIgnoreTamed = new HashMap<EntityType, Boolean>();
        final HashMap<EntityType, Boolean> typedIgnoreNamed = new HashMap<EntityType, Boolean>();
        final HashMap<EntityType, Boolean> typedIgnoreLeashed = new HashMap<EntityType, Boolean>();
        final HashMap<EntityType, Boolean> typedIgnoreLoveMode = new HashMap<EntityType, Boolean>();
        final HashMap<EntityType, Double> typedIgnorePlayerProximityDistanceSquared = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreYoungerThanTicks = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Boolean> typedIgnoreTargetPlayer = new HashMap<EntityType, Boolean>();
        if (this.saml.getSamlConfig().getBoolean("use-advanced-config")) {
            for (final EntityType entityType : EntityType.values()) {
                if (this.saml.getAdvancedConfig().keyExists("ignore-tamed." + entityType.name())) {
                    typedIgnoreTamed.put(entityType, this.saml.getAdvancedConfig().getBoolean("ignore-tamed." + entityType.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-named." + entityType.name())) {
                    typedIgnoreNamed.put(entityType, this.saml.getAdvancedConfig().getBoolean("ignore-named." + entityType.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-leashed." + entityType.name())) {
                    typedIgnoreLeashed.put(entityType, this.saml.getAdvancedConfig().getBoolean("ignore-leashed." + entityType.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-love-mode." + entityType.name())) {
                    typedIgnoreLoveMode.put(entityType, this.saml.getAdvancedConfig().getBoolean("ignore-love-mode." + entityType.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-player-proximity." + entityType.name())) {
                    typedIgnorePlayerProximityDistanceSquared.put(entityType, Math.pow(this.saml.getAdvancedConfig().getDouble("ignore-player-proximity." + entityType.name()), 2.0));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-younger-than-ticks." + entityType.name())) {
                    typedIgnoreYoungerThanTicks.put(entityType, this.saml.getAdvancedConfig().getDouble("ignore-younger-than-ticks." + entityType.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-target-player." + entityType.name())) {
                    typedIgnoreTargetPlayer.put(entityType, this.saml.getAdvancedConfig().getBoolean("ignore-target-player." + entityType.name()));
                }
            }
        }
        final HashMap<EntityType, Double> typedIgnoreTamedTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreNamedTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreLeashedTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreLoveModeTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedNeverFreezeTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnorePlayerProximityTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreYoungerThanTicksTpsThreshold = new HashMap<EntityType, Double>();
        final HashMap<EntityType, Double> typedIgnoreTargetPlayerTpsThreshold = new HashMap<EntityType, Double>();
        if (this.saml.getSamlConfig().getBoolean("use-advanced-config")) {
            for (final EntityType entityType2 : EntityType.values()) {
                if (this.saml.getAdvancedConfig().keyExists("ignore-tamed-tps-threshold." + entityType2.name())) {
                    typedIgnoreTamedTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-tamed-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-named-tps-threshold." + entityType2.name())) {
                    typedIgnoreNamedTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-named-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-leashed-tps-threshold." + entityType2.name())) {
                    typedIgnoreLeashedTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-leashed-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-love-mode-tps-threshold." + entityType2.name())) {
                    typedIgnoreLoveModeTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-love-mode-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("never-freeze-tps-threshold." + entityType2.name())) {
                    typedNeverFreezeTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("never-freeze-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-player-proximity-tps-threshold." + entityType2.name())) {
                    typedIgnorePlayerProximityTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-player-proximity-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-younger-than-ticks-tps-threshold." + entityType2.name())) {
                    typedIgnoreYoungerThanTicksTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-younger-than-ticks-tps-threshold." + entityType2.name()));
                }
                if (this.saml.getAdvancedConfig().keyExists("ignore-target-player-tps-threshold." + entityType2.name())) {
                    typedIgnoreTargetPlayerTpsThreshold.put(entityType2, this.saml.getAdvancedConfig().getDouble("ignore-target-player-tps-threshold." + entityType2.name()));
                }
            }
        }
        final double currentTps = event.getCurrentFreezeParameters().getCurrentTps();
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedNeverFreezeTpsThreshold.getOrDefault(e.getType(), neverFreezeTpsThreshold) && neverFreeze.contains(e.getType().name()));
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreTamedTpsThreshold.getOrDefault(e.getType(), ignoreTamedTpsThreshold) && typedIgnoreTamed.getOrDefault(e.getType(), ignoreTamed) && e instanceof Tameable && ((Tameable)e).getOwner() != null);
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreNamedTpsThreshold.getOrDefault(e.getType(), ignoreNamedTpsThreshold) && typedIgnoreNamed.getOrDefault(e.getType(), ignoreNamed) && e.getCustomName() != null);
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreLeashedTpsThreshold.getOrDefault(e.getType(), ignoreLeashedTpsThreshold) && typedIgnoreLeashed.getOrDefault(e.getType(), ignoreLeashed) && e.isLeashed());
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreLoveModeTpsThreshold.getOrDefault(e.getType(), ignoreLoveModeTpsThreshold) && CompatibilityUtils.ANIMAL_LOVE_MODE && typedIgnoreLoveMode.getOrDefault(e.getType(), ignoreLoveMode) && e instanceof Animals && ((Animals)e).isLoveMode());
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnorePlayerProximityTpsThreshold.getOrDefault(e.getType(), ignorePlayerProximityTpsThreshold) && typedIgnorePlayerProximityDistanceSquared.getOrDefault(e.getType(), ignorePlayerProximityDistanceSquared) > 0.0 && Bukkit.getOnlinePlayers().stream().anyMatch(p -> p.getWorld().equals(e.getWorld()) && p.getLocation().distanceSquared(e.getLocation()) < typedIgnorePlayerProximityDistanceSquared.getOrDefault(e.getType(), ignorePlayerProximityDistanceSquared)));
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)e::hasMetadata));
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreYoungerThanTicksTpsThreshold.getOrDefault(e.getType(), ignoreYoungerThanTicksTpsThreshold) && e.getTicksLived() < typedIgnoreYoungerThanTicks.getOrDefault(e.getType(), ignoreYoungerThanTicks));
        event.getFreezeParametersBuilder().addIgnorePredicate(e -> currentTps >= typedIgnoreTargetPlayerTpsThreshold.getOrDefault(e.getType(), ignoreTargetPlayerTpsThreshold) && typedIgnoreTargetPlayer.getOrDefault(e.getType(), ignoreTargetPlayer) && CompatibilityUtils.MOB_TARGET && e instanceof Mob && ((Mob)e).getTarget() instanceof Player);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSamlPreMobFreezeMonitor(final SamlPreMobFreezeEvent event) {
        if (event.getReason() == FreezeReason.TPS) {
            if (this.saml.getSamlConfig().getBoolean("tps-freeze-broadcast-to-ops")) {
                String message = this.saml.getSamlMessages().getString("tps-freeze-start-ops").replace("%tps%", event.getCurrentFreezeParameters().getCurrentTps() + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Bukkit.broadcast(message, "saml.notify");
            }
            if (this.saml.getSamlConfig().getBoolean("tps-freeze-broadcast-to-console")) {
                String message = this.saml.getSamlMessages().getString("tps-freeze-start-console").replace("%tps%", event.getCurrentFreezeParameters().getCurrentTps() + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Saml.logger().info(message);
            }
        }
        if (event.getReason() == FreezeReason.PASSIVE) {
            if (this.saml.getSamlConfig().getBoolean("passive-freeze-broadcast-to-ops")) {
                String message = this.saml.getSamlMessages().getString("passive-freeze-start-ops");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Bukkit.broadcast(message, "saml.notify");
            }
            if (this.saml.getSamlConfig().getBoolean("passive-freeze-broadcast-to-console")) {
                String message = this.saml.getSamlMessages().getString("passive-freeze-start-console");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Saml.logger().info(message);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onSamlMobFreeze(final SamlMobFreezeEvent event) {
        int total = 0;
        int totalAffected = 0;
        int totalFrozen = 0;
        int totalNerfed = 0;
        if (event.getReason() == FreezeReason.TPS || event.getReason() == FreezeReason.PASSIVE) {
            for (final World world : Bukkit.getWorlds()) {
                for (final LivingEntity entity : world.getLivingEntities()) {
                    ++total;
                    boolean affected = false;
                    if (EntityFreezer.isFrozen(entity)) {
                        ++totalFrozen;
                        affected = true;
                    }
                    if (EntityNerfer.isNerfed(entity)) {
                        ++totalNerfed;
                        affected = true;
                    }
                    if (affected) {
                        ++totalAffected;
                    }
                }
            }
        }
        if (event.getReason() == FreezeReason.TPS) {
            if (this.saml.getSamlConfig().getBoolean("tps-freeze-broadcast-to-ops")) {
                String message = this.saml.getSamlMessages().getString("tps-freeze-complete-ops").replace("%time%", event.getTimeTaken() + "").replace("%number_affected%", event.getMobsAffected().size() + "").replace("%number_frozen%", event.getMobsFrozen().size() + "").replace("%number_nerfed%", event.getMobsNerfed().size() + "").replace("%total_number_mobs%", total + "").replace("%total_number_affected%", totalAffected + "").replace("%total_number_frozen%", totalFrozen + "").replace("%total_number_nerfed%", totalNerfed + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Bukkit.broadcast(message, "saml.notify");
            }
            if (this.saml.getSamlConfig().getBoolean("tps-freeze-broadcast-to-console")) {
                String message = this.saml.getSamlMessages().getString("tps-freeze-complete-console").replace("%time%", event.getTimeTaken() + "").replace("%number_affected%", event.getMobsAffected().size() + "").replace("%number_frozen%", event.getMobsFrozen().size() + "").replace("%number_nerfed%", event.getMobsNerfed().size() + "").replace("%total_number_mobs%", total + "").replace("%total_number_affected%", totalAffected + "").replace("%total_number_frozen%", totalFrozen + "").replace("%total_number_nerfed%", totalNerfed + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Saml.logger().info(message);
            }
        }
        if (event.getReason() == FreezeReason.PASSIVE) {
            if (this.saml.getSamlConfig().getBoolean("passive-freeze-broadcast-to-ops")) {
                String message = this.saml.getSamlMessages().getString("passive-freeze-complete-ops").replace("%time%", event.getTimeTaken() + "").replace("%number_affected%", event.getMobsAffected().size() + "").replace("%number_frozen%", event.getMobsFrozen().size() + "").replace("%number_nerfed%", event.getMobsNerfed().size() + "").replace("%total_number_mobs%", total + "").replace("%total_number_affected%", totalAffected + "").replace("%total_number_frozen%", totalFrozen + "").replace("%total_number_nerfed%", totalNerfed + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Bukkit.broadcast(message, "saml.notify");
            }
            if (this.saml.getSamlConfig().getBoolean("passive-freeze-broadcast-to-console")) {
                String message = this.saml.getSamlMessages().getString("passive-freeze-complete-console").replace("%time%", event.getTimeTaken() + "").replace("%number_affected%", event.getMobsAffected().size() + "").replace("%number_frozen%", event.getMobsFrozen().size() + "").replace("%number_nerfed%", event.getMobsNerfed().size() + "").replace("%total_number_mobs%", total + "").replace("%total_number_affected%", totalAffected + "").replace("%total_number_frozen%", totalFrozen + "").replace("%total_number_nerfed%", totalNerfed + "");
                message = ChatColor.translateAlternateColorCodes('&', message);
                Saml.logger().info(message);
            }
        }
        if (CompatibilityUtils.MOB_TARGET) {
            final boolean preventTargetingFrozen = this.saml.getSamlConfig().getBoolean("prevent-targeting-frozen");
            final HashMap<EntityType, Boolean> typedPreventTargetingFrozen = new HashMap<EntityType, Boolean>();
            if (this.saml.getSamlConfig().getBoolean("use-advanced-config")) {
                for (final EntityType entityType : EntityType.values()) {
                    if (this.saml.getAdvancedConfig().keyExists("prevent-targeting-frozen." + entityType.name())) {
                        typedPreventTargetingFrozen.put(entityType, this.saml.getAdvancedConfig().getBoolean("prevent-targeting-frozen." + entityType.name()));
                    }
                }
            }
            for (final World world2 : Bukkit.getWorlds()) {
                for (final LivingEntity entity2 : world2.getLivingEntities()) {
                    if (typedPreventTargetingFrozen.getOrDefault(entity2.getType(), preventTargetingFrozen) && entity2 instanceof Mob && ((Mob)entity2).getTarget() != null && EntityFreezer.isSamlFrozen(this.saml, ((Mob)entity2).getTarget())) {
                        ((Mob)entity2).setTarget((LivingEntity)null);
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onSamlPreMobUnfreeze(final SamlPreMobUnfreezeEvent event) {
        if (event.getReason() == UnfreezeReason.TPS) {
            for (final World world : Bukkit.getWorlds()) {
                if (!this.saml.getSamlConfig().getStringList("ignore-world").contains(world.getName())) {
                    event.getUnfreezeParametersBuilder().addWorld(world);
                }
            }
            event.getUnfreezeParametersBuilder().setUnfreezeLimit(this.saml.getSamlConfig().getLong("tps-unfreeze-limit"));
            if (this.saml.getSamlConfig().getDouble("tps-minimum-freeze-time") <= 0.0) {
                event.getUnfreezeParametersBuilder().ignoreRemainingTime(true);
            }
            event.getUnfreezeParametersBuilder().includeFreezeReason(FreezeReason.TPS);
            event.getUnfreezeParametersBuilder().includeFreezeReason(FreezeReason.DEFAULT);
            for (final Map.Entry<String, Object> entry : this.saml.getSamlConfig().getSection("tps-unfreeze-weights").entrySet()) {
                event.getUnfreezeParametersBuilder().setUnfreezeWeight(entry.getKey(), entry.getValue());
            }
        }
        event.getUnfreezeParametersBuilder().addIgnorePredicate(e -> this.saml.getSamlConfig().getStringList("ignore-metadata").stream().anyMatch((Predicate<? super Object>)e::hasMetadata));
        event.getUnfreezeParametersBuilder().addIgnorePredicate(e -> this.saml.getSamlConfig().getBoolean("only-unfreeze-tagged") && !EntityFreezer.isSamlFrozen(this.saml, e));
    }
    
    private EntityGroup getGroupOrWarn(final String groupName) {
        EntityGroup entityGroup = null;
        try {
            entityGroup = this.saml.getGroupStore().getGroup(groupName, false);
        }
        catch (final ParseException e) {
            Saml.logger().warning("There was an issue retrieving the group '" + groupName + "': parse exception. Run the command '/saml test " + groupName + "' for more info");
            return null;
        }
        if (entityGroup == null) {
            Saml.logger().warning("There was an issue retrieving the group '" + groupName + "': it doesn't exist");
        }
        return entityGroup;
    }
}
