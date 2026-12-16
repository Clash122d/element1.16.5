// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.upgrade.skill;

import java.util.concurrent.Future;
import com.projectkorra.projectkorra.event.AsyncSkillUpgradeEvent;
import net.kyori.adventure.audience.Audience;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelCost;
import java.util.Optional;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelData;
import com.projectkorra.projectkorra.config.skills.SkillsGeneralConfig;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.concurrent.CompletableFuture;
import com.projectkorra.projectkorra.config.GeneralConfig;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import java.util.HashMap;
import com.projectkorra.projectkorra.data.skill.SkillUpgrades;
import org.bukkit.entity.Player;
import java.util.Map;
import com.projectkorra.projectkorra.ProjectKorra;
import lombok.Generated;
import java.util.logging.Logger;

public class SkillUpgradeService
{
    @Generated
    private static final Logger log;
    private final ProjectKorra projectKorra;
    private final Map<Player, SkillUpgrades> upgrades;
    
    public SkillUpgradeService(final ProjectKorra projectKorra) {
        this.upgrades = new HashMap<Player, SkillUpgrades>();
        this.projectKorra = projectKorra;
        Bukkit.getPluginManager().registerEvents((Listener)new SkillUpgradeListener(this), (Plugin)projectKorra);
    }
    
    public SkillUpgrades getSkillUpgrades(final Player player) {
        final boolean isEnabled = GeneralConfig.getInstance().isSkillUpgradeSystemIsEnabled();
        if (!isEnabled) {
            return SkillUpgrades.getEmpty();
        }
        return this.upgrades.getOrDefault(player, SkillUpgrades.getEmpty());
    }
    
    public void onJoin(final Player player) {
        final boolean isEnabled = GeneralConfig.getInstance().isSkillUpgradeSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        CompletableFuture.runAsync(() -> {
            final SkillUpgrades upgrades = ProjectKorra.getSkillUpgradeSqlService().loadSkillUpgrades(player);
            if (!(!player.isOnline())) {
                this.upgrades.put(player, upgrades);
            }
        });
    }
    
    public void onQuit(final Player player) {
        final boolean isEnabled = GeneralConfig.getInstance().isSkillUpgradeSystemIsEnabled();
        if (!isEnabled) {
            return;
        }
        this.upgrades.remove(player);
    }
    
    public int trySetLevel(final Player player, final CoreAbility ability, final int level) {
        if (!(ability instanceof Upgradeable)) {
            return -1;
        }
        final Upgradeable upgradeable = (Upgradeable)ability;
        final LevelData levelData = SkillsGeneralConfig.getInstance().getLevelData(upgradeable.getSkillType());
        final int boundedLevel = Math.min(level, levelData.maxLevel());
        final SkillUpgrades skillUpgrades = this.getSkillUpgrades(player);
        if (skillUpgrades.isEmpty()) {
            return 0;
        }
        final String skill = ability.getName();
        skillUpgrades.setSkillLevel(skill, boundedLevel);
        skillUpgrades.save(skill);
        return boundedLevel;
    }
    
    public <T extends CoreAbility & Upgradeable> void setLevel(final Player player, final T ability, final int level) {
        final LevelData levelData = SkillsGeneralConfig.getInstance().getLevelData(ability.getSkillType());
        final int boundedLevel = Math.min(level, levelData.maxLevel());
        final SkillUpgrades skillUpgrades = this.getSkillUpgrades(player);
        if (skillUpgrades.isEmpty()) {
            return;
        }
        final String skill = ability.getName();
        skillUpgrades.setSkillLevel(skill, boundedLevel);
        skillUpgrades.save(skill);
    }
    
    public <T extends CoreAbility & Upgradeable> void setLevel(final Player player, final Class<T> ability, final int level) {
        this.setLevel(player, (CoreAbility)CoreAbility.getAbilityCasted((Class<T>)ability), level);
    }
    
    public <T extends CoreAbility & Upgradeable> void ifHasLevel(final Player player, final T ability, final int level, final Runnable runnable) {
        if (this.getLevel(player, ability) >= level) {
            runnable.run();
        }
    }
    
    public <T extends CoreAbility & Upgradeable> void ifHasLevel(final Player player, final Class<T> ability, final int level, final Runnable runnable) {
        if (this.getLevel(player, (CoreAbility)CoreAbility.getAbilityCasted((Class<T>)ability)) >= level) {
            runnable.run();
        }
    }
    
    public <T extends CoreAbility & Upgradeable> int getLevel(final Player player, final T ability) {
        if (ability instanceof PassiveAbility && !PassiveManager.hasPassive(player, ability)) {
            return 0;
        }
        final SkillUpgrades skillUpgrades = ProjectKorra.getSkillUpgradeService().getSkillUpgrades(player);
        final int level = skillUpgrades.getSkillLevel(ability.getName());
        final LevelData levelData = SkillsGeneralConfig.getInstance().getLevelData(ability.getSkillType());
        return Math.min(levelData.maxLevel(), level);
    }
    
    public <T extends CoreAbility & Upgradeable> int getLevel(final Player player, final Class<T> ability) {
        return this.getLevel(player, (CoreAbility)CoreAbility.getAbilityCasted((Class<T>)ability));
    }
    
    public <T extends CoreAbility & Upgradeable> boolean isLearned(final Player player, final T ability) {
        return this.getLevel(player, ability) > 0;
    }
    
    public <T extends CoreAbility & Upgradeable> boolean isLearned(final Player player, final Class<T> ability) {
        return this.isLearned(player, (CoreAbility)CoreAbility.getAbilityCasted((Class<T>)ability));
    }
    
    public <V, T extends CoreAbility & Upgradeable> V getValue(final int level, final Class<T> abilityClass, final String key, final V[] defaultValues) {
        if (level <= 0) {
            return defaultValues[0];
        }
        final LevelData levelData = this.getLevelData(abilityClass).orElse(null);
        if (levelData == null) {
            return defaultValues[0];
        }
        final int safeLevel = Math.min(Math.min(defaultValues.length - 1, level - 1), levelData.maxLevel());
        return defaultValues[safeLevel];
    }
    
    public <V, T extends CoreAbility & Upgradeable> V getValue(final Player player, final Class<T> abilityClass, final String key, final V[] defaultValues) {
        final int level = this.getLevel(player, (CoreAbility)CoreAbility.getAbilityCasted((Class<T>)abilityClass));
        return this.getValue(level, abilityClass, key, defaultValues);
    }
    
    public <T extends CoreAbility & Upgradeable> Optional<LevelCost> getLevelCost(final Player player, final Class<T> skillClass) {
        final int needLevel = this.getLevel(player, skillClass) + 1;
        final LevelData levelData = this.getLevelData(skillClass).orElse(null);
        if (levelData == null) {
            return Optional.empty();
        }
        if (needLevel > levelData.maxLevel()) {
            return Optional.empty();
        }
        final LevelCost levelCost = levelData.levelCost(needLevel);
        return Optional.of(levelCost);
    }
    
    public <T extends CoreAbility & Upgradeable> Optional<LevelData> getLevelData(final Class<T> skillClass) {
        final SkillConfig<?> skillConfig = CoreAbility.getAbilityCasted(skillClass).getSkillConfig();
        if (skillConfig == null) {
            return Optional.empty();
        }
        final LevelData levelData = SkillsGeneralConfig.getInstance().getLevelData(skillConfig.getSkillType());
        return Optional.of(levelData);
    }
    
    public <T extends CoreAbility & Upgradeable> CompletableFuture<Boolean> canUpgrade(final UpgradeMode mode, final Player player, final Class<T> skillClass) {
        if (this.getSkillUpgrades(player).isEmpty()) {
            return CompletableFuture.completedFuture(false);
        }
        return this.getLevelData(skillClass).map(levelData -> {
            final int needLevel = this.getLevel(player, (Class<CoreAbility>)skillClass) + 1;
            if (needLevel > levelData.maxLevel()) {
                return CompletableFuture.completedFuture(false);
            }
            else {
                final LevelCost levelCost = levelData.levelCost(needLevel);
                switch (mode) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEVELS: {
                        CompletableFuture.completedFuture(player.getLevel() >= levelCost.costExpLevels());
                        break;
                    }
                    case GEMS: {
                        ProjectKorra.getGemUpgradeService().getGems(player).thenApply(gems -> gems >= levelCost.costGems());
                        break;
                    }
                }
                return;
            }
        }).orElse(CompletableFuture.completedFuture(false));
    }
    
    public <T extends CoreAbility & Upgradeable> CompletableFuture<Boolean> canUpgrade(final Player player, final Class<T> skillClass) {
        if (this.getSkillUpgrades(player).isEmpty()) {
            return CompletableFuture.completedFuture(false);
        }
        return CompletableFuture.supplyAsync(() -> {
            UpgradeMode.values();
            final UpgradeMode[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final UpgradeMode mode = array[i];
                if (this.canUpgrade(mode, player, (Class<CoreAbility>)skillClass).join()) {
                    return Boolean.valueOf(true);
                }
                else {
                    ++i;
                }
            }
            return Boolean.valueOf(false);
        });
    }
    
    public <T extends CoreAbility & Upgradeable> boolean canUpgradeCached(final UpgradeMode mode, final Player player, final Class<T> skillClass) {
        return !this.getSkillUpgrades(player).isEmpty() && this.getLevelData(skillClass).map(levelData -> {
            final int needLevel = this.getLevel(player, (Class<CoreAbility>)skillClass) + 1;
            if (needLevel > levelData.maxLevel()) {
                return false;
            }
            else {
                final LevelCost levelCost = levelData.levelCost(needLevel);
                switch (mode) {
                    default: {
                        throw new IncompatibleClassChangeError();
                    }
                    case LEVELS: {
                        player.getLevel() >= levelCost.costExpLevels();
                        break;
                    }
                    case GEMS: {
                        ProjectKorra.getGemUpgradeService().getCachedGems(player) >= levelCost.costGems();
                        break;
                    }
                }
                return;
            }
        }).orElse(false);
    }
    
    public <T extends CoreAbility & Upgradeable> boolean canUpgradeCached(final Player player, final Class<T> skillClass) {
        if (this.getSkillUpgrades(player).isEmpty()) {
            return false;
        }
        for (final UpgradeMode mode : UpgradeMode.values()) {
            if (this.canUpgradeCached(mode, player, skillClass)) {
                return true;
            }
        }
        return false;
    }
    
    public <T extends CoreAbility & Upgradeable> CompletableFuture<Boolean> tryUpgrade(final UpgradeMode mode, final Player player, final Class<T> skillClass) {
        if (this.getSkillUpgrades(player).isEmpty()) {
            return CompletableFuture.completedFuture(false);
        }
        return this.getLevelData(skillClass).map(levelData -> this.canUpgrade(mode, player, (Class<CoreAbility>)skillClass).thenApplyAsync(canUpgrade -> {
            if (!canUpgrade) {
                final SkillsGeneralConfig config = SkillsGeneralConfig.getInstance();
                switch (mode) {
                    case LEVELS: {
                        config.getMessageNoExpLevelsForUpgrade().send((Audience)player);
                        break;
                    }
                    case GEMS: {
                        config.getMessageNoGemsForUpgrade().send((Audience)player);
                        break;
                    }
                }
                return Boolean.valueOf(false);
            }
            else {
                final int needLevel = this.getLevel(player, (Class<CoreAbility>)skillClass) + 1;
                final LevelCost levelCost = levelData.levelCost(needLevel);
                final AsyncSkillUpgradeEvent skillUpgradeEvent = new AsyncSkillUpgradeEvent(player, skillClass, mode, needLevel);
                skillUpgradeEvent.callEvent();
                if (skillUpgradeEvent.isCancelled()) {
                    return Boolean.valueOf(false);
                }
                else {
                    switch (mode) {
                        default: {
                            throw new IncompatibleClassChangeError();
                        }
                        case LEVELS: {
                            if (player.getLevel() >= levelCost.costExpLevels()) {
                                player.setLevel(player.getLevel() - levelCost.costExpLevels());
                                CompletableFuture.completedFuture(true);
                                break;
                            }
                            else {
                                CompletableFuture.completedFuture(false);
                                break;
                            }
                            break;
                        }
                        case GEMS: {
                            ProjectKorra.getGemUpgradeService().takeGems(player, levelCost.costGems());
                            break;
                        }
                    }
                    final CompletableFuture<Boolean> completableFuture;
                    final CompletableFuture<Boolean> isUpgradedTask = completableFuture;
                    return Boolean.valueOf(isUpgradedTask.thenApply(isUpgraded -> {
                        if (!isUpgraded) {
                            return Boolean.valueOf(false);
                        }
                        else {
                            this.setLevel(player, (Class<CoreAbility>)skillClass, levelCost.level());
                            return Boolean.valueOf(true);
                        }
                    }).join());
                }
            }
        })).orElse(CompletableFuture.completedFuture(false));
    }
    
    static {
        log = Logger.getLogger(SkillUpgradeService.class.getName());
    }
}
