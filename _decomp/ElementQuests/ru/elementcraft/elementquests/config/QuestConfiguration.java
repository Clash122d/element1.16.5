// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config;

import lombok.Generated;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class QuestConfiguration
{
    private ComponentWrapper name;
    private Map<Integer, QuestConfig> quests;
    private InfinityQuestConfiguration infinityQuest;
    
    @Generated
    public ComponentWrapper getName() {
        return this.name;
    }
    
    @Generated
    public Map<Integer, QuestConfig> getQuests() {
        return this.quests;
    }
    
    @Generated
    public InfinityQuestConfiguration getInfinityQuest() {
        return this.infinityQuest;
    }
    
    @Generated
    public void setName(final ComponentWrapper name) {
        this.name = name;
    }
    
    @Generated
    public void setQuests(final Map<Integer, QuestConfig> quests) {
        this.quests = quests;
    }
    
    @Generated
    public void setInfinityQuest(final InfinityQuestConfiguration infinityQuest) {
        this.infinityQuest = infinityQuest;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QuestConfiguration)) {
            return false;
        }
        final QuestConfiguration other = (QuestConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0065: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0065;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$quests = this.getQuests();
        final Object other$quests = other.getQuests();
        Label_0102: {
            if (this$quests == null) {
                if (other$quests == null) {
                    break Label_0102;
                }
            }
            else if (this$quests.equals(other$quests)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$infinityQuest = this.getInfinityQuest();
        final Object other$infinityQuest = other.getInfinityQuest();
        if (this$infinityQuest == null) {
            if (other$infinityQuest == null) {
                return true;
            }
        }
        else if (this$infinityQuest.equals(other$infinityQuest)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof QuestConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $quests = this.getQuests();
        result = result * 59 + (($quests == null) ? 43 : $quests.hashCode());
        final Object $infinityQuest = this.getInfinityQuest();
        result = result * 59 + (($infinityQuest == null) ? 43 : $infinityQuest.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "QuestConfiguration(name=" + String.valueOf(this.getName()) + ", quests=" + String.valueOf(this.getQuests()) + ", infinityQuest=" + String.valueOf(this.getInfinityQuest());
    }
    
    @Generated
    public QuestConfiguration() {
    }
    
    @Generated
    public QuestConfiguration(final ComponentWrapper name, final Map<Integer, QuestConfig> quests, final InfinityQuestConfiguration infinityQuest) {
        this.name = name;
        this.quests = quests;
        this.infinityQuest = infinityQuest;
    }
}
