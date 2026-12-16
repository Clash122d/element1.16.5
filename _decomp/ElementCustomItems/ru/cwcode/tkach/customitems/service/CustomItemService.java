// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.service;

import dev.lone.itemsadder.api.CustomBlock;
import org.bukkit.block.Block;
import dev.lone.itemsadder.api.CustomStack;
import ru.cwcode.tkach.customitems.data.items.CustomItem;
import java.util.Optional;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.customitems.config.CustomItemRepository;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CustomItemService
{
    CustomItemRepository customItemRepository;
    
    public Optional<CustomItem> findCustomItem(final ItemStack itemStack) {
        if (itemStack == null) {
            return Optional.empty();
        }
        final CustomStack customStack = CustomStack.byItemStack(itemStack);
        if (customStack == null) {
            return Optional.empty();
        }
        return this.customItemRepository.get((Object)customStack.getNamespacedID());
    }
    
    public Optional<CustomItem> findCustomBlock(final Block block) {
        final CustomBlock customBlock = CustomBlock.byAlreadyPlaced(block);
        if (customBlock == null) {
            return Optional.empty();
        }
        return this.customItemRepository.get((Object)customBlock.getNamespacedID());
    }
}
