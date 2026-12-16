// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.service;

import ru.cwcode.tkach.elementutilities.data.AnvilRecipe;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import ru.cwcode.tkach.elementutilities.config.AnvilRecipesConfig;
import ru.cwcode.tkach.minedi.annotation.Service;
import org.bukkit.event.Listener;

@Service
public class CustomAnvilRecipes implements Listener
{
    AnvilRecipesConfig anvilRecipesConfig;
    
    @EventHandler
    void onAnvilPrepare(final PrepareAnvilEvent event) {
        final AnvilInventory inventory = event.getInventory();
        final ItemStack firstItem = inventory.getFirstItem();
        final ItemStack secondItem = inventory.getSecondItem();
        if (firstItem == null || secondItem == null) {
            return;
        }
        this.anvilRecipesConfig.getRecipes().stream().filter(x -> x.getFirstItem().isSimilar(firstItem) && x.getFirstItem().getAmount() == firstItem.getAmount() && x.getSecondItem().isSimilar(secondItem) && x.getSecondItem().getAmount() == secondItem.getAmount()).findFirst().ifPresent(anvilRecipe -> {
            event.setResult(anvilRecipe.getResultItem());
            inventory.setRepairCost(anvilRecipe.getLevels());
        });
    }
}
