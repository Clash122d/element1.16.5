// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.hooks;

import ru.elementcraft.elementmetrics.metrics.winterkeeper.WinterKeeperMetric;
import ru.elementcraft.elementwinterkeeper.config.QuestConfiguration;
import java.util.Map;
import ru.elementcraft.elementwinterkeeper.ElementWinterKeeper;
import ru.elementcraft.elementwinterkeeper.config.Configuration;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWinterKeeperCompleteEntity;
import java.util.Iterator;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.elementwinterkeeper.abilities.WinterKeeperAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.elementmetrics.metrics.spell.AbilityWinterMetric;
import java.util.HashSet;
import ru.elementcraft.elementmetrics.MetricType;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityWinterEntity;
import ru.elementcraft.elementmetrics.common.metrics.Metric;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.MetricsRepository;
import ru.elementcraft.elementmetrics.sort.SortMethod;
import ru.elementcraft.elementmetrics.common.PlayTimeFilter;
import org.apache.poi.ss.usermodel.Sheet;

public class WinterKeeperHookImpl implements WinterKeeperHook
{
    @Override
    public List<? extends Metric> processSpellsWinter(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
        final List<PlayerAbilityWinterEntity> playerAbilityEntities = MetricType.sort((List<PlayerAbilityWinterEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerAbilityWinterEntity.class, startTime, endTime, playTimeFilter), sortMethod);
        final Set<AbilityWinterMetric> metrics = new HashSet<AbilityWinterMetric>();
        for (final CoreAbility ability : CoreAbility.getAbilities()) {
            if (!(ability instanceof WinterKeeperAbility)) {
                continue;
            }
            metrics.add(new AbilityWinterMetric(playerAbilityEntities, ability.getName()));
        }
        final List<AbilityWinterMetric> sortedMetrics = new ArrayList<AbilityWinterMetric>(metrics);
        Collections.sort(sortedMetrics);
        return sortedMetrics;
    }
    
    @Override
    public List<? extends Metric> processQuestsWinterKeeper(final Sheet sheet, final boolean vertical, final PlayTimeFilter playTimeFilter, final SortMethod sortMethod, final long startTime, final long endTime, final MetricsRepository metricsRepository) {
        final List<PlayerWinterKeeperCompleteEntity> playerWinterKeeperCompleteEntities = MetricType.sort((List<PlayerWinterKeeperCompleteEntity>)metricsRepository.getStatisticsEntityByTime((Class<T>)PlayerWinterKeeperCompleteEntity.class, startTime, endTime, playTimeFilter), sortMethod);
        final List<Metric> metrics = new ArrayList<Metric>();
        for (final Map.Entry<Integer, Map<Integer, QuestConfiguration>> entry : ((Configuration)ElementWinterKeeper.getInstance().getConfigurationProvider().get()).getMenu().getQuests().entrySet()) {
            final int questId = entry.getKey();
            final Map<Integer, QuestConfiguration> subQuests = entry.getValue();
            for (final Map.Entry<Integer, QuestConfiguration> questEntry : subQuests.entrySet()) {
                final int subQuestId = questEntry.getKey();
                final QuestConfiguration config = questEntry.getValue();
                metrics.add(new WinterKeeperMetric(playerWinterKeeperCompleteEntities, config, questId, subQuestId));
            }
        }
        return metrics;
    }
}
