// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.listeners;

import lombok.Generated;
import org.bukkit.Material;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Stage;
import ru.cwcode.soul_krt.elementcraft.elementtraining.data.level.Level;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTrainingStageCompleteEntity;
import ru.cwcode.soul_krt.elementcraft.elementtraining.event.TrainingStageCompleteEvent;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerSkillUpgradeEntity;
import com.projectkorra.projectkorra.event.AsyncSkillUpgradeEvent;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCreatedToolEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotVaultEntity;
import ru.elementcraft.enderchest.event.EnderChestSlotPurchaseLevelsEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementVaultEntity;
import ru.elementcraft.enderchest.event.EnderChestSlotPurchaseElementEvent;
import java.util.UUID;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerGetEnderChestSlotQuestEntity;
import ru.elementcraft.enderchest.event.EnderChestSlotGetQuestEvent;
import ru.elementcraft.elementmetrics.repository.entity.PlayerTaskEntity;
import ru.elementcraft.elementtasks.events.TaskCompleteEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWorldMoveEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerLeavedSpawnAbilitiesEntity;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityEntity;
import com.projectkorra.projectkorra.event.AbilityStartEvent;
import ru.elementcraft.elementquests.QuestProgress;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerQuestCompleteEntity;
import ru.elementcraft.elementquests.events.PlayerQuestCompleteEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueAddressEntity;
import ru.elementcraft.purchases.events.PlayerPurchaseEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskRewardEntity;
import ru.elementcraft.dailytasks.model.events.DailyTaskRewardClaimedEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskCompleteEntity;
import ru.elementcraft.dailytasks.model.events.DailyTaskProgressCompletedEvent;
import me.realized.duels.api.event.match.MatchEndEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDuelSessionEntity;
import me.realized.duels.api.event.match.MatchStartEvent;
import org.bukkit.entity.HumanEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCraftEntity;
import org.bukkit.event.inventory.CraftItemEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseCommandEntity;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import com.projectkorra.projectkorra.event.PlayerChangeSubElementEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseElementEntity;
import com.projectkorra.projectkorra.event.PlayerChangeElementEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityBindEntity;
import com.projectkorra.projectkorra.event.BindChangeEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKitEntity;
import net.ess3.api.events.KitClaimEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerSetHomeEntity;
import net.essentialsx.api.v2.events.HomeModifyEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPPMoneyEntity;
import org.bukkit.Bukkit;
import org.black_ixx.playerpoints.event.PlayerPointsChangeEvent;
import java.math.BigDecimal;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerVaultMoneyEntity;
import net.ess3.api.events.UserBalanceUpdateEvent;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDeathEntity;
import net.minelink.ctplus.CombatTagPlus;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.entity.Entity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKillEntity;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerClanStatisticsEntity;
import ru.elementcraft.clans.model.entity.ClanData;
import java.time.Duration;
import org.bukkit.Statistic;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import ru.elementcraft.elementmetrics.common.EventType;
import org.bukkit.event.player.PlayerJoinEvent;
import me.realized.duels.api.Duels;
import ru.elementcraft.elementmetrics.managers.MetricsManager;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final MetricsRepository metricsRepository;
    private final MetricsManager metricsManager;
    private final Duels duels;
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerJoinEvent(final PlayerJoinEvent e) {
        final Player player = e.getPlayer();
        final PlayerPlaySessionEntity playerPlaySessionEntity = new PlayerPlaySessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPlaySessionEntity));
        final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
        if (playTime < Duration.ofMinutes(20L).toMillis()) {
            return;
        }
        ForkJoinPool.commonPool().execute(() -> {
            final ClanData clanData = (ClanData)this.metricsManager.getClanCache().get((Object)player.getUniqueId());
            final EventType eventType = (clanData == null) ? EventType.ADDED : EventType.REMOVED;
            final PlayerClanStatisticsEntity newEntry = new PlayerClanStatisticsEntity(player.getName(), player.getUniqueId(), eventType, playTime, System.currentTimeMillis());
            final PlayerClanStatisticsEntity exists = this.metricsRepository.getByNaturalId(PlayerClanStatisticsEntity.class, "Uuid", player.getUniqueId());
            if (exists != null) {
                if (exists.getEventType() != eventType) {
                    exists.setEventType(eventType);
                    this.metricsRepository.save(exists);
                }
            }
            else {
                this.metricsRepository.save(newEntry);
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuitEvent(final PlayerQuitEvent e) {
        final Player player = e.getPlayer();
        final PlayerPlaySessionEntity playerPlaySessionEntity = new PlayerPlaySessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPlaySessionEntity));
        this.metricsManager.unTrackPlayer(player);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    public void onEntityDamageByEntityEvent(final EntityDamageByEntityEvent e) {
        Player victim = null;
        final Entity entity = e.getEntity();
        if (entity instanceof final Player player) {
            final Player targetVictim = victim = player;
        }
        if (victim == null) {
            return;
        }
        if (victim.isDead()) {
            return;
        }
        if (victim.hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        if (e.getDamager() instanceof final Player player4) {
            damager = player4;
        }
        else {
            final Entity damager2 = e.getDamager();
            if (damager2 instanceof final AreaEffectCloud afc) {
                if (afc.getSource() instanceof final Player player2) {
                    damager = player2;
                }
            }
            else {
                final Entity damager3 = e.getDamager();
                if (damager3 instanceof final Projectile proj) {
                    if (proj.getShooter() instanceof final Player player3) {
                        damager = player3;
                    }
                }
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.isOnline()) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        if (victim == damager) {
            return;
        }
        if (e.getFinalDamage() <= 0.0) {
            return;
        }
        if (e.getFinalDamage() < victim.getHealth()) {
            return;
        }
        final boolean isInDuel = this.duels.getArenaManager().isInMatch(damager);
        final boolean isInPvpZone = this.metricsManager.isInPvpZone(damager);
        final PlayerKillEntity playerKillEntity = new PlayerKillEntity(damager.getUniqueId(), damager.getName(), damager.getWorld().getName(), this.metricsManager.findDomainName(damager), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), isInPvpZone, isInDuel, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerKillEntity));
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.LOWEST)
    public void onPlayerDeathEvent(final PlayerDeathEvent e) {
        final Player player = e.getEntity();
        final boolean pvp = CombatTagPlus.getInstance().getTagManager().isTagged(player.getUniqueId()) || this.duels.getArenaManager().isInMatch(player);
        final PlayerDeathEntity playerDeathEntity = new PlayerDeathEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), pvp, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDeathEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onUserBalanceUpdateEvent(final UserBalanceUpdateEvent e) {
        BigDecimal difference = e.getNewBalance().subtract(e.getOldBalance());
        final int signum = difference.signum();
        if (signum == 0) {
            return;
        }
        EventType eventType = EventType.ADDED;
        if (signum < 0) {
            difference = difference.negate();
            eventType = EventType.REMOVED;
        }
        final Player player = e.getPlayer();
        final PlayerVaultMoneyEntity playerVaultMoneyEntity = new PlayerVaultMoneyEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), eventType, difference.doubleValue(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerVaultMoneyEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerPointsChangeEvent(final PlayerPointsChangeEvent e) {
        final Player onlinePlayer = Bukkit.getPlayer(e.getPlayerId());
        if (onlinePlayer == null) {
            return;
        }
        int difference = e.getChange();
        if (difference == 0) {
            return;
        }
        EventType eventType = EventType.ADDED;
        if (difference < 0) {
            eventType = EventType.REMOVED;
            difference = -difference;
        }
        final PlayerPPMoneyEntity playerPPMoneyEntity = new PlayerPPMoneyEntity(onlinePlayer.getUniqueId(), onlinePlayer.getName(), onlinePlayer.getWorld().getName(), this.metricsManager.findDomainName(onlinePlayer), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), eventType, (double)difference, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPPMoneyEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onHomeModifyEvent(final HomeModifyEvent e) {
        if (e.getCause() != HomeModifyEvent.HomeModifyCause.CREATE) {
            return;
        }
        final Player player = e.getUser().getBase();
        final PlayerSetHomeEntity playerSetHomeEntity = new PlayerSetHomeEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerSetHomeEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onKitClaimEvent(final KitClaimEvent e) {
        final Player player = e.getUser().getBase();
        final PlayerKitEntity playerKitEntity = new PlayerKitEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerKitEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onBindChangeEvent(final BindChangeEvent e) {
        final Player player = e.getPlayer();
        final PlayerAbilityBindEntity playerAbilityBindEntity = new PlayerAbilityBindEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerAbilityBindEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerChangeElementEvent(final PlayerChangeElementEvent e) {
        if (e.getResult() != PlayerChangeElementEvent.Result.CHOOSE) {
            return;
        }
        final Player player = e.getTarget();
        final PlayerChooseElementEntity playerChooseElementEntity = new PlayerChooseElementEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), e.getElement().getName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerChooseElementEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerChangeSubElementEvent(final PlayerChangeSubElementEvent e) {
        if (e.getResult() != PlayerChangeSubElementEvent.Result.CHOOSE) {
            return;
        }
        final Player player = e.getTarget();
        final PlayerChooseElementEntity playerChooseElementEntity = new PlayerChooseElementEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), e.getSubElement().getName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerChooseElementEntity));
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerCommandPreprocessEvent(final PlayerCommandPreprocessEvent e) {
        if (!e.getMessage().toLowerCase(Locale.ROOT).startsWith(((Configuration)this.configurationProvider.get()).getStatistics().getChooseCommand())) {
            return;
        }
        final Player player = e.getPlayer();
        final PlayerChooseCommandEntity playerChooseCommandEntity = new PlayerChooseCommandEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerChooseCommandEntity));
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onCraftItemEvent(final CraftItemEvent e) {
        final HumanEntity whoClicked = e.getWhoClicked();
        if (whoClicked instanceof final Player player) {
            final PlayerCraftEntity playerCraftEntity = new PlayerCraftEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerCraftEntity));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onMatchStartEvent(final MatchStartEvent e) {
        for (final Player player : e.getPlayers()) {
            final PlayerDuelSessionEntity playerDuelSessionEntity = new PlayerDuelSessionEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.ADDED, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDuelSessionEntity));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onMatchEndEvent(final MatchEndEvent e) {
        final Player winner = e.getWinnerPlayer();
        PlayerDuelSessionEntity playerDuelSessionEntity = null;
        if (winner != null) {
            playerDuelSessionEntity = new PlayerDuelSessionEntity(winner.getUniqueId(), winner.getName(), winner.getWorld().getName(), this.metricsManager.findDomainName(winner), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDuelSessionEntity));
        }
        final Player loser = e.getLoserPlayer();
        if (loser != null) {
            final PlayerDuelSessionEntity playerDuelSessionEntity2 = new PlayerDuelSessionEntity(loser.getUniqueId(), loser.getName(), loser.getWorld().getName(), this.metricsManager.findDomainName(loser), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), EventType.REMOVED, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDuelSessionEntity));
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDailyTaskProgressCompletedEvent(final DailyTaskProgressCompletedEvent e) {
        final Player player = e.getPlayer();
        final PlayerDailyTaskCompleteEntity playerDailyTaskCompleteEntity = new PlayerDailyTaskCompleteEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), e.getTaskId(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDailyTaskCompleteEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDailyTaskProgressCompletedEvent(final DailyTaskRewardClaimedEvent e) {
        final Player player = e.getPlayer();
        final PlayerDailyTaskRewardEntity playerDailyTaskRewardEntity = new PlayerDailyTaskRewardEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), e.getTaskId(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerDailyTaskRewardEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerPurchaseEvent(final PlayerPurchaseEvent e) {
        ForkJoinPool.commonPool().execute(() -> {
            final PlayerUniqueAddressEntity playerUniqueAddressEntity = this.metricsRepository.getStatisticsEntity(PlayerUniqueAddressEntity.class, e.getPlayerName());
            if (playerUniqueAddressEntity != null) {
                final PlayerPurchaseEntity playerPurchaseEntity = new PlayerPurchaseEntity(playerUniqueAddressEntity.getUuid(), e.getPlayerName(), e.getPurchaseName(), System.currentTimeMillis());
                this.metricsRepository.save(playerPurchaseEntity);
            }
        });
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuestCompleteEvent(final PlayerQuestCompleteEvent e) {
        final Player player = e.getPlayer();
        final QuestProgress questProgress = e.getQuestProgress();
        final PlayerQuestCompleteEntity playerQuestCompleteEntity = new PlayerQuestCompleteEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), e.getNpcName(), questProgress.getQuestId(), questProgress.isReachedInfinityQuests(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerQuestCompleteEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onAbilityStartEvent(final AbilityStartEvent event) {
        final BendingPlayer bendingPlayer = event.getBendingPlayer();
        final Player player = bendingPlayer.getPlayer();
        final Ability ability = event.getAbility();
        if (bendingPlayer.getElements().isEmpty()) {
            return;
        }
        if (event.isPassive()) {
            return;
        }
        final boolean isIgnoredAbility = ((Configuration)this.configurationProvider.get()).getStatistics().getIgnoredAbilities().contains(ability.getName());
        if (isIgnoredAbility) {
            return;
        }
        final PlayerAbilityEntity playerAbilityEntity = new PlayerAbilityEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), ability.getName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerAbilityEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerChangedWorldEvent(final PlayerChangedWorldEvent e) {
        final Player player = e.getPlayer();
        final String worldName = player.getWorld().getName();
        if (!worldName.equals(((Configuration)this.configurationProvider.get()).getStatistics().getOriginWorldName())) {
            return;
        }
        final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(player);
        PlayerLeavedSpawnAbilitiesEntity playerLeavedSpawnAbilitiesEntity = null;
        if (bendingPlayer == null) {
            playerLeavedSpawnAbilitiesEntity = new PlayerLeavedSpawnAbilitiesEntity(player.getName(), true, true, 0, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerLeavedSpawnAbilitiesEntity));
            return;
        }
        final boolean isNotSetAbilities = bendingPlayer.getActualAbilities().isEmpty();
        final boolean isNotSetElement = bendingPlayer.getElements().isEmpty();
        final int countAbilities = isNotSetAbilities ? 0 : bendingPlayer.getActualAbilities().size();
        final PlayerLeavedSpawnAbilitiesEntity playerLeavedSpawnAbilitiesEntity2 = new PlayerLeavedSpawnAbilitiesEntity(player.getName(), isNotSetAbilities, isNotSetElement, countAbilities, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerLeavedSpawnAbilitiesEntity));
        final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
        if (playTime < Duration.ofSeconds(10L).toMillis()) {
            return;
        }
        final PlayerWorldMoveEntity playerWorldMoveEntity = new PlayerWorldMoveEntity(player.getUniqueId(), player.getName(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerWorldMoveEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onTaskCompleteEvent(final TaskCompleteEvent e) {
        final Player player = e.getPlayer();
        final PlayerTaskEntity playerTaskEntity = new PlayerTaskEntity(player.getUniqueId(), player.getName(), e.getTaskType(), player.getWorld().getName(), this.metricsManager.findDomainName(player), ((Configuration)this.configurationProvider.get()).getStatistics().getServerName(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerTaskEntity));
    }
    
    @EventHandler
    public void onEnderChestQuest(final EnderChestSlotGetQuestEvent e) {
        final String playerName = e.getPlayerName();
        final UUID uuid = e.getUuid();
        final int slot = e.getSlot();
        final PlayerGetEnderChestSlotQuestEntity playerQuestEntity = new PlayerGetEnderChestSlotQuestEntity(playerName, uuid, slot, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerQuestEntity));
    }
    
    @EventHandler
    public void onEnderChestSlotPurchaseElement(final EnderChestSlotPurchaseElementEvent e) {
        final String playerName = e.getPlayerName();
        final UUID uuid = e.getUuid();
        final int slot = e.getSlot();
        final int price = e.getPrice();
        final boolean gold = e.getGold();
        final boolean quest = e.getQuest();
        if (gold) {
            final PlayerPurchaseEnderChestSlotElementVaultEntity playerPurchaseElementVaultEntity = new PlayerPurchaseEnderChestSlotElementVaultEntity(playerName, uuid, slot, price, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPurchaseElementVaultEntity));
            return;
        }
        if (quest) {
            final PlayerPurchaseEnderChestSlotQuestEntity playerPurchaseElementQuestEntity = new PlayerPurchaseEnderChestSlotQuestEntity(playerName, uuid, slot, price, System.currentTimeMillis());
            ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPurchaseElementQuestEntity));
            return;
        }
        final PlayerPurchaseEnderChestSlotElementEntity playerPurchaseElementEntity = new PlayerPurchaseEnderChestSlotElementEntity(playerName, uuid, slot, price, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPurchaseElementEntity));
    }
    
    @EventHandler
    public void onEnderChestPurchaseSlotVault(final EnderChestSlotPurchaseLevelsEvent e) {
        final String playerName = e.getPlayerName();
        final UUID uuid = e.getUuid();
        final int slot = e.getSlot();
        final int price = e.getPrice();
        final PlayerPurchaseEnderChestSlotVaultEntity playerPurchaseElementVaultEntity = new PlayerPurchaseEnderChestSlotVaultEntity(playerName, uuid, slot, price, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerPurchaseElementVaultEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onCraft(final CraftItemEvent e) {
        final HumanEntity whoClicked = e.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final int playTime = player.getStatistic(Statistic.PLAY_ONE_MINUTE) * 60 * 1000;
        if (playTime < Duration.ofSeconds(10L).toMillis()) {
            return;
        }
        final ItemStack result = e.getRecipe().getResult();
        if (!this.isTrackedTool(result.getType())) {
            return;
        }
        if (playTime > Duration.ofMinutes(30L).toMillis()) {
            return;
        }
        final PlayerCreatedToolEntity playerCreatedToolEntity = new PlayerCreatedToolEntity(player.getName(), playTime, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerCreatedToolEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onSkillUpgrade(final AsyncSkillUpgradeEvent event) {
        final Player player = event.getPlayer();
        final Class<? extends CoreAbility> skill = event.getSkill();
        final String skillName = skill.getSimpleName();
        final UpgradeMode upgradeMode = event.getUpgradeMode();
        final int newLevel = event.getNewLevel();
        final PlayerSkillUpgradeEntity playerSkillUpgradeEntity = new PlayerSkillUpgradeEntity(player.getName(), skillName, upgradeMode.name(), newLevel, System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerSkillUpgradeEntity));
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onStageComplete(final TrainingStageCompleteEvent event) {
        final Player player = event.getLevelRunner().getPlayer();
        final Level level = event.getLevelRunner().getLevel();
        final Stage<? extends Level> stage = (Stage<? extends Level>)event.getLevelRunner().getStage();
        final PlayerTrainingStageCompleteEntity playerTrainingStageCompleteEntity = new PlayerTrainingStageCompleteEntity(player.getName(), level.getLevelNumber(), stage.getStageNumber(), System.currentTimeMillis());
        ForkJoinPool.commonPool().execute(() -> this.metricsRepository.save(playerTrainingStageCompleteEntity));
    }
    
    private boolean isTrackedTool(final Material material) {
        final String matName = material.name();
        return matName.endsWith("_PICKAXE") || matName.endsWith("_AXE") || matName.endsWith("_SHOVEL");
    }
    
    @Generated
    public PlayerListener(final ConfigurationProvider<Configuration> configurationProvider, final MetricsRepository metricsRepository, final MetricsManager metricsManager, final Duels duels) {
        this.configurationProvider = configurationProvider;
        this.metricsRepository = metricsRepository;
        this.metricsManager = metricsManager;
        this.duels = duels;
    }
}
