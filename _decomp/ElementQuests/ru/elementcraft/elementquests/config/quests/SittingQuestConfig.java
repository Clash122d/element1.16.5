// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import lombok.Generated;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import dev.geco.gsit.api.GSitAPI;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import me.lucko.helper.serialize.Position;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.text.DecimalFormat;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class SittingQuestConfig implements QuestConfig
{
    private static final DecimalFormat DF;
    private int count;
    private ItemConfiguration icon;
    private ComponentWrapper message;
    private List<String> rewardCommands;
    private int rewardFreeSpace;
    private Position position;
    private double radius;
    
    @Override
    public boolean isCompleted(final QuestProgress questProgress, final Player player) {
        return this.getProgress(questProgress, player) >= this.count;
    }
    
    @Override
    public double getProgress(final QuestProgress questProgress, final Player player) {
        return questProgress.getProgress();
    }
    
    @Override
    public String getDisplayProgress(final QuestProgress questProgress, final Player player) {
        return SittingQuestConfig.DF.format(this.getProgress(questProgress, player) / 60.0);
    }
    
    @Override
    public String getDisplayCount() {
        return SittingQuestConfig.DF.format(this.getCount() / 60.0);
    }
    
    public void increment(final QuestProgress questProgress, final Player player) {
        final Location currentLocation = this.position.toLocation();
        final Location playerLocation = player.getLocation();
        if (playerLocation.getWorld() != currentLocation.getWorld()) {
            return;
        }
        if (currentLocation.distanceSquared(playerLocation) > this.radius * this.radius) {
            return;
        }
        if (!GSitAPI.isEntitySitting((LivingEntity)player)) {
            return;
        }
        questProgress.setProgress(questProgress.getProgress() + 1);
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
    public Position getPosition() {
        return this.position;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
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
    public void setPosition(final Position position) {
        this.position = position;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SittingQuestConfig)) {
            return false;
        }
        final SittingQuestConfig other = (SittingQuestConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        if (this.getRewardFreeSpace() != other.getRewardFreeSpace()) {
            return false;
        }
        if (Double.compare(this.getRadius(), other.getRadius()) != 0) {
            return false;
        }
        final Object this$icon = this.getIcon();
        final Object other$icon = other.getIcon();
        Label_0107: {
            if (this$icon == null) {
                if (other$icon == null) {
                    break Label_0107;
                }
            }
            else if (this$icon.equals(other$icon)) {
                break Label_0107;
            }
            return false;
        }
        final Object this$message = this.getMessage();
        final Object other$message = other.getMessage();
        Label_0144: {
            if (this$message == null) {
                if (other$message == null) {
                    break Label_0144;
                }
            }
            else if (this$message.equals(other$message)) {
                break Label_0144;
            }
            return false;
        }
        final Object this$rewardCommands = this.getRewardCommands();
        final Object other$rewardCommands = other.getRewardCommands();
        Label_0181: {
            if (this$rewardCommands == null) {
                if (other$rewardCommands == null) {
                    break Label_0181;
                }
            }
            else if (this$rewardCommands.equals(other$rewardCommands)) {
                break Label_0181;
            }
            return false;
        }
        final Object this$position = this.getPosition();
        final Object other$position = other.getPosition();
        if (this$position == null) {
            if (other$position == null) {
                return true;
            }
        }
        else if (this$position.equals(other$position)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof SittingQuestConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCount();
        result = result * 59 + this.getRewardFreeSpace();
        final long $radius = Double.doubleToLongBits(this.getRadius());
        result = result * 59 + (int)($radius >>> 32 ^ $radius);
        final Object $icon = this.getIcon();
        result = result * 59 + (($icon == null) ? 43 : $icon.hashCode());
        final Object $message = this.getMessage();
        result = result * 59 + (($message == null) ? 43 : $message.hashCode());
        final Object $rewardCommands = this.getRewardCommands();
        result = result * 59 + (($rewardCommands == null) ? 43 : $rewardCommands.hashCode());
        final Object $position = this.getPosition();
        result = result * 59 + (($position == null) ? 43 : $position.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "SittingQuestConfig(count=" + this.getCount() + ", icon=" + String.valueOf(this.getIcon()) + ", message=" + String.valueOf(this.getMessage()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", rewardFreeSpace=" + this.getRewardFreeSpace() + ", position=" + String.valueOf(this.getPosition()) + ", radius=" + this.getRadius();
    }
    
    @Generated
    public SittingQuestConfig() {
    }
    
    @Generated
    public SittingQuestConfig(final int count, final ItemConfiguration icon, final ComponentWrapper message, final List<String> rewardCommands, final int rewardFreeSpace, final Position position, final double radius) {
        this.count = count;
        this.icon = icon;
        this.message = message;
        this.rewardCommands = rewardCommands;
        this.rewardFreeSpace = rewardFreeSpace;
        this.position = position;
        this.radius = radius;
    }
    
    static {
        DF = new DecimalFormat("#.##");
    }
}
