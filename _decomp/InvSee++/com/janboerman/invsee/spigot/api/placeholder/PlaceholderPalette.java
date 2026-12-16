// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.placeholder;

import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import org.bukkit.inventory.ItemStack;

public interface PlaceholderPalette
{
    default PlaceholderPalette empty() {
        return EmptyPalette.INSTANCE;
    }
    
    ItemStack inaccessible();
    
    ItemStack armourHelmet();
    
    ItemStack armourChestplate();
    
    ItemStack armourLeggings();
    
    ItemStack armourBoots();
    
    ItemStack offHand();
    
    ItemStack cursor();
    
    ItemStack crafting();
    
    ItemStack anvil();
    
    ItemStack merchant();
    
    ItemStack cartography();
    
    ItemStack enchantingItem();
    
    ItemStack enchantingFuel();
    
    ItemStack grindstone();
    
    ItemStack loom();
    
    ItemStack smithingBase();
    
    ItemStack smithingTemplate();
    
    ItemStack smithingAddition();
    
    ItemStack stonecutter();
    
    ItemStack generic();
    
    ItemStack getPersonalSlotPlaceholder(final PlayerInventorySlot slot, final PlaceholderGroup placeholderGroup);
}
