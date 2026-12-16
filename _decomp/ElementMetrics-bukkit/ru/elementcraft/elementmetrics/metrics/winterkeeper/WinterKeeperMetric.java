// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.winterkeeper;

import java.util.List;
import ru.elementcraft.elementwinterkeeper.config.QuestConfiguration;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerWinterKeeperCompleteEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class WinterKeeperMetric extends CountMetric<PlayerWinterKeeperCompleteEntity>
{
    private static final PlainTextComponentSerializer PLAIN_TEXT_COMPONENT_SERIALIZER;
    private final QuestConfiguration questConfiguration;
    private final int questSubId;
    
    public WinterKeeperMetric(final List<PlayerWinterKeeperCompleteEntity> statisticsEntityList, final QuestConfiguration questConfiguration, final int questId, final int questSubId) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getQuestId() == questId && statisticsEntity.getQuestSubId() == questSubId);
        this.questConfiguration = questConfiguration;
        this.questSubId = questSubId;
    }
    
    @Override
    public String getName() {
        return WinterKeeperMetric.PLAIN_TEXT_COMPONENT_SERIALIZER.serialize(this.questConfiguration.getDisplayName().asComponent()) + ": \u0417\u0430\u0434\u0430\u043d\u0438\u0435 " + this.questSubId;
    }
    
    static {
        PLAIN_TEXT_COMPONENT_SERIALIZER = PlainTextComponentSerializer.plainText();
    }
}
