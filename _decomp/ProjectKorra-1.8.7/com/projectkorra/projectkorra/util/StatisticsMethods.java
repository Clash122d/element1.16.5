// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.Iterator;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.UUID;

@Deprecated
public class StatisticsMethods
{
    public static long getStatisticAbility(final UUID uuid, final CoreAbility ability, final Statistic statistic) {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return 0L;
        }
        final int statId = getId(statistic.getStatisticName(ability));
        return ProjectKorra.statistics.getStatisticCurrent(uuid, statId);
    }
    
    public static void addStatisticAbility(final UUID uuid, final CoreAbility ability, final Statistic statistic, final long statDelta) {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return;
        }
        final int statId = getId(statistic.getStatisticName(ability));
        ProjectKorra.statistics.addStatistic(uuid, statId, statDelta);
    }
    
    public static long getStatisticElement(final UUID uuid, final Element element, final Statistic statistic) {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return 0L;
        }
        long totalValue = 0L;
        for (final int statId : ProjectKorra.statistics.getStatisticsMap(uuid).keySet()) {
            final String abilName = getAbilityName(statId);
            final CoreAbility ability = CoreAbility.getAbility(abilName);
            if (ability == null) {
                continue;
            }
            if (!ability.getElement().equals(element)) {
                continue;
            }
            if (getId(statistic.getStatisticName(ability)) != statId) {
                continue;
            }
            final long value = getStatisticAbility(uuid, ability, statistic);
            totalValue += value;
        }
        return totalValue;
    }
    
    public static long getStatisticTotal(final UUID uuid, final Statistic statistic) {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return 0L;
        }
        long totalValue = 0L;
        for (final int statId : ProjectKorra.statistics.getStatisticsMap(uuid).keySet()) {
            final String abilName = getAbilityName(statId);
            final CoreAbility ability = CoreAbility.getAbility(abilName);
            if (ability == null) {
                continue;
            }
            if (getId(statistic.getStatisticName(ability)) != statId) {
                continue;
            }
            final long value = getStatisticAbility(uuid, ability, statistic);
            totalValue += value;
        }
        return totalValue;
    }
    
    public static long getStatistic(final UUID uuid, final Object object, final Statistic statistic) throws IllegalArgumentException {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return 0L;
        }
        if (object instanceof final CoreAbility coreAbility) {
            return getStatisticAbility(uuid, coreAbility, statistic);
        }
        if (object instanceof final Element element) {
            return getStatisticElement(uuid, element, statistic);
        }
        throw new IllegalArgumentException("Variable object is not a valid input type. Required: CoreAbility or Element.");
    }
    
    public static int getId(final String statName) {
        return 0;
    }
    
    public static String getAbilityName(final int id) {
        if (!ProjectKorra.isStatisticsEnabled()) {
            return "";
        }
        if (!ProjectKorra.statistics.getKeysById().containsKey(id)) {
            return "";
        }
        final String statName = ProjectKorra.statistics.getKeysById().get(id);
        final String[] split = statName.split("_");
        if (split.length < 2) {
            return "";
        }
        return split[1];
    }
}
