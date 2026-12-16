// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import lombok.Generated;
import java.util.HashSet;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import org.bukkit.entity.EntityType;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class KillQuestConfig implements QuestConfig
{
    private int count;
    private ItemConfiguration icon;
    private ComponentWrapper message;
    private List<String> rewardCommands;
    private int rewardFreeSpace;
    private Set<EntityType> kills;
    private boolean different;
    
    @Override
    public boolean isCompleted(final QuestProgress questProgress, final Player player) {
        return this.getProgress(questProgress, player) >= this.count;
    }
    
    @Override
    public double getProgress(final QuestProgress questProgress, final Player player) {
        return questProgress.getProgress();
    }
    
    public void increment(final QuestProgress questProgress, final LivingEntity livingEntity) {
        if (this.kills.contains(livingEntity.getType())) {
            if (!this.different) {
                questProgress.setProgress(questProgress.getProgress() + 1);
                return;
            }
            Set<String> differentData = questProgress.getDifferentData();
            if (differentData == null) {
                differentData = new HashSet<String>();
                questProgress.setDifferentData(differentData);
            }
            if (differentData.contains(livingEntity.getName())) {
                return;
            }
            differentData.add(livingEntity.getName());
            questProgress.setProgress(questProgress.getProgress() + 1);
        }
    }
    
    @Generated
    @Override
    public int getCount() {
        return this.count;
    }
    
    @Generated
    @Override
    public ItemConfiguration getIcon() {
        return this.icon;
    }
    
    @Generated
    @Override
    public ComponentWrapper getMessage() {
        return this.message;
    }
    
    @Generated
    @Override
    public List<String> getRewardCommands() {
        return this.rewardCommands;
    }
    
    @Generated
    @Override
    public int getRewardFreeSpace() {
        return this.rewardFreeSpace;
    }
    
    @Generated
    public Set<EntityType> getKills() {
        return this.kills;
    }
    
    @Generated
    public boolean isDifferent() {
        return this.different;
    }
    
    @Generated
    public void setCount(final int count) {
        this.count = count;
    }
    
    @Generated
    public void setIcon(final ItemConfiguration icon) {
        this.icon = icon;
    }
    
    @Generated
    public void setMessage(final ComponentWrapper message) {
        this.message = message;
    }
    
    @Generated
    public void setRewardCommands(final List<String> rewardCommands) {
        this.rewardCommands = rewardCommands;
    }
    
    @Generated
    public void setRewardFreeSpace(final int rewardFreeSpace) {
        this.rewardFreeSpace = rewardFreeSpace;
    }
    
    @Generated
    public void setKills(final Set<EntityType> kills) {
        this.kills = kills;
    }
    
    @Generated
    public void setDifferent(final boolean different) {
        this.different = different;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof KillQuestConfig)) {
            return false;
        }
        final KillQuestConfig other = (KillQuestConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        if (this.getRewardFreeSpace() != other.getRewardFreeSpace()) {
            return false;
        }
        if (this.isDifferent() != other.isDifferent()) {
            return false;
        }
        final Object this$icon = this.getIcon();
        final Object other$icon = other.getIcon();
        Label_0104: {
            if (this$icon == null) {
                if (other$icon == null) {
                    break Label_0104;
                }
            }
            else if (this$icon.equals(other$icon)) {
                break Label_0104;
            }
            return false;
        }
        final Object this$message = this.getMessage();
        final Object other$message = other.getMessage();
        Label_0141: {
            if (this$message == null) {
                if (other$message == null) {
                    break Label_0141;
                }
            }
            else if (this$message.equals(other$message)) {
                break Label_0141;
            }
            return false;
        }
        final Object this$rewardCommands = this.getRewardCommands();
        final Object other$rewardCommands = other.getRewardCommands();
        Label_0178: {
            if (this$rewardCommands == null) {
                if (other$rewardCommands == null) {
                    break Label_0178;
                }
            }
            else if (this$rewardCommands.equals(other$rewardCommands)) {
                break Label_0178;
            }
            return false;
        }
        final Object this$kills = this.getKills();
        final Object other$kills = other.getKills();
        if (this$kills == null) {
            if (other$kills == null) {
                return true;
            }
        }
        else if (this$kills.equals(other$kills)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof KillQuestConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCount();
        result = result * 59 + this.getRewardFreeSpace();
        result = result * 59 + (this.isDifferent() ? 79 : 97);
        final Object $icon = this.getIcon();
        result = result * 59 + (($icon == null) ? 43 : $icon.hashCode());
        final Object $message = this.getMessage();
        result = result * 59 + (($message == null) ? 43 : $message.hashCode());
        final Object $rewardCommands = this.getRewardCommands();
        result = result * 59 + (($rewardCommands == null) ? 43 : $rewardCommands.hashCode());
        final Object $kills = this.getKills();
        result = result * 59 + (($kills == null) ? 43 : $kills.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "KillQuestConfig(count=" + this.getCount() + ", icon=" + String.valueOf(this.getIcon()) + ", message=" + String.valueOf(this.getMessage()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", rewardFreeSpace=" + this.getRewardFreeSpace() + ", kills=" + String.valueOf(this.getKills()) + ", different=" + this.isDifferent();
    }
    
    @Generated
    public KillQuestConfig() {
    }
    
    @Generated
    public KillQuestConfig(final int count, final ItemConfiguration icon, final ComponentWrapper message, final List<String> rewardCommands, final int rewardFreeSpace, final Set<EntityType> kills, final boolean different) {
        this.count = count;
        this.icon = icon;
        this.message = message;
        this.rewardCommands = rewardCommands;
        this.rewardFreeSpace = rewardFreeSpace;
        this.kills = kills;
        this.different = different;
    }
}
