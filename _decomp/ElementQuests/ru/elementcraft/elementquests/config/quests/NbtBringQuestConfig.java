// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import lombok.Generated;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import ru.elementcraft.elementquests.utils.ItemUtils;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class NbtBringQuestConfig implements QuestConfig
{
    private int count;
    private ItemConfiguration icon;
    private ComponentWrapper message;
    private List<String> rewardCommands;
    private int rewardFreeSpace;
    private String nbt;
    
    @Override
    public boolean isCompleted(final QuestProgress questProgress, final Player player) {
        return this.getProgress(questProgress, player) >= this.count;
    }
    
    @Override
    public double getProgress(final QuestProgress questProgress, final Player player) {
        int count = 0;
        for (final ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack != null) {
                if (this.isCorrectNbt(itemStack)) {
                    count += itemStack.getAmount();
                }
            }
        }
        return count;
    }
    
    @Override
    public void onComplete(final String npcName, final QuestProgress questProgress, final Player player) {
        super.onComplete(npcName, questProgress, player);
        ItemUtils.removeInventoryItems(player, this::isCorrectNbt, this.count);
    }
    
    private boolean isCorrectNbt(final ItemStack itemStack) {
        final String[] tags = this.nbt.split(":");
        return tags.length == 2 && (boolean)NBT.get(itemStack, readableItemNBT -> {
            final String value = readableItemNBT.getString(tags[0]);
            if (value == null) {
                return false;
            }
            else {
                return value.startsWith(tags[1]);
            }
        });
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
    public String getNbt() {
        return this.nbt;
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
    public void setNbt(final String nbt) {
        this.nbt = nbt;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof NbtBringQuestConfig)) {
            return false;
        }
        final NbtBringQuestConfig other = (NbtBringQuestConfig)o;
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
        final Object this$nbt = this.getNbt();
        final Object other$nbt = other.getNbt();
        if (this$nbt == null) {
            if (other$nbt == null) {
                return true;
            }
        }
        else if (this$nbt.equals(other$nbt)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof NbtBringQuestConfig;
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
        final Object $nbt = this.getNbt();
        result = result * 59 + (($nbt == null) ? 43 : $nbt.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "NbtBringQuestConfig(count=" + this.getCount() + ", icon=" + String.valueOf(this.getIcon()) + ", message=" + String.valueOf(this.getMessage()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", rewardFreeSpace=" + this.getRewardFreeSpace() + ", nbt=" + this.getNbt();
    }
    
    @Generated
    public NbtBringQuestConfig() {
    }
    
    @Generated
    public NbtBringQuestConfig(final int count, final ItemConfiguration icon, final ComponentWrapper message, final List<String> rewardCommands, final int rewardFreeSpace, final String nbt) {
        this.count = count;
        this.icon = icon;
        this.message = message;
        this.rewardCommands = rewardCommands;
        this.rewardFreeSpace = rewardFreeSpace;
        this.nbt = nbt;
    }
}
