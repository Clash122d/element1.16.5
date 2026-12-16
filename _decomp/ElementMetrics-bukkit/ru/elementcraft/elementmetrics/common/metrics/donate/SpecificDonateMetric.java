// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.donate;

import lombok.Generated;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueDonateEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerDonateEntity;
import java.util.List;
import ru.elementcraft.elementmetrics.common.metrics.Metric;

public class SpecificDonateMetric implements Metric
{
    private final String address;
    private final List<PlayerDonateEntity> statisticsEntityList;
    private final List<PlayerUniqueDonateEntity> playerUniqueAddressEntities;
    
    @Override
    public String getName() {
        return this.address;
    }
    
    @Override
    public Object calculateValue(final long start, final long end, final int day) {
        final List<PlayerDonateEntity> sortedDonate = new ArrayList<PlayerDonateEntity>();
        final List<PlayerUniqueDonateEntity> sortedUniqueDonate = new ArrayList<PlayerUniqueDonateEntity>();
        final List<String> foundGroups = new ArrayList<String>();
        for (final PlayerDonateEntity statisticsEntity : this.statisticsEntityList) {
            if (statisticsEntity.getTimeAdded() >= start && statisticsEntity.getTimeAdded() <= end) {
                sortedDonate.add(statisticsEntity);
                foundGroups.add(statisticsEntity.getDonate());
            }
        }
        for (final PlayerUniqueDonateEntity playerUniqueDonate : this.playerUniqueAddressEntities) {
            if (!playerUniqueDonate.getAddress().equals(this.address)) {
                continue;
            }
            if (playerUniqueDonate.getTimeAdded() < start || playerUniqueDonate.getTimeAdded() > end) {
                continue;
            }
            sortedUniqueDonate.add(playerUniqueDonate);
        }
        return sortedDonate.size() + " - " + createStringList(foundGroups) + "\n" + sortedUniqueDonate.size() + " - UNIQUE";
    }
    
    private static String createStringList(final List<String> collection) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < collection.size(); ++i) {
            final String data = collection.get(i);
            sb.append(data);
            if (i != collection.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
    
    @Generated
    public SpecificDonateMetric(final String address, final List<PlayerDonateEntity> statisticsEntityList, final List<PlayerUniqueDonateEntity> playerUniqueAddressEntities) {
        this.address = address;
        this.statisticsEntityList = statisticsEntityList;
        this.playerUniqueAddressEntities = playerUniqueAddressEntities;
    }
}
