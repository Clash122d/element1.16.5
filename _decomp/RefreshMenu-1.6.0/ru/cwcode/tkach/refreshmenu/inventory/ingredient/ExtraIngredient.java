// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import java.util.ArrayList;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.Extra;
import java.util.List;

public class ExtraIngredient extends IngredientImpl
{
    List<Extra> extras;
    
    public ExtraIngredient() {
        this.extras = new ArrayList<Extra>();
    }
    
    public ExtraIngredient(final String name, final List<String> description, final int amount, final Material type, final int customModelData, final List<Extra> extras) {
        super(name, description, amount, type, customModelData);
        this.extras = new ArrayList<Extra>();
        this.extras = extras;
    }
    
    @Override
    public void onClick(final MenuContext context, final InventoryClickEvent event) {
        this.extras.stream().filter(x -> x.isHandlingOnClick(this, context, event)).findFirst().ifPresentOrElse(x -> x.onClick(this, context, event), () -> super.onClick(context, event));
    }
    
    @Override
    public boolean shouldRefresh(final MenuContext context) {
        return this.extras.stream().filter(x -> x.isHandlingShouldRefresh(this, context)).findFirst().map(x -> x.shouldRefresh(this, context)).orElseGet(() -> super.shouldRefresh(context));
    }
    
    @Override
    public ItemStack getItem(final MenuContext context) {
        return this.extras.stream().filter(x -> x.isHandlingGetItem(this, context)).findFirst().map(x -> x.getItem(this, context)).orElseGet(() -> super.getItem(context));
    }
}
