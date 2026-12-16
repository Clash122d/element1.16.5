// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common.metrics.quests;

import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerQuestCompleteEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class QuestCompleteMetric extends CountMetric<PlayerQuestCompleteEntity>
{
    private final String npcName;
    private final int questId;
    private final boolean infinity;
    
    public QuestCompleteMetric(final List<PlayerQuestCompleteEntity> statisticsEntityList, final String npcName, final int questId, final boolean infinity) {
        super(statisticsEntityList, statisticsEntity -> {
            if (!statisticsEntity.getNpcName().equals(npcName)) {
                return false;
            }
            else if (infinity) {
                return (boolean)statisticsEntity.getInfinityQuest();
            }
            else {
                return statisticsEntity.getQuestId() == questId;
            }
        });
        this.npcName = npcName;
        this.questId = questId;
        this.infinity = infinity;
    }
    
    @Override
    public String getName() {
        if (this.infinity) {
            return this.npcName + " Infinity";
        }
        return this.npcName + " - " + this.questId;
    }
}
