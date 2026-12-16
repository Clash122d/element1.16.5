// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.config;

import lombok.Generated;
import java.util.Collection;
import ru.elementcraft.shopgiver.Main;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.shopgiver.UniqueItemType;
import ru.elementcraft.shopgiver.ScrollItemType;
import java.util.ArrayList;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.Map;
import java.util.Set;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class ShulkersConfiguration
{
    private List<ItemConfiguration> items;
    private List<String> elementShopGiverItems;
    private List<EntityType> mobEggs;
    
    @Generated
    public ShulkersConfiguration() {
        this.items = List.of(new ItemConfiguration(Material.DIAMOND, 1, (ComponentWrapper)null, (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()), new ItemConfiguration(Material.EMERALD, 1, (ComponentWrapper)null, (List)List.of(), (Set)Set.of(ItemFlag.values()), (Map)Map.of(), (String)null, (Short)0, (Map)Map.of()));
        (this.elementShopGiverItems = new ArrayList<String>()).add("spawner_pickaxe");
        this.elementShopGiverItems.add("element_dummy");
        this.elementShopGiverItems.add("potion_stacker:1");
        this.elementShopGiverItems.add("exp_bottle:1");
        for (final ScrollItemType scrollItemType : ScrollItemType.values()) {
            this.elementShopGiverItems.add(scrollItemType.name());
        }
        for (final UniqueItemType uniqueItemType : UniqueItemType.values()) {
            this.elementShopGiverItems.add(uniqueItemType.name());
        }
        this.elementShopGiverItems.addAll(((Configuration)Main.api.getConfigurationProvider().get()).getTotems().getTotems().keySet());
        this.mobEggs = List.of(EntityType.VINDICATOR, EntityType.CREEPER);
    }
    
    @Generated
    public List<ItemConfiguration> getItems() {
        return this.items;
    }
    
    @Generated
    public List<String> getElementShopGiverItems() {
        return this.elementShopGiverItems;
    }
    
    @Generated
    public List<EntityType> getMobEggs() {
        return this.mobEggs;
    }
    
    @Generated
    public void setItems(final List<ItemConfiguration> items) {
        this.items = items;
    }
    
    @Generated
    public void setElementShopGiverItems(final List<String> elementShopGiverItems) {
        this.elementShopGiverItems = elementShopGiverItems;
    }
    
    @Generated
    public void setMobEggs(final List<EntityType> mobEggs) {
        this.mobEggs = mobEggs;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ShulkersConfiguration)) {
            return false;
        }
        final ShulkersConfiguration other = (ShulkersConfiguration)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$items = this.getItems();
        final Object other$items = other.getItems();
        Label_0065: {
            if (this$items == null) {
                if (other$items == null) {
                    break Label_0065;
                }
            }
            else if (this$items.equals(other$items)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$elementShopGiverItems = this.getElementShopGiverItems();
        final Object other$elementShopGiverItems = other.getElementShopGiverItems();
        Label_0102: {
            if (this$elementShopGiverItems == null) {
                if (other$elementShopGiverItems == null) {
                    break Label_0102;
                }
            }
            else if (this$elementShopGiverItems.equals(other$elementShopGiverItems)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$mobEggs = this.getMobEggs();
        final Object other$mobEggs = other.getMobEggs();
        if (this$mobEggs == null) {
            if (other$mobEggs == null) {
                return true;
            }
        }
        else if (this$mobEggs.equals(other$mobEggs)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ShulkersConfiguration;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $items = this.getItems();
        result = result * 59 + (($items == null) ? 43 : $items.hashCode());
        final Object $elementShopGiverItems = this.getElementShopGiverItems();
        result = result * 59 + (($elementShopGiverItems == null) ? 43 : $elementShopGiverItems.hashCode());
        final Object $mobEggs = this.getMobEggs();
        result = result * 59 + (($mobEggs == null) ? 43 : $mobEggs.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ShulkersConfiguration(items=" + String.valueOf(this.getItems()) + ", elementShopGiverItems=" + String.valueOf(this.getElementShopGiverItems()) + ", mobEggs=" + String.valueOf(this.getMobEggs());
    }
}
