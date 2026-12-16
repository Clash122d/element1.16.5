// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedBungeeEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class ConnectedBungeeCountMetric extends CountMetric<PlayerConnectedBungeeEntity>
{
    public ConnectedBungeeCountMetric(final List<PlayerConnectedBungeeEntity> statisticsEntityList) {
        super(statisticsEntityList, s -> true);
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b-\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0438\u043b\u0438\u0441\u044c \u043a \u0441\u0435\u0440\u0432\u0435\u0440\u0443";
    }
}
