// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.sort;

import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Ticker;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.Caffeine;
import ru.elementcraft.elementpromo.ElementPromo;
import lombok.Generated;
import java.util.Iterator;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerUniqueStatisticsEntity;
import ru.elementcraft.elementmetrics.common.repository.entity.StatisticsEntity;
import ru.elementcraft.elementpromo.repository.entity.PromoEntity;
import java.util.List;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.com.github.benmanes.caffeine.cache.LoadingCache;

public class PromoSortMethod implements SortMethod
{
    private static final LoadingCache<UUID, List<PromoEntity>> CACHE;
    private final String promoName;
    
    @Override
    public <T extends StatisticsEntity> boolean sort(final T statistics) {
        if (statistics instanceof final PlayerUniqueStatisticsEntity playerUniqueStatistics) {
            final List<PromoEntity> promoEntities = (List<PromoEntity>)PromoSortMethod.CACHE.get((Object)playerUniqueStatistics.getUuid());
            if (promoEntities != null) {
                for (final PromoEntity promoEntity : promoEntities) {
                    if (promoEntity.getName().equals(this.promoName)) {
                        return true;
                    }
                }
            }
            return false;
        }
        throw new IllegalStateException("PromoSortMethod can only be called on a PlayerUniqueStatisticsEntity");
    }
    
    @Generated
    public PromoSortMethod(final String promoName) {
        this.promoName = promoName;
    }
    
    static {
        CACHE = Caffeine.newBuilder().expireAfterWrite(Duration.ofHours(1L)).ticker(Ticker.systemTicker()).build(uuid -> ElementPromo.getInstance().getPromoRepository().getAllPromoByUUID(uuid));
    }
}
