// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import org.bukkit.inventory.GrindstoneInventory;
import com.destroystokyo.paper.event.inventory.PrepareResultEvent;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class GrindstoneListener implements Listener
{
    private CustomEnchantmentService customEnchantmentService;
    
    @EventHandler(priority = EventPriority.HIGHEST)
    void onGrindstonePrepare(final PrepareResultEvent event) {
        final Inventory inventory = event.getInventory();
        if (!(inventory instanceof GrindstoneInventory)) {
            return;
        }
        final GrindstoneInventory grindstone = (GrindstoneInventory)inventory;
        final ItemStack upper = grindstone.getUpperItem();
        final ItemStack lower = grindstone.getLowerItem();
        ItemStack result = (event.getResult() == null) ? upper : event.getResult();
        if (result == null || result.getType().isEmpty()) {
            return;
        }
        if (lower != null && !lower.getType().isEmpty()) {
            return;
        }
        result = result.clone();
        for (final LeveledEnchantment customEnchantment : this.customEnchantmentService.getCustomEnchantments(result)) {
            this.customEnchantmentService.addCustomEnchantment(result, customEnchantment.withLevel(-1), true);
            event.setResult(result);
        }
    }
}
