// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementquests.config.quests;

import lombok.Generated;
import org.bukkit.block.Block;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.Location;
import me.lucko.helper.serialize.Region;
import me.lucko.helper.serialize.Position;
import org.bukkit.entity.LivingEntity;
import dev.geco.gsit.api.GSitAPI;
import org.bukkit.entity.Player;
import ru.elementcraft.elementquests.QuestProgress;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.text.DecimalFormat;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class WaterSittingQuestConfig implements QuestConfig
{
    private static final DecimalFormat DF;
    private int count;
    private ItemConfiguration icon;
    private ComponentWrapper message;
    private List<String> rewardCommands;
    private int rewardFreeSpace;
    private double waterDistance;
    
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
        return WaterSittingQuestConfig.DF.format(this.getProgress(questProgress, player) / 60.0);
    }
    
    @Override
    public String getDisplayCount() {
        return WaterSittingQuestConfig.DF.format(this.getCount() / 60.0);
    }
    
    public void increment(final QuestProgress questProgress, final Player player) {
        if (!GSitAPI.isEntitySitting((LivingEntity)player)) {
            return;
        }
        final Location location = player.getLocation();
        final Region region = Region.of(Position.of(location.getX() + this.waterDistance, location.getY() + this.waterDistance, location.getZ() + this.waterDistance, location.getWorld()), Position.of(location.getX() - this.waterDistance, location.getY() - this.waterDistance, location.getZ() - this.waterDistance, location.getWorld()));
        if (!this.findWater(location.getWorld(), region)) {
            return;
        }
        questProgress.setProgress(questProgress.getProgress() + 1);
    }
    
    private boolean findWater(final World world, final Region region) {
        final Position min = region.getMin();
        final Position max = region.getMax();
        for (int x = min.floor().getX(); x <= max.floor().getX(); ++x) {
            for (int y = min.floor().getY(); y <= max.floor().getY(); ++y) {
                for (int z = min.floor().getZ(); z <= max.floor().getZ(); ++z) {
                    final Block block = world.getBlockAt(x, y, z);
                    if (block.getType() == Material.WATER) {
                        return true;
                    }
                }
            }
        }
        return false;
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
    public double getWaterDistance() {
        return this.waterDistance;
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
    public void setWaterDistance(final double waterDistance) {
        this.waterDistance = waterDistance;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof WaterSittingQuestConfig)) {
            return false;
        }
        final WaterSittingQuestConfig other = (WaterSittingQuestConfig)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getCount() != other.getCount()) {
            return false;
        }
        if (this.getRewardFreeSpace() != other.getRewardFreeSpace()) {
            return false;
        }
        if (Double.compare(this.getWaterDistance(), other.getWaterDistance()) != 0) {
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
        if (this$rewardCommands == null) {
            if (other$rewardCommands == null) {
                return true;
            }
        }
        else if (this$rewardCommands.equals(other$rewardCommands)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof WaterSittingQuestConfig;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getCount();
        result = result * 59 + this.getRewardFreeSpace();
        final long $waterDistance = Double.doubleToLongBits(this.getWaterDistance());
        result = result * 59 + (int)($waterDistance >>> 32 ^ $waterDistance);
        final Object $icon = this.getIcon();
        result = result * 59 + (($icon == null) ? 43 : $icon.hashCode());
        final Object $message = this.getMessage();
        result = result * 59 + (($message == null) ? 43 : $message.hashCode());
        final Object $rewardCommands = this.getRewardCommands();
        result = result * 59 + (($rewardCommands == null) ? 43 : $rewardCommands.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "WaterSittingQuestConfig(count=" + this.getCount() + ", icon=" + String.valueOf(this.getIcon()) + ", message=" + String.valueOf(this.getMessage()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", rewardFreeSpace=" + this.getRewardFreeSpace() + ", waterDistance=" + this.getWaterDistance();
    }
    
    @Generated
    public WaterSittingQuestConfig() {
    }
    
    @Generated
    public WaterSittingQuestConfig(final int count, final ItemConfiguration icon, final ComponentWrapper message, final List<String> rewardCommands, final int rewardFreeSpace, final double waterDistance) {
        this.count = count;
        this.icon = icon;
        this.message = message;
        this.rewardCommands = rewardCommands;
        this.rewardFreeSpace = rewardFreeSpace;
        this.waterDistance = waterDistance;
    }
    
    static {
        DF = new DecimalFormat("#.##");
    }
}
