// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.config;

import lombok.Generated;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.List;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class GiftConfiguration
{
    private MenuTemplate menuTemplate;
    private ItemConfiguration noInventorySpaceIcon;
    private List<String> rewardCommands;
    private ItemConfiguration shulkerItem;
    private ComponentWrapper giftGiven;
    private ComponentWrapper giftGivenDrop;
    
    @Generated
    public MenuTemplate getMenuTemplate() {
        return this.menuTemplate;
    }
    
    @Generated
    public ItemConfiguration getNoInventorySpaceIcon() {
        return this.noInventorySpaceIcon;
    }
    
    @Generated
    public List<String> getRewardCommands() {
        return this.rewardCommands;
    }
    
    @Generated
    public ItemConfiguration getShulkerItem() {
        return this.shulkerItem;
    }
    
    @Generated
    public ComponentWrapper getGiftGiven() {
        return this.giftGiven;
    }
    
    @Generated
    public ComponentWrapper getGiftGivenDrop() {
        return this.giftGivenDrop;
    }
    
    @Generated
    public void setMenuTemplate(final MenuTemplate menuTemplate) {
        this.menuTemplate = menuTemplate;
    }
    
    @Generated
    public void setNoInventorySpaceIcon(final ItemConfiguration noInventorySpaceIcon) {
        this.noInventorySpaceIcon = noInventorySpaceIcon;
    }
    
    @Generated
    public void setRewardCommands(final List<String> rewardCommands) {
        this.rewardCommands = rewardCommands;
    }
    
    @Generated
    public void setShulkerItem(final ItemConfiguration shulkerItem) {
        this.shulkerItem = shulkerItem;
    }
    
    @Generated
    public void setGiftGiven(final ComponentWrapper giftGiven) {
        this.giftGiven = giftGiven;
    }
    
    @Generated
    public void setGiftGivenDrop(final ComponentWrapper giftGivenDrop) {
        this.giftGivenDrop = giftGivenDrop;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GiftConfiguration)) {
            return false;
        }
        final GiftConfiguration other = (GiftConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$menuTemplate = this.getMenuTemplate();
        final Object other$menuTemplate = other.getMenuTemplate();
        Label_0065: {
            if (this$menuTemplate == null) {
                if (other$menuTemplate == null) {
                    break Label_0065;
                }
            }
            else if (this$menuTemplate.equals(other$menuTemplate)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$noInventorySpaceIcon = this.getNoInventorySpaceIcon();
        final Object other$noInventorySpaceIcon = other.getNoInventorySpaceIcon();
        Label_0102: {
            if (this$noInventorySpaceIcon == null) {
                if (other$noInventorySpaceIcon == null) {
                    break Label_0102;
                }
            }
            else if (this$noInventorySpaceIcon.equals(other$noInventorySpaceIcon)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$rewardCommands = this.getRewardCommands();
        final Object other$rewardCommands = other.getRewardCommands();
        Label_0139: {
            if (this$rewardCommands == null) {
                if (other$rewardCommands == null) {
                    break Label_0139;
                }
            }
            else if (this$rewardCommands.equals(other$rewardCommands)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$shulkerItem = this.getShulkerItem();
        final Object other$shulkerItem = other.getShulkerItem();
        Label_0176: {
            if (this$shulkerItem == null) {
                if (other$shulkerItem == null) {
                    break Label_0176;
                }
            }
            else if (this$shulkerItem.equals(other$shulkerItem)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$giftGiven = this.getGiftGiven();
        final Object other$giftGiven = other.getGiftGiven();
        Label_0213: {
            if (this$giftGiven == null) {
                if (other$giftGiven == null) {
                    break Label_0213;
                }
            }
            else if (this$giftGiven.equals(other$giftGiven)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$giftGivenDrop = this.getGiftGivenDrop();
        final Object other$giftGivenDrop = other.getGiftGivenDrop();
        if (this$giftGivenDrop == null) {
            if (other$giftGivenDrop == null) {
                return true;
            }
        }
        else if (this$giftGivenDrop.equals(other$giftGivenDrop)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof GiftConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $menuTemplate = this.getMenuTemplate();
        result = result * 59 + (($menuTemplate == null) ? 43 : $menuTemplate.hashCode());
        final Object $noInventorySpaceIcon = this.getNoInventorySpaceIcon();
        result = result * 59 + (($noInventorySpaceIcon == null) ? 43 : $noInventorySpaceIcon.hashCode());
        final Object $rewardCommands = this.getRewardCommands();
        result = result * 59 + (($rewardCommands == null) ? 43 : $rewardCommands.hashCode());
        final Object $shulkerItem = this.getShulkerItem();
        result = result * 59 + (($shulkerItem == null) ? 43 : $shulkerItem.hashCode());
        final Object $giftGiven = this.getGiftGiven();
        result = result * 59 + (($giftGiven == null) ? 43 : $giftGiven.hashCode());
        final Object $giftGivenDrop = this.getGiftGivenDrop();
        result = result * 59 + (($giftGivenDrop == null) ? 43 : $giftGivenDrop.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "GiftConfiguration(menuTemplate=" + String.valueOf(this.getMenuTemplate()) + ", noInventorySpaceIcon=" + String.valueOf(this.getNoInventorySpaceIcon()) + ", rewardCommands=" + String.valueOf(this.getRewardCommands()) + ", shulkerItem=" + String.valueOf(this.getShulkerItem()) + ", giftGiven=" + String.valueOf(this.getGiftGiven()) + ", giftGivenDrop=" + String.valueOf(this.getGiftGivenDrop());
    }
    
    @Generated
    public GiftConfiguration() {
    }
    
    @Generated
    public GiftConfiguration(final MenuTemplate menuTemplate, final ItemConfiguration noInventorySpaceIcon, final List<String> rewardCommands, final ItemConfiguration shulkerItem, final ComponentWrapper giftGiven, final ComponentWrapper giftGivenDrop) {
        this.menuTemplate = menuTemplate;
        this.noInventorySpaceIcon = noInventorySpaceIcon;
        this.rewardCommands = rewardCommands;
        this.shulkerItem = shulkerItem;
        this.giftGiven = giftGiven;
        this.giftGivenDrop = giftGivenDrop;
    }
}
