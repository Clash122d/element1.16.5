// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdailyrewards.config;

import lombok.Generated;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import org.bukkit.Material;
import ru.elementcraft.commons.java.JavaItemConfigurationBuilder;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import java.util.Map;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class MenuConfiguration
{
    private ComponentWrapper mainPageTitle;
    private ItemConfiguration infoIcon;
    private ComponentWrapper nextRewardTime;
    private ComponentWrapper readyForReward;
    private ComponentWrapper firstDayReadyForReward;
    private Map<Integer, RewardConfiguration> rewards;
    
    @Generated
    public MenuConfiguration() {
        this.mainPageTitle = new ComponentWrapper((Component)Component.text("Daily rewards", (TextColor)NamedTextColor.GREEN));
        this.infoIcon = new JavaItemConfigurationBuilder().setMaterial(Material.PAPER).setDisplayName("Info").setLore((List)List.of("%time%")).build();
        this.nextRewardTime = new ComponentWrapper((Component)Component.text("Next reward in %time%", (TextColor)NamedTextColor.GREEN));
        this.readyForReward = new ComponentWrapper((Component)Component.text("Ready for reward. You have time %time% until the day streak will reset.", (TextColor)NamedTextColor.GREEN));
        this.firstDayReadyForReward = new ComponentWrapper((Component)Component.text("Ready for reward.", (TextColor)NamedTextColor.GREEN));
        this.rewards = new LinkedHashMap<Integer, RewardConfiguration>();
        for (int i = 1; i <= 7; ++i) {
            final Map<Integer, List<String>> commands = new LinkedHashMap<Integer, List<String>>();
            for (int j = 1; j <= 2; ++j) {
                commands.put(j, List.of("bc %player% reward " + j + " for day " + i));
            }
            this.rewards.put(i, new RewardConfiguration(new JavaItemConfigurationBuilder().setMaterial(Material.BLACK_BANNER).setDisplayName("Day " + i).setLore((List)List.of("You should wait day " + i)).build(), new JavaItemConfigurationBuilder().setMaterial(Material.DIAMOND).setDisplayName("Day " + i).setLore((List)Arrays.asList("%time%", "Click to collect a reward")).build(), new JavaItemConfigurationBuilder().setMaterial(Material.DEAD_BUSH).setDisplayName("Day " + i).setLore((List)List.of("This reward already was taken")).build(), commands));
        }
    }
    
    @Generated
    public ComponentWrapper getMainPageTitle() {
        return this.mainPageTitle;
    }
    
    @Generated
    public ItemConfiguration getInfoIcon() {
        return this.infoIcon;
    }
    
    @Generated
    public ComponentWrapper getNextRewardTime() {
        return this.nextRewardTime;
    }
    
    @Generated
    public ComponentWrapper getReadyForReward() {
        return this.readyForReward;
    }
    
    @Generated
    public ComponentWrapper getFirstDayReadyForReward() {
        return this.firstDayReadyForReward;
    }
    
    @Generated
    public Map<Integer, RewardConfiguration> getRewards() {
        return this.rewards;
    }
    
    @Generated
    public void setMainPageTitle(final ComponentWrapper mainPageTitle) {
        this.mainPageTitle = mainPageTitle;
    }
    
    @Generated
    public void setInfoIcon(final ItemConfiguration infoIcon) {
        this.infoIcon = infoIcon;
    }
    
    @Generated
    public void setNextRewardTime(final ComponentWrapper nextRewardTime) {
        this.nextRewardTime = nextRewardTime;
    }
    
    @Generated
    public void setReadyForReward(final ComponentWrapper readyForReward) {
        this.readyForReward = readyForReward;
    }
    
    @Generated
    public void setFirstDayReadyForReward(final ComponentWrapper firstDayReadyForReward) {
        this.firstDayReadyForReward = firstDayReadyForReward;
    }
    
    @Generated
    public void setRewards(final Map<Integer, RewardConfiguration> rewards) {
        this.rewards = rewards;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MenuConfiguration)) {
            return false;
        }
        final MenuConfiguration other = (MenuConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$mainPageTitle = this.getMainPageTitle();
        final Object other$mainPageTitle = other.getMainPageTitle();
        Label_0065: {
            if (this$mainPageTitle == null) {
                if (other$mainPageTitle == null) {
                    break Label_0065;
                }
            }
            else if (this$mainPageTitle.equals(other$mainPageTitle)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$infoIcon = this.getInfoIcon();
        final Object other$infoIcon = other.getInfoIcon();
        Label_0102: {
            if (this$infoIcon == null) {
                if (other$infoIcon == null) {
                    break Label_0102;
                }
            }
            else if (this$infoIcon.equals(other$infoIcon)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$nextRewardTime = this.getNextRewardTime();
        final Object other$nextRewardTime = other.getNextRewardTime();
        Label_0139: {
            if (this$nextRewardTime == null) {
                if (other$nextRewardTime == null) {
                    break Label_0139;
                }
            }
            else if (this$nextRewardTime.equals(other$nextRewardTime)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$readyForReward = this.getReadyForReward();
        final Object other$readyForReward = other.getReadyForReward();
        Label_0176: {
            if (this$readyForReward == null) {
                if (other$readyForReward == null) {
                    break Label_0176;
                }
            }
            else if (this$readyForReward.equals(other$readyForReward)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$firstDayReadyForReward = this.getFirstDayReadyForReward();
        final Object other$firstDayReadyForReward = other.getFirstDayReadyForReward();
        Label_0213: {
            if (this$firstDayReadyForReward == null) {
                if (other$firstDayReadyForReward == null) {
                    break Label_0213;
                }
            }
            else if (this$firstDayReadyForReward.equals(other$firstDayReadyForReward)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$rewards = this.getRewards();
        final Object other$rewards = other.getRewards();
        if (this$rewards == null) {
            if (other$rewards == null) {
                return true;
            }
        }
        else if (this$rewards.equals(other$rewards)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MenuConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $mainPageTitle = this.getMainPageTitle();
        result = result * 59 + (($mainPageTitle == null) ? 43 : $mainPageTitle.hashCode());
        final Object $infoIcon = this.getInfoIcon();
        result = result * 59 + (($infoIcon == null) ? 43 : $infoIcon.hashCode());
        final Object $nextRewardTime = this.getNextRewardTime();
        result = result * 59 + (($nextRewardTime == null) ? 43 : $nextRewardTime.hashCode());
        final Object $readyForReward = this.getReadyForReward();
        result = result * 59 + (($readyForReward == null) ? 43 : $readyForReward.hashCode());
        final Object $firstDayReadyForReward = this.getFirstDayReadyForReward();
        result = result * 59 + (($firstDayReadyForReward == null) ? 43 : $firstDayReadyForReward.hashCode());
        final Object $rewards = this.getRewards();
        result = result * 59 + (($rewards == null) ? 43 : $rewards.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "MenuConfiguration(mainPageTitle=" + String.valueOf(this.getMainPageTitle()) + ", infoIcon=" + String.valueOf(this.getInfoIcon()) + ", nextRewardTime=" + String.valueOf(this.getNextRewardTime()) + ", readyForReward=" + String.valueOf(this.getReadyForReward()) + ", firstDayReadyForReward=" + String.valueOf(this.getFirstDayReadyForReward()) + ", rewards=" + String.valueOf(this.getRewards());
    }
}
