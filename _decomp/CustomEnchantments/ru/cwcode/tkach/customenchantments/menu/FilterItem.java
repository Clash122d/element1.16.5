// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.menu;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholder;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import ru.cwcode.tkach.customenchantments.config.FilterMenuConfig;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class FilterItem implements Ingredient
{
    private static FilterMenuConfig filterMenuConfig;
    final Material material;
    
    public ItemStack getItem(final MenuContext context) {
        final ItemStack item = FilterItem.filterMenuConfig.getFilterItem().getItem(Placeholder.add("name", (Component)Component.translatable(this.material.getTranslationKey())));
        item.setType(this.material);
        return item;
    }
    
    @Generated
    public FilterItem(final Material material) {
        this.material = material;
    }
}
