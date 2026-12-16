// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests;

import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import ru.elementcraft.elementquests.config.QuestConfiguration;
import java.util.Set;
import java.util.HashSet;
import java.util.concurrent.ConcurrentMap;

public class CachedPlayerQuests
{
    private final ConcurrentMap<String, QuestProgress> progress;
    
    public QuestProgress getQuestProgress(final String name) {
        return this.progress.get(name);
    }
    
    public QuestProgress getOrCreateQuestProgress(final String name) {
        return this.progress.computeIfAbsent(name, s -> {
            new QuestProgress(1, 0, 0L, false, new HashSet<String>());
            return;
        });
    }
    
    public QuestConfig getQuestConfig(final String name, final QuestConfiguration questConfiguration) {
        final QuestProgress questProgress = this.getOrCreateQuestProgress(name);
        if (questProgress.isReachedInfinityQuests()) {
            return questConfiguration.getInfinityQuest().getQuest();
        }
        return questConfiguration.getQuests().get(questProgress.getQuestId());
    }
    
    public void applyQuestData(final QuestDataApplier questDataApplier, final QuestConfiguration questConfiguration) {
        for (final QuestProgress questProgress : this.progress.values()) {
            if (questProgress.isReachedInfinityQuests()) {
                questDataApplier.apply(questConfiguration.getInfinityQuest().getQuest(), questProgress);
            }
            else {
                final QuestConfig questConfig = questConfiguration.getQuests().get(questProgress.getQuestId());
                if (questConfig == null) {
                    continue;
                }
                questDataApplier.apply(questConfig, questProgress);
            }
        }
    }
    
    @Generated
    public CachedPlayerQuests() {
        this.progress = new ConcurrentHashMap<String, QuestProgress>();
    }
    
    @FunctionalInterface
    public interface QuestDataApplier
    {
        void apply(final QuestConfig questConfig, final QuestProgress questProgress);
    }
}
