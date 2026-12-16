// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics;

import ru.elementcraft.elementmetrics.common.metrics.pvp.NonPVPCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.pvp.PVPCountMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerTeleportedPvpEntity;
import ru.elementcraft.elementmetrics.common.metrics.newbies.AverageTimePlayerNonClanMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.AverageTimePlayerClanMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.NonClanMembersCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.ClanMembersCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.AverageTimeCraftToolMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.AverageAbilitiesSlotsFillMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.NotChoosedElementCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.ChoosedElementCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.AverageTimeConnectToLobbyMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.ConnectedLobbyCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.newbies.ConnectedBungeeCountMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerClanStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCreatedToolEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerLeavedSpawnAbilitiesEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedLobbyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedBungeeEntity;
import java.util.Arrays;
import ru.elementcraft.elementmetrics.common.metrics.referrals.PlayersWithNReferralsCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.referrals.DeletedReferralsCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.referrals.NewReferralsCountMetric;
import ru.elementcraft.elementmetrics.common.metrics.referrals.TotalReferralsCountMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerReferralActionEntity;
import ru.elementcraft.elementmetrics.common.metrics.enderchest.EnderChestPurchaseElement;
import ru.elementcraft.elementmetrics.common.metrics.enderchest.EnderChestPurchaseElementVaultMetric;
import ru.elementcraft.elementmetrics.common.metrics.enderchest.EnderChestPurchaseVaultMetric;
import ru.elementcraft.elementmetrics.common.metrics.enderchest.EnderChestPurchaseQuestMetric;
import ru.elementcraft.elementmetrics.common.metrics.enderchest.EnderChestQuestMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotElementVaultEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotVaultEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerGetEnderChestSlotQuestEntity;
import ru.elementcraft.elementmetrics.metrics.tasks.TasksMetric;
import ru.elementcraft.elementtasks.config.TaskConfiguration;
import ru.elementcraft.elementtasks.model.TaskType;
import ru.elementcraft.elementtasks.ElementTasks;
import ru.elementcraft.elementmetrics.repository.entity.PlayerTaskEntity;
import ru.elementcraft.elementmetrics.common.metrics.EmptyMetric;
import ru.elementcraft.elementmetrics.metrics.privilege.PrivilegeMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPrivilegeEntity;
import ru.elementcraft.elementmetrics.common.metrics.playtime.TimeMetric;
import ru.elementcraft.elementmetrics.common.metrics.retention.ExactRetentionMetric;
import ru.elementcraft.elementmetrics.common.metrics.progression.AdvancedAverageEventToEventMetric;
import ru.elementcraft.elementmetrics.common.metrics.progression.AdvancedAverageMetric;
import ru.elementcraft.elementmetrics.common.metrics.progression.CountAdvancedAverageMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.NewPlayersMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWorldMoveEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerCraftEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseCommandEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerChooseElementEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityBindEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKitEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerSetHomeEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerKillEntity;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.elementmetrics.metrics.spell.AbilityMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityEntity;
import ru.elementcraft.elementmetrics.common.metrics.domain.DomainRetentionMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDomainEntity;
import ru.elementcraft.elementmetrics.common.metrics.quests.QuestCompleteMetric;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import ru.elementcraft.elementquests.ElementQuests;
import ru.elementcraft.elementquests.config.Configuration;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerQuestCompleteEntity;
import java.util.Set;
import ru.elementcraft.elementmetrics.common.metrics.donate.DonateMetric;
import java.util.HashSet;
import ru.elementcraft.elementmetrics.common.metrics.donate.SpecificDonateMetric;
import ru.elementcraft.elementmetrics.common.metrics.donate.UniqueDonateMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueDonateEntity;
import ru.elementcraft.elementmetrics.common.metrics.daily.DailyTaskRewardMetric;
import ru.elementcraft.elementmetrics.common.metrics.daily.DailyTaskCompleteMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskRewardEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDailyTaskCompleteEntity;
import ru.elementcraft.elementmetrics.common.metrics.source.SourceMetric;
import java.util.Map;
import java.util.HashMap;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueAddressEntity;
import ru.elementcraft.elementmetrics.metrics.purchase.PurchaseMetric;
import ru.elementcraft.purchases.Main;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPurchaseEntity;
import ru.elementcraft.elementmetrics.common.metrics.main.MoneyMetric;
import ru.elementcraft.elementmetrics.common.EventType;
import ru.elementcraft.elementmetrics.common.metrics.main.DeathMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.DuelsMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.AverageSessionDurationDuelsMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.AverageSessionDurationRegionHomeMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.AverageSessionDurationPvpMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.AverageSessionDurationRegionSpawnMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.AverageSessionDurationPlayMetric;
import ru.elementcraft.elementmetrics.common.metrics.main.DailyActiveUserMetric;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPPMoneyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerVaultMoneyEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionHomeSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPvpSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerRegionSpawnSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDuelSessionEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDeathEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPlaySessionEntity;
import java.util.Date;
import java.text.SimpleDateFormat;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import java.math.RoundingMode;
import java.math.BigDecimal;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import java.util.Iterator;
import org.apache.poi.ss.util.CellRangeAddress;
import java.util.Collections;
import ru.elementcraft.elementmetrics.common.metrics.playtime.PlayTimeMetric;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import java.util.Collection;
import ru.elementcraft.elementmetrics.common.metrics.NameableMetric;
import java.util.ArrayList;
import java.time.Duration;
import ru.elementcraft.elementmetrics.common.metrics.Metric;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.sort.SortMethod;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import org.apache.poi.ss.usermodel.Sheet;

public enum MetricType permits MetricType$1, MetricType$2, MetricType$3, MetricType$4, MetricType$5, MetricType$6, MetricType$7, MetricType$8, MetricType$9, MetricType$10, MetricType$11, MetricType$12, MetricType$13, MetricType$14, MetricType$15, MetricType$16, MetricType$17, MetricType$18, MetricType$19, MetricType$20
{
    MAIN {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPlaySessionEntity> playersPlaySession = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerDeathEntity> playerDeaths = MetricType.sort((List<PlayerDeathEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDeathEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerDuelSessionEntity> playerDuelsSession = MetricType.sort((List<PlayerDuelSessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDuelSessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerRegionSpawnSessionEntity> playerRegionSpawnSession = MetricType.sort((List<PlayerRegionSpawnSessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerRegionSpawnSessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPvpSessionEntity> playerPvpSession = MetricType.sort((List<PlayerPvpSessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPvpSessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerRegionHomeSessionEntity> playerRegionHomeSession = MetricType.sort((List<PlayerRegionHomeSessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerRegionHomeSessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerVaultMoneyEntity> playerVaultMoney = MetricType.sort((List<PlayerVaultMoneyEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerVaultMoneyEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPPMoneyEntity> playerPPMoney = MetricType.sort((List<PlayerPPMoneyEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPPMoneyEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new DailyActiveUserMetric(playersPlaySession));
            metrics.add(new AverageSessionDurationPlayMetric("\u0421\u0440\u0435\u0434\u043d\u0435\u0435 \u0432\u0440\u0435\u043c\u044f \u0441\u0435\u0441\u0441\u0438\u0438", playersPlaySession));
            metrics.add(new AverageSessionDurationRegionSpawnMetric(playerRegionSpawnSession));
            metrics.add(new AverageSessionDurationPvpMetric(playerPvpSession));
            metrics.add(new AverageSessionDurationRegionHomeMetric(playerRegionHomeSession));
            metrics.add(new AverageSessionDurationDuelsMetric(playerDuelsSession));
            metrics.add(new DuelsMetric(playerDuelsSession));
            metrics.add(new DeathMetric(playerDeaths, true));
            metrics.add(new DeathMetric(playerDeaths, false));
            metrics.add(new MoneyMetric<Object>("\u041f\u043e\u043b\u0443\u0447\u0435\u043d\u043e \u0437\u043e\u043b\u043e\u0442\u043e", (List<Object>)playerVaultMoney, EventType.ADDED));
            metrics.add(new MoneyMetric<Object>("\u041f\u043e\u0442\u0440\u0430\u0447\u0435\u043d\u043e \u0437\u043e\u043b\u043e\u0442\u043e", (List<Object>)playerVaultMoney, EventType.REMOVED));
            metrics.add(new MoneyMetric<Object>("\u041f\u043e\u043b\u0443\u0447\u0435\u043d\u043e \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432", (List<Object>)playerPPMoney, EventType.ADDED));
            metrics.add(new MoneyMetric<Object>("\u041f\u043e\u0442\u0440\u0430\u0447\u0435\u043d\u043e \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432", (List<Object>)playerPPMoney, EventType.REMOVED));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    PURCHASE {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPurchaseEntity> playerPurchaseEntities = MetricType.sort((List<PlayerPurchaseEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPurchaseEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final String item : Main.api.getAllItems()) {
                metrics.add(new PurchaseMetric(playerPurchaseEntities, item));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    SOURCE {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerUniqueAddressEntity> playerUniqueAddressEntities = MetricType.sort((List<PlayerUniqueAddressEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerUniqueAddressEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Map<String, List<PlayerUniqueAddressEntity>> sorted = new HashMap<String, List<PlayerUniqueAddressEntity>>();
            for (final PlayerUniqueAddressEntity playerSourceEntity : playerUniqueAddressEntities) {
                final List<PlayerUniqueAddressEntity> tmp = sorted.computeIfAbsent(playerSourceEntity.getAddress(), string -> new ArrayList());
                tmp.add(playerSourceEntity);
            }
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final Map.Entry<String, List<PlayerUniqueAddressEntity>> entry : sorted.entrySet()) {
                metrics.add(new SourceMetric(entry.getValue(), entry.getKey()));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    DAILY {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerDailyTaskCompleteEntity> playerDailyTaskCompleteEntities = MetricType.sort((List<PlayerDailyTaskCompleteEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDailyTaskCompleteEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerDailyTaskRewardEntity> playerDailyTaskRewardEntities = MetricType.sort((List<PlayerDailyTaskRewardEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDailyTaskRewardEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            for (int i = 0; i < 3; ++i) {
                final int taskId = i + 1;
                metrics.add(new NameableMetric("Task type " + taskId));
                metrics.add(new DailyTaskCompleteMetric(playerDailyTaskCompleteEntities, i));
                metrics.add(new DailyTaskRewardMetric(playerDailyTaskRewardEntities, i));
            }
            final int bonusTask = Integer.MIN_VALUE;
            metrics.add(new NameableMetric(""));
            metrics.add(new DailyTaskCompleteMetric(playerDailyTaskCompleteEntities, bonusTask));
            metrics.add(new DailyTaskRewardMetric(playerDailyTaskRewardEntities, bonusTask));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    DONATE {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerUniqueDonateEntity> playerUniqueDonateEntities = MetricType.sort((List<PlayerUniqueDonateEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerUniqueDonateEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerDonateEntity> playerDonateEntities = MetricType.sort((List<PlayerDonateEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDonateEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Map<String, List<PlayerDonateEntity>> sorted = new HashMap<String, List<PlayerDonateEntity>>();
            for (final PlayerDonateEntity playerDonateEntity : playerDonateEntities) {
                final List<PlayerDonateEntity> tmp = sorted.computeIfAbsent(playerDonateEntity.getAddress(), string -> new ArrayList());
                tmp.add(playerDonateEntity);
            }
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new UniqueDonateMetric(playerUniqueDonateEntities));
            for (final Map.Entry<String, List<PlayerDonateEntity>> entry : sorted.entrySet()) {
                metrics.add(new SpecificDonateMetric(entry.getKey(), entry.getValue(), playerUniqueDonateEntities));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    DONATE_OTHER {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerDonateEntity> playerDonateEntities = MetricType.sort((List<PlayerDonateEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDonateEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Set<String> foundDonate = new HashSet<String>();
            for (final PlayerDonateEntity playerDonateEntity : playerDonateEntities) {
                foundDonate.add(playerDonateEntity.getDonate());
            }
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final String donate : foundDonate) {
                metrics.add(new DonateMetric(playerDonateEntities, donate));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    QUESTS {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerQuestCompleteEntity> playerQuestCompleteEntities = MetricType.sort((List<PlayerQuestCompleteEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerQuestCompleteEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final Map.Entry<String, QuestConfiguration> entry : ((Configuration)ElementQuests.getInstance().getConfigurationProvider().get()).getQuests().getNpcs().entrySet()) {
                final String npcName = entry.getKey();
                final QuestConfiguration questConfiguration = entry.getValue();
                for (final int questId : questConfiguration.getQuests().keySet()) {
                    metrics.add(new QuestCompleteMetric(playerQuestCompleteEntities, npcName, questId, false));
                }
                metrics.add(new QuestCompleteMetric(playerQuestCompleteEntities, npcName, -1, true));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    QUESTS_WINTER_KEEPER {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<? extends Metric> sortedMetrics = ElementMetrics.getInstance().getWinterKeeperHook().processQuestsWinterKeeper(sheet, vertical, playTimeFilter, sortMethod, startTime, endTime, metricsRepository);
            MetricType.constructSheetByMetrics(sheet, vertical, sortedMetrics, startTime, endTime);
        }
    }, 
    DOMAIN {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerDomainEntity> newPlayersHuge = MetricType.sort((List<PlayerDomainEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerDomainEntity.class, startTime - (endTime - startTime), endTime, "playerName"), sortMethod);
            final List<PlayerDomainEntity> playerDomainEntities = MetricType.sort((List<PlayerDomainEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerDomainEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Set<String> foundDomains = new HashSet<String>();
            for (final PlayerDomainEntity playerDomainEntity : playerDomainEntities) {
                foundDomains.add(playerDomainEntity.getAddress());
            }
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final String address : foundDomains) {
                metrics.add(new DomainRetentionMetric(address, newPlayersHuge, playerDomainEntities));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    SPELLS {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerAbilityEntity> playerAbilityEntities = MetricType.sort((List<PlayerAbilityEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerAbilityEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Set<AbilityMetric> metrics = new HashSet<AbilityMetric>();
            for (final CoreAbility ability : CoreAbility.getAbilities()) {
                metrics.add(new AbilityMetric(playerAbilityEntities, ability.getName()));
            }
            final List<AbilityMetric> sortedMetrics = new ArrayList<AbilityMetric>(metrics);
            Collections.sort(sortedMetrics);
            MetricType.constructSheetByMetrics(sheet, vertical, sortedMetrics, startTime, endTime);
        }
    }, 
    SPELLS_WINTER {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<? extends Metric> sortedMetrics = ElementMetrics.getInstance().getWinterKeeperHook().processSpellsWinter(sheet, vertical, playTimeFilter, sortMethod, startTime, endTime, metricsRepository);
            MetricType.constructSheetByMetrics(sheet, vertical, sortedMetrics, startTime, endTime);
        }
    }, 
    PROGRESSION {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPlaySessionEntity> newPlayers = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerPlaySessionEntity> newCurrentPlayers = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerDuelSessionEntity> playerDuels = MetricType.sort((List<PlayerDuelSessionEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerDuelSessionEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerKillEntity> playerKills = MetricType.sort((List<PlayerKillEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerKillEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerDeathEntity> playerDeaths = MetricType.sort((List<PlayerDeathEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerDeathEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerSetHomeEntity> playerSetHomes = MetricType.sort((List<PlayerSetHomeEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerSetHomeEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerAbilityEntity> playerAbilities = MetricType.sort((List<PlayerAbilityEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerAbilityEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerKitEntity> playerKits = MetricType.sort((List<PlayerKitEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerKitEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerAbilityBindEntity> playerAbilityBinds = MetricType.sort((List<PlayerAbilityBindEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerAbilityBindEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerChooseElementEntity> playerChooseElements = MetricType.sort((List<PlayerChooseElementEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerChooseElementEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerChooseCommandEntity> playerChooseCommands = MetricType.sort((List<PlayerChooseCommandEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerChooseCommandEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerCraftEntity> playerCrafts = MetricType.sort((List<PlayerCraftEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerCraftEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerWorldMoveEntity> worldMoveEntities = MetricType.sort((List<PlayerWorldMoveEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerWorldMoveEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerPurchaseEntity> playerPurchaseEntities = MetricType.sort((List<PlayerPurchaseEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerPurchaseEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new NewPlayersMetric(newPlayers));
            metrics.add(new AverageSessionDurationPlayMetric("\u0412\u0440\u0435\u043c\u044f \u0441\u0435\u0441\u0441\u0438\u0438 \u043d\u043e\u0432\u044b\u0445 \u0438\u0433\u0440\u043e\u043a\u043e\u0432 (\u0441\u0435\u043a)", newCurrentPlayers));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041e\u0442\u043a\u0440\u044b\u0442\u0438\u0435 \u043c\u0435\u043d\u044e /choose (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerChooseCommands));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041e\u0442\u043a\u0440\u044b\u0442\u0438\u0435 \u043c\u0435\u043d\u044e /choose (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerChooseCommands));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u0412\u044b\u0431\u043e\u0440 \u043f\u0435\u0440\u0432\u043e\u0439 \u0441\u0442\u0438\u0445\u0438\u0438 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerChooseElements));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u0412\u044b\u0431\u043e\u0440 \u043f\u0435\u0440\u0432\u043e\u0439 \u0441\u0442\u0438\u0445\u0438\u0438 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerChooseElements));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0440\u0438\u0432\u044f\u0437\u043a\u0430 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerAbilityBinds));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0440\u0438\u0432\u044f\u0437\u043a\u0430 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerAbilityBinds));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u043e\u043b\u0443\u0447\u0435\u043d\u0438\u0435 \u043a\u0438\u0442\u0430 /kits (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerKits));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u043e\u043b\u0443\u0447\u0435\u043d\u0438\u0435 \u043a\u0438\u0442\u0430 /kits (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerKits));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u0412\u044b\u0445\u043e\u0434 \u0441\u043e \u0441\u043f\u0430\u0432\u043d\u0430 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)worldMoveEntities));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u0412\u044b\u0445\u043e\u0434 \u0441\u043e \u0441\u043f\u0430\u0432\u043d\u0430 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)worldMoveEntities));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u044f \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerAbilities));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerAbilities));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u044b\u0439 \u043a\u0440\u0430\u0444\u0442 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerCrafts));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u044b\u0439 \u043a\u0440\u0430\u0444\u0442 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerCrafts));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u044b\u0439 /sethome (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerSetHomes));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u044b\u0439 /sethome (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerSetHomes));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u0441\u043c\u0435\u0440\u0442\u044c (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerDeaths));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u0441\u043c\u0435\u0440\u0442\u044c (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerDeaths));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u043e\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u0430 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerKills));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u043e\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u0430 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerKills));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u0434\u0443\u044d\u043b\u044c (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerDuels));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u0434\u0443\u044d\u043b\u044c (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerDuels));
            metrics.add(new CountAdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u043f\u043e\u043a\u0443\u043f\u043a\u0430 (\u0448\u0442)", (List<Object>)newPlayers, (List<Object>)playerPurchaseEntities));
            metrics.add(new AdvancedAverageMetric<Object, Object>("\u041f\u0435\u0440\u0432\u0430\u044f \u043f\u043e\u043a\u0443\u043f\u043a\u0430 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerPurchaseEntities));
            metrics.add(new AdvancedAverageEventToEventMetric<Object, Object, Object>("\u0412\u0440\u0435\u043c\u044f \u043e\u0442 \u0441\u043c\u0435\u0440\u0442\u0438 \u0434\u043e \u043f\u043e\u043a\u0443\u043f\u043a\u0438 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerDeaths, (List<Object>)playerPurchaseEntities));
            metrics.add(new AdvancedAverageEventToEventMetric<Object, Object, Object>("\u0412\u0440\u0435\u043c\u044f \u043e\u0442 \u0441\u043c\u0435\u0440\u0442\u0438 \u0434\u043e \u043f\u043e\u043a\u0443\u043f\u043a\u0438 (\u0441\u0435\u043a)", (List<Object>)newPlayers, (List<Object>)playerKills, (List<Object>)playerPurchaseEntities));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    RETENTION {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPlaySessionEntity> playersPlaySession = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPlaySessionEntity> newPlayers = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, "playerName"), sortMethod);
            final List<PlayerPlaySessionEntity> newPlayersHuge = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getNewStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime - (endTime - startTime), endTime, "playerName"), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new NewPlayersMetric(newPlayers));
            metrics.add(new ExactRetentionMetric(newPlayersHuge, playersPlaySession, 1));
            metrics.add(new ExactRetentionMetric(newPlayersHuge, playersPlaySession, 3));
            metrics.add(new ExactRetentionMetric(newPlayersHuge, playersPlaySession, 7));
            metrics.add(new ExactRetentionMetric(newPlayersHuge, playersPlaySession, 28));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    PLAYTIME {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPlaySessionEntity> playersPlaySession = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Map<String, List<PlayerPlaySessionEntity>> sorted = new HashMap<String, List<PlayerPlaySessionEntity>>();
            final Set<String> foundServers = new HashSet<String>();
            for (final PlayerPlaySessionEntity playerPlaySessionEntity : playersPlaySession) {
                final List<PlayerPlaySessionEntity> current = sorted.computeIfAbsent(playerPlaySessionEntity.getPlayerName(), string -> new ArrayList());
                current.add(playerPlaySessionEntity);
                foundServers.add(playerPlaySessionEntity.getServerName());
            }
            final List<PlayTimeMetric> metrics = new ArrayList<PlayTimeMetric>();
            for (final Map.Entry<String, List<PlayerPlaySessionEntity>> entry : sorted.entrySet()) {
                final String name = entry.getKey();
                final List<PlayerPlaySessionEntity> data = entry.getValue();
                metrics.add(new TimeMetric(name, data));
            }
            MetricType.constructPlayTimeSheet(sheet, metrics, new ArrayList<String>(foundServers), startTime, endTime);
        }
    }, 
    PRIVILEGE {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPrivilegeEntity> playerPrivilegeEntities = MetricType.sort((List<PlayerPrivilegeEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPrivilegeEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final Set<String> foundGroups = new HashSet<String>();
            for (final PlayerPrivilegeEntity playerPlaySessionEntity : playerPrivilegeEntities) {
                foundGroups.add(playerPlaySessionEntity.getDonate());
            }
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final String group : foundGroups) {
                metrics.add(new PrivilegeMetric(playerPrivilegeEntities, group, 30, false));
                metrics.add(new PrivilegeMetric(playerPrivilegeEntities, group, 30, true));
                metrics.add(new PrivilegeMetric(playerPrivilegeEntities, group, 90, false));
                metrics.add(new PrivilegeMetric(playerPrivilegeEntities, group, 90, true));
                metrics.add(new PrivilegeMetric(playerPrivilegeEntities, group, 0, false));
                metrics.add(new EmptyMetric());
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    TASKS {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerTaskEntity> playerTaskEntities = MetricType.sort((List<PlayerTaskEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerTaskEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            for (final Map.Entry<TaskType, TaskConfiguration> entry : ((ru.elementcraft.elementtasks.config.Configuration)ElementTasks.getInstance().getConfigurationProvider().get()).getTasks().getTasks().entrySet()) {
                metrics.add(new TasksMetric(playerTaskEntities, entry.getKey(), entry.getValue()));
            }
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    ENDER {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerGetEnderChestSlotQuestEntity> playerGetEnderChestSlotQuestEntities = MetricType.sort((List<PlayerGetEnderChestSlotQuestEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerGetEnderChestSlotQuestEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPurchaseEnderChestSlotQuestEntity> playerPurchaseEnderChestSlotQuestEntities = MetricType.sort((List<PlayerPurchaseEnderChestSlotQuestEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPurchaseEnderChestSlotQuestEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPurchaseEnderChestSlotVaultEntity> playerPurchaseEnderChestSlotVaultEntities = MetricType.sort((List<PlayerPurchaseEnderChestSlotVaultEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPurchaseEnderChestSlotVaultEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPurchaseEnderChestSlotElementVaultEntity> playerPurchaseEnderChestSlotElementVaultEntities = MetricType.sort((List<PlayerPurchaseEnderChestSlotElementVaultEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPurchaseEnderChestSlotElementVaultEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerPurchaseEnderChestSlotElementEntity> playerPurchaseEnderChestSlotElementEntities = MetricType.sort((List<PlayerPurchaseEnderChestSlotElementEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPurchaseEnderChestSlotElementEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new EnderChestQuestMetric(playerGetEnderChestSlotQuestEntities));
            metrics.add(new EnderChestPurchaseQuestMetric(playerPurchaseEnderChestSlotQuestEntities));
            metrics.add(new EnderChestPurchaseVaultMetric(playerPurchaseEnderChestSlotVaultEntities));
            metrics.add(new EnderChestPurchaseElementVaultMetric(playerPurchaseEnderChestSlotElementVaultEntities));
            metrics.add(new EnderChestPurchaseElement(playerPurchaseEnderChestSlotElementEntities));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    REFERALS {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerReferralActionEntity> playerReferralActionEntities = MetricType.sort((List<PlayerReferralActionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerReferralActionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = Arrays.asList(new TotalReferralsCountMetric(playerReferralActionEntities), new NewReferralsCountMetric(playerReferralActionEntities), new DeletedReferralsCountMetric(playerReferralActionEntities), new PlayersWithNReferralsCountMetric(playerReferralActionEntities, 1), new PlayersWithNReferralsCountMetric(playerReferralActionEntities, 2), new PlayersWithNReferralsCountMetric(playerReferralActionEntities, 3), new PlayersWithNReferralsCountMetric(playerReferralActionEntities, 4), new PlayersWithNReferralsCountMetric(playerReferralActionEntities, 5));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    NEWBIES {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerConnectedBungeeEntity> playerConnectedBungeeEntities = MetricType.sort((List<PlayerConnectedBungeeEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerConnectedBungeeEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerConnectedLobbyEntity> playerConnectedLobbyEntities = MetricType.sort((List<PlayerConnectedLobbyEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerConnectedLobbyEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerLeavedSpawnAbilitiesEntity> playerLeavedSpawnAbilitiesEntities = MetricType.sort((List<PlayerLeavedSpawnAbilitiesEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerLeavedSpawnAbilitiesEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerCreatedToolEntity> playerCreatedToolEntities = MetricType.sort((List<PlayerCreatedToolEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerCreatedToolEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerClanStatisticsEntity> playerClanStatisticsEntities = MetricType.sort((List<PlayerClanStatisticsEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerClanStatisticsEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new ConnectedBungeeCountMetric(playerConnectedBungeeEntities));
            metrics.add(new ConnectedLobbyCountMetric(playerConnectedLobbyEntities));
            metrics.add(new AverageTimeConnectToLobbyMetric(playerConnectedLobbyEntities));
            metrics.add(new ChoosedElementCountMetric(playerLeavedSpawnAbilitiesEntities));
            metrics.add(new NotChoosedElementCountMetric(playerLeavedSpawnAbilitiesEntities));
            metrics.add(new AverageAbilitiesSlotsFillMetric(playerLeavedSpawnAbilitiesEntities));
            metrics.add(new AverageTimeCraftToolMetric(playerCreatedToolEntities));
            metrics.add(new ClanMembersCountMetric(playerClanStatisticsEntities));
            metrics.add(new NonClanMembersCountMetric(playerClanStatisticsEntities));
            metrics.add(new AverageTimePlayerClanMetric(playerClanStatisticsEntities));
            metrics.add(new AverageTimePlayerNonClanMetric(playerClanStatisticsEntities));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    }, 
    PVP {
        @Override
        public void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
            final List<PlayerPlaySessionEntity> playerPlaySessionEntities = MetricType.sort((List<PlayerPlaySessionEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerPlaySessionEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<PlayerTeleportedPvpEntity> playerTeleportedPvpEntities = MetricType.sort((List<PlayerTeleportedPvpEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerTeleportedPvpEntity.class, startTime, endTime, playTimeFilter), sortMethod);
            final List<Metric> metrics = new ArrayList<Metric>();
            metrics.add(new PVPCountMetric(playerTeleportedPvpEntities));
            metrics.add(new NonPVPCountMetric(playerPlaySessionEntities, playerTeleportedPvpEntities));
            MetricType.constructSheetByMetrics(sheet, vertical, metrics, startTime, endTime);
        }
    };
    
    public abstract void create(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository);
    
    private static void constructSheetByMetrics(final Sheet sheet, final boolean vertical, final List<? extends Metric> metrics, final long startTime, final long endTime) {
        if (vertical) {
            constructVerticalSheetByMetrics(sheet, metrics, startTime, endTime);
            return;
        }
        constructHorizontalSheetByMetrics(sheet, metrics, startTime, endTime);
    }
    
    private static void constructHorizontalSheetByMetrics(final Sheet sheet, final List<? extends Metric> metrics, final long startTime, final long endTime) {
        final long days = Duration.ofMillis(endTime - startTime).toDays();
        for (int i = 0; i <= days; ++i) {
            final Row row = sheet.createRow(i);
            final long startDuration = startTime + Duration.ofDays(i - 1).toMillis();
            final long endDuration = startDuration + Duration.ofDays(1L).toMillis();
            final List<Metric> copyMetrics = new ArrayList<Metric>();
            copyMetrics.add(new NameableMetric(createDayData(i, startDuration)));
            copyMetrics.addAll(metrics);
            for (int k = 0; k < copyMetrics.size(); ++k) {
                final Cell cell = row.createCell(k);
                setCellStyle(cell);
                final Metric metric = copyMetrics.get(k);
                if (i != 0 || k != 0) {
                    if (i == 0 || k == 0) {
                        cell.setCellValue(metric.getName());
                    }
                    else {
                        final Object value = metric.calculateValue(startDuration, endDuration, i);
                        setCellValue(cell, value);
                    }
                }
            }
        }
        normalizeLength(sheet);
    }
    
    private static void constructVerticalSheetByMetrics(final Sheet sheet, final List<? extends Metric> metrics, final long startTime, final long endTime) {
        final long days = Duration.ofMillis(endTime - startTime).toDays();
        final List<Metric> copyMetrics = new ArrayList<Metric>();
        copyMetrics.add(new NameableMetric("test"));
        copyMetrics.addAll(metrics);
        for (int i = 0; i < copyMetrics.size(); ++i) {
            final Row row = sheet.createRow(i);
            final Metric metric = copyMetrics.get(i);
            for (int k = 0; k <= days; ++k) {
                final Cell cell = row.createCell(k);
                setCellStyle(cell);
                final long startDuration = startTime + Duration.ofDays(k - 1).toMillis();
                final long endDuration = startDuration + Duration.ofDays(1L).toMillis();
                if (i != 0 || k != 0) {
                    if (i == 0) {
                        cell.setCellValue(createDayData(k, startDuration));
                    }
                    else if (k == 0) {
                        cell.setCellValue(metric.getName());
                    }
                    else {
                        final Object value = metric.calculateValue(startDuration, endDuration, k);
                        setCellValue(cell, value);
                    }
                }
            }
        }
        normalizeLength(sheet);
    }
    
    private static void constructPlayTimeSheet(final Sheet sheet, final List<? extends PlayTimeMetric> metrics, final List<String> servers, final long startTime, final long endTime) {
        final long days = Duration.ofMillis(endTime - startTime).toDays();
        Collections.sort(servers);
        final PlayTimeMetric emptyMetric = new PlayTimeMetric() {
            @Override
            public String getName() {
                return "";
            }
            
            @Override
            public Object calculateValue(final long start, final long end, final String serverName, final int day) {
                return null;
            }
        };
        final List<PlayTimeMetric> copyMetrics = new ArrayList<PlayTimeMetric>();
        copyMetrics.add(emptyMetric);
        copyMetrics.add(emptyMetric);
        copyMetrics.addAll(metrics);
        for (int i = 0; i < copyMetrics.size(); ++i) {
            final Row row = sheet.createRow(i);
            final PlayTimeMetric metric = copyMetrics.get(i);
            int cellIndex = 0;
            for (int k = 0; k <= days; ++k) {
                for (final String server : servers) {
                    if ((i == 0 || i == 1) && k == 0) {
                        ++cellIndex;
                        break;
                    }
                    final Cell cell = row.createCell(cellIndex);
                    setCellStyle(cell);
                    final long startDuration = startTime + Duration.ofDays(k - 1).toMillis();
                    final long endDuration = startDuration + Duration.ofDays(1L).toMillis();
                    if (i == 0) {
                        cell.setCellValue(createDayData(k, startDuration));
                        ++cellIndex;
                    }
                    else if (i == 1) {
                        cell.setCellValue(server);
                        ++cellIndex;
                    }
                    else {
                        if (k == 0) {
                            cell.setCellValue(metric.getName());
                            ++cellIndex;
                            break;
                        }
                        final Object value = metric.calculateValue(startDuration, endDuration, server, k);
                        setCellValue(cell, value);
                        ++cellIndex;
                    }
                }
            }
        }
        final int serversCount = servers.size();
        if (serversCount > 1) {
            for (int d = 1; d <= days * serversCount; d += serversCount) {
                sheet.addMergedRegion(new CellRangeAddress(0, 0, d, d + (serversCount - 1)));
            }
        }
        normalizeLength(sheet);
    }
    
    private static void setCellStyle(final Cell cell) {
        final CellStyle cellStyle = cell.getSheet().getWorkbook().createCellStyle();
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        cell.setCellStyle(cellStyle);
    }
    
    private static void normalizeLength(final Sheet sheet) {
        final int lastRowNum = sheet.getLastRowNum();
        int maxColumns = 0;
        for (int i = 0; i <= lastRowNum; ++i) {
            final Row row = sheet.getRow(i);
            if (row != null) {
                maxColumns = Math.max(maxColumns, row.getLastCellNum());
            }
        }
        for (int col = 0; col < maxColumns; ++col) {
            sheet.autoSizeColumn(col, true);
        }
    }
    
    private static void setCellValue(final Cell cell, final Object value) {
        if (value instanceof final String string) {
            cell.setCellValue(string);
        }
        else if (value instanceof final Number number) {
            if (value instanceof final Double aDouble) {
                cell.setCellValue(new BigDecimal(aDouble).setScale(3, RoundingMode.HALF_UP).doubleValue());
            }
            else {
                cell.setCellValue((double)number.longValue());
            }
        }
    }
    
    public static <T extends StatisticsEntity> List<T> sort(final List<T> data, final SortMethod sortMethod) {
        final List<T> sorted = new ArrayList<T>();
        for (final T statistics : data) {
            if (sortMethod.sort(statistics)) {
                sorted.add(statistics);
            }
        }
        Collections.sort(sorted);
        return sorted;
    }
    
    private static String createDayData(final int day, final long date) {
        return "\u0414\u0435\u043d\u044c " + day + " (" + new SimpleDateFormat("dd.MM.yyyy").format(new Date(date));
    }
}
