// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.managers;

import java.time.Duration;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import lombok.Generated;
import ru.elementcraft.elementmission.repository.WrappedCache;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementmission.menu.MissionInventorySession;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.elementmission.config.MissionCondition;
import ru.elementcraft.commons.java.JavaItemBuilder;
import ru.elementcraft.elementmission.repository.entity.MissionEntity;
import ru.elementcraft.elementmission.repository.entity.EntityKill;
import org.bukkit.entity.EntityType;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.elementmission.utils.ItemsUtils;
import ru.elementcraft.elementmission.config.WrappedItemConfiguration;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.elementcraft.elementmission.config.MissionConfiguration;
import java.util.Map;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.elementmission.menu.MissionMenuPage;
import ru.elementcraft.elementmission.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementmission.repository.MissionRepository;
import ru.elementcraft.elementmission.ElementMission;

public class MenuManager
{
    private final ElementMission elementMission;
    private final MissionRepository missionRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    public void load() {
        this.initMainPage();
    }
    
    private void initMainPage() {
        final TemplatePage page = ((Configuration)this.configurationProvider.get()).getMenu().registerMenu((Plugin)this.elementMission, (PluginPage)MissionMenuPage.MAIN, new TagResolver[0]);
        page.setGlobalUpdateDelay((data, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        });
        page.setInventoryCloseHandler((inventoryPage, player) -> this.saveData(inventoryPage));
        for (Map.Entry<Integer, MissionConfiguration> missions : ((Configuration)this.configurationProvider.get()).getMissions().entrySet()) {
            final int missionId = missions.getKey();
            final char c = ("" + missionId).charAt(0);
            page.setIngredient(c, (ElementBuilder)new IconBuilder().setUpdateDelay((data, force) -> {
                if (force) {
                    return Duration.ZERO;
                }
                return Duration.ofMillis(Long.MAX_VALUE);
            }).setIconUpdate((inventoryPage, player) -> {
                final MissionInventorySession inventorySession = (MissionInventorySession)inventoryPage.getSession();
                final MissionConfiguration missionConfiguration = ((Configuration)this.configurationProvider.get()).getMissions().get(missionId);
                if (missionConfiguration == null) {
                    return null;
                }
                final WrappedCache wrapper = inventorySession.getWrappedCache();
                final MissionEntity missionEntity = wrapper.getData();
                if (missionEntity == null) {
                    return new JavaItemBuilder(missionConfiguration.getIconUnclaimed()).build();
                }
                if (((Configuration)this.configurationProvider.get()).isEnableMultiAccountProtection() && missionEntity.isMultiAccount()) {
                    return new JavaItemBuilder(missionConfiguration.getIconClaimed()).build();
                }
                final int currentMission = missionEntity.getMission();
                if (currentMission < missionId) {
                    return new JavaItemBuilder(missionConfiguration.getIconUnclaimed()).build();
                }
                if (currentMission == missionId) {
                    return this.createCurrentItem(missionConfiguration, missionEntity);
                }
                return new JavaItemBuilder(missionConfiguration.getIconClaimed()).build();
            }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L)).setIconClick((inventoryPage, itemIcon, player, click) -> {
                final MissionInventorySession inventorySession = (MissionInventorySession)inventoryPage.getSession();
                final WrappedCache wrapper = inventorySession.getWrappedCache();
                final MissionEntity missionEntity = wrapper.getData();
                if (missionEntity == null) {
                    return;
                }
                if (((Configuration)this.configurationProvider.get()).isEnableMultiAccountProtection() && missionEntity.isMultiAccount()) {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionAlreadyCompeted());
                    return;
                }
                final MissionConfiguration missionConfiguration = ((Configuration)this.configurationProvider.get()).getMissions().get(missionId);
                if (missionConfiguration == null) {
                    return;
                }
                final int currentMission = missionEntity.getMission();
                if (currentMission >= missionId) {
                    if (currentMission == missionId) {
                        final MissionCondition condition = missionConfiguration.getConditions();
                        final List<WrappedItemConfiguration> items = condition.getReceiveItems();
                        final Map<EntityType, Integer> killsCondition = condition.getKills();
                        final Map<EntityType, Integer> magicKillsCondition = condition.getMagicKills();
                        final int allKills = condition.getAllKills();
                        final int allMobsKills = condition.getAllMobsKills();
                        final int allMagicKills = condition.getAllMagicKills();
                        final int allMagicMobsKills = condition.getAllMagicMobsKills();
                        if (this.hasValidItems(player, items) && this.hasValidKills(killsCondition, missionEntity.getEntityKills()) && this.hasValidKills(magicKillsCondition, missionEntity.getEntityMagicKills()) && this.hasValidAllKills(allKills, missionEntity.getEntityKills(), false) && this.hasValidAllKills(allMobsKills, missionEntity.getEntityKills(), true) && this.hasValidAllKills(allMagicKills, missionEntity.getEntityMagicKills(), false) && this.hasValidAllKills(allMagicMobsKills, missionEntity.getEntityMagicKills(), true)) {
                            this.removeValidItems(player, items);
                            missionEntity.setMission(missionEntity.getMission() + 1);
                            missionEntity.resetKills();
                            inventoryPage.update(true);
                            inventorySession.setChanged(true);
                            final Map<String, List<String>> rewards = missionConfiguration.getRewards().getCommands();
                            for (Map.Entry<String, List<String>> reward : rewards.entrySet()) {
                                final String group = reward.getKey();
                                if (player.hasPermission("group." + group)) {
                                    final List<String> commands = reward.getValue();
                                    for (final String cmd : commands) {
                                        Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), cmd.replace("%player%", player.getName()));
                                    }
                                }
                            }
                            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionComplete());
                            return;
                        }
                        player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionConditionFailed());
                    }
                    else {
                        player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionAlreadyCompeted());
                    }
                }
                else {
                    player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMissionLocked());
                }
            }));
        }
    }
    
    private boolean hasValidItems(final Player player, final List<WrappedItemConfiguration> items) {
        for (final WrappedItemConfiguration wrappedItemConfiguration : items) {
            final ItemConfiguration itemConfiguration = wrappedItemConfiguration.getItem();
            final ItemStack itemStack = itemConfiguration.toItem();
            final int count = ItemsUtils.getItemsAmount(player, itemStack, wrappedItemConfiguration.isIgnoreMeta());
            if (count < itemConfiguration.getAmount()) {
                return false;
            }
        }
        return true;
    }
    
    private void removeValidItems(final Player player, final List<WrappedItemConfiguration> items) {
        for (final WrappedItemConfiguration wrappedItemConfiguration : items) {
            final ItemConfiguration itemConfiguration = wrappedItemConfiguration.getItem();
            final ItemStack itemStack = itemConfiguration.toItem();
            ItemsUtils.removeInventoryItems(player, itemStack, itemConfiguration.getAmount(), wrappedItemConfiguration.isIgnoreMeta());
        }
    }
    
    private boolean hasValidKills(final Map<EntityType, Integer> killsCondition, final Map<EntityType, EntityKill> currentKills) {
        for (final Map.Entry<EntityType, Integer> entry : killsCondition.entrySet()) {
            final EntityType type = entry.getKey();
            int killed = 0;
            final EntityKill entityKill = currentKills.get(type);
            if (entityKill != null) {
                killed = entityKill.getKills();
            }
            final int count = entry.getValue();
            if (killed < count) {
                return false;
            }
        }
        return true;
    }
    
    private boolean hasValidAllKills(final int required, final Map<EntityType, EntityKill> currentKills, final boolean ignorePlayer) {
        if (required <= 0) {
            return true;
        }
        int count = 0;
        for (final EntityKill entityKill : currentKills.values()) {
            if (ignorePlayer && entityKill.getType() == EntityType.PLAYER) {
                continue;
            }
            count += entityKill.getKills();
        }
        return count >= required;
    }
    
    private ItemStack createCurrentItem(final MissionConfiguration missionConfiguration, final MissionEntity missionEntity) {
        final JavaItemBuilder javaItemBuilder = new JavaItemBuilder(missionConfiguration.getIconCurrent());
        final MissionCondition condition = missionConfiguration.getConditions();
        this.replaceAllKillsPlaceholder(javaItemBuilder, condition.getAllKills(), missionEntity.getEntityKills(), "kills", false);
        this.replaceAllKillsPlaceholder(javaItemBuilder, condition.getAllMobsKills(), missionEntity.getEntityKills(), "mobs_kills", true);
        this.replaceAllKillsPlaceholder(javaItemBuilder, condition.getAllMagicKills(), missionEntity.getEntityMagicKills(), "magic_kills", false);
        this.replaceAllKillsPlaceholder(javaItemBuilder, condition.getAllMagicMobsKills(), missionEntity.getEntityMagicKills(), "magic_mobs_kills", true);
        this.replaceKillsPlaceholder(javaItemBuilder, condition.getKills(), missionEntity.getEntityKills(), "kills");
        this.replaceKillsPlaceholder(javaItemBuilder, condition.getMagicKills(), missionEntity.getEntityMagicKills(), "magic_kills");
        return javaItemBuilder.build();
    }
    
    private void replaceKillsPlaceholder(final JavaItemBuilder javaItemBuilder, final Map<EntityType, Integer> entities, final Map<EntityType, EntityKill> currentKills, final String name) {
        for (Map.Entry<EntityType, Integer> entry : entities.entrySet()) {
            final EntityType type = entry.getKey();
            final int needKills = entry.getValue();
            int kills = 0;
            final EntityKill entityKill = currentKills.get(type);
            if (entityKill != null) {
                kills = entityKill.getKills();
            }
            if (kills > needKills) {
                kills = needKills;
            }
            javaItemBuilder.replace("%" + type.name() + "_" + name, "" + kills);
            javaItemBuilder.replace("%" + type.name().toLowerCase() + "_" + name, "" + kills);
        }
    }
    
    private void replaceAllKillsPlaceholder(final JavaItemBuilder javaItemBuilder, final int required, final Map<EntityType, EntityKill> currentKills, final String name, final boolean ignorePlayer) {
        int count = 0;
        for (final EntityKill entityKill : currentKills.values()) {
            if (ignorePlayer && entityKill.getType() == EntityType.PLAYER) {
                continue;
            }
            count += entityKill.getKills();
        }
        if (count > required) {
            count = required;
        }
        javaItemBuilder.replace("%all_" + name, "" + count);
    }
    
    private void saveData(final InventoryPage inventoryPage) {
        final MissionInventorySession inventorySession = (MissionInventorySession)inventoryPage.getSession();
        final WrappedCache wrapper = inventorySession.getWrappedCache();
        final MissionEntity missionEntity = wrapper.getData();
        if (missionEntity != null && inventorySession.isChanged()) {
            inventorySession.setChanged(false);
            ForkJoinPool.commonPool().execute(() -> this.missionRepository.save(missionEntity));
        }
    }
    
    @Generated
    public MenuManager(final ElementMission elementMission, final MissionRepository missionRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementMission = elementMission;
        this.missionRepository = missionRepository;
        this.configurationProvider = configurationProvider;
    }
}
