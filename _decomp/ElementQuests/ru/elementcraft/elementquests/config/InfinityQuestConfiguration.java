// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.elementquests.config.quests.QuestConfig;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class InfinityQuestConfiguration
{
    private QuestConfig quest;
    private ItemConfiguration cooldownIcon;
    
    @Generated
    public QuestConfig getQuest() {
        return this.quest;
    }
    
    @Generated
    public ItemConfiguration getCooldownIcon() {
        return this.cooldownIcon;
    }
    
    @Generated
    public void setQuest(final QuestConfig quest) {
        this.quest = quest;
    }
    
    @Generated
    public void setCooldownIcon(final ItemConfiguration cooldownIcon) {
        this.cooldownIcon = cooldownIcon;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof InfinityQuestConfiguration)) {
            return false;
        }
        final InfinityQuestConfiguration other = (InfinityQuestConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$quest = this.getQuest();
        final Object other$quest = other.getQuest();
        Label_0065: {
            if (this$quest == null) {
                if (other$quest == null) {
                    break Label_0065;
                }
            }
            else if (this$quest.equals(other$quest)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$cooldownIcon = this.getCooldownIcon();
        final Object other$cooldownIcon = other.getCooldownIcon();
        if (this$cooldownIcon == null) {
            if (other$cooldownIcon == null) {
                return true;
            }
        }
        else if (this$cooldownIcon.equals(other$cooldownIcon)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof InfinityQuestConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $quest = this.getQuest();
        result = result * 59 + (($quest == null) ? 43 : $quest.hashCode());
        final Object $cooldownIcon = this.getCooldownIcon();
        result = result * 59 + (($cooldownIcon == null) ? 43 : $cooldownIcon.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "InfinityQuestConfiguration(quest=" + String.valueOf(this.getQuest()) + ", cooldownIcon=" + String.valueOf(this.getCooldownIcon());
    }
    
    @Generated
    public InfinityQuestConfiguration() {
    }
    
    @Generated
    public InfinityQuestConfiguration(final QuestConfig quest, final ItemConfiguration cooldownIcon) {
        this.quest = quest;
        this.cooldownIcon = cooldownIcon;
    }
}
