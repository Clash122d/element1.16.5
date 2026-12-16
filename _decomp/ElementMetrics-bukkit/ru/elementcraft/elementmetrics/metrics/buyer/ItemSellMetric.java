// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.buyer;

import ru.elementcraft.commons.paper.BukkitTranslations;
import java.util.List;
import ru.elementcraft.commons.universal.util.DoubleRange;
import org.bukkit.Material;
import ru.elementcraft.elementmetrics.repository.entity.PlayerItemSellEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class ItemSellMetric extends CountMetric<PlayerItemSellEntity>
{
    private final Material material;
    private final DoubleRange doubleRange;
    
    public ItemSellMetric(final List<PlayerItemSellEntity> statisticsEntityList, final Material material, final DoubleRange doubleRange) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getMaterialType() == material);
        this.material = material;
        this.doubleRange = doubleRange;
    }
    
    @Override
    public String getName() {
        return BukkitTranslations.Companion.translate(this.material) + " " + this.doubleRange.getMin() + "-" + this.doubleRange.getMax();
    }
}
