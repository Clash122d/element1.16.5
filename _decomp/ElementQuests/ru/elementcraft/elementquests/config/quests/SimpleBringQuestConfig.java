// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import lombok.Generated;
import ru.elementcraft.elementquests.utils.ItemUtils;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import org.bukkit.Material;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class SimpleBringQuestConfig implements QuestConfig
{
    private int count;
    private ItemConfiguration icon;
    private ComponentWrapper message;
    private List<String> rewardCommands;
    private int rewardFreeSpace;
    private Set<Material> bring;
    
    @Override
    public boolean isCompleted(final QuestProgress questProgress, final Player player) {
        return this.getProgress(questProgress, player) >= this.count;
    }
    
    @Override
    public double getProgress(final QuestProgress questProgress, final Player player) {
        int count = 0;
        for (final ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack != null) {
                if (this.bring.contains(itemStack.getType())) {
                    count += itemStack.getAmount();
                }
            }
        }
        return count;
    }
    
    @Override
    public void onComplete(final String npcName, final QuestProgress questProgress, final Player player) {
        super.onComplete(npcName, questProgress, player);
        ItemUtils.removeInventoryItems(player, itemStack -> this.bring.contains(itemStack.getType()), this.count);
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
    public Set<Material> getBring() {
        return this.bring;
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
    public void setBring(final Set<Material> bring) {
        this.bring = bring;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SimpleBringQuestConfig)) {
            return false;
        }
        final SimpleBringQuestConfig other = (SimpleBringQuestConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        if (this.getRewardFreeSpace() != other.getRewardFreeSpace()) {
            return false;
        }
        final Object this$icon = this.getIcon();
        final Object other$icon = other.getIcon();
        Label_0091: {
            if (this$icon == null) {
                if (other$icon == null) {
                    break Label_0091;
                }
            }
            else if (this$icon.equals(other$icon)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$message = this.getMessage();
        final Object other$message = other.getMessage();
        Label_0128: {
            if (this$message == null) {
                if (other$message == null) {
                    break Label_0128;
                }
            }
            else if (this$message.equals(other$message)) {
                break Label_0128;
            }
            return false;
        }
        final Object this$rewardCommands = this.getRewardCommands();
        final Object other$rewardCommands = other.getRewardCommands();
        Label_0165: {
            if (this$rewardCommands == null) {
                if (other$rewardCommands == null) {
                    break Label_0165;
                }
            }
            else if (this$rewardCommands.equals(other$rewardCommands)) {
                break Label_0165;
            }
            return false;
        }
        final Object this$bring = this.getBring();
        final Object other$bring = other.getBring();
        if (this$bring == null) {
            if (other$bring == null) {
                return true;
            }
        }
        else if (this$bring.equals(other$bring)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof SimpleBringQuestConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCount();
        result = result * 59 + this.getRewardFreeSpace();
        final Object $icon = this.getIcon();
        result = result * 59 + (($icon == null) ? 43 : $icon.hashCode());
        final Object $message = this.getMessage();
        result = result * 59 + (($message == null) ? 43 : $message.hashCode());
        final Object $rewardCommands = this.getRewardCommands();
        result = result * 59 + (($rewardCommands == null) ? 43 : $rewardCommands.hashCode());
        final Object $bring = this.getBring();
        result = result * 59 + (($bring == null) ? 43 : $bring.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "SimpleBringQuestConfig(count=" + this.getCount() + ", icon=" + String.valueOf(this.getIcon()) + ", message=" + String.valueOf(this.getMessage()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", rewardFreeSpace=" + this.getRewardFreeSpace() + ", bring=" + String.valueOf(this.getBring());
    }
    
    @Generated
    public SimpleBringQuestConfig() {
    }
    
    @Generated
    public SimpleBringQuestConfig(final int count, final ItemConfiguration icon, final ComponentWrapper message, final List<String> rewardCommands, final int rewardFreeSpace, final Set<Material> bring) {
        this.count = count;
        this.icon = icon;
        this.message = message;
        this.rewardCommands = rewardCommands;
        this.rewardFreeSpace = rewardFreeSpace;
        this.bring = bring;
    }
}
