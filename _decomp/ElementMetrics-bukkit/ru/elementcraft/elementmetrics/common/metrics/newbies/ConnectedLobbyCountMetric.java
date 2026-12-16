// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.newbies;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerConnectedLobbyEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class ConnectedLobbyCountMetric extends CountMetric<PlayerConnectedLobbyEntity>
{
    public ConnectedLobbyCountMetric(final List<PlayerConnectedLobbyEntity> statisticsEntityList) {
        super(statisticsEntityList, s -> true);
    }
    
    @Override
    public String getName() {
        return "\u041a\u043e\u043b-\u0432\u043e \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u0432\u043e\u0448\u043b\u0438 \u0432 \u043b\u043e\u0431\u0431\u0438";
    }
}
