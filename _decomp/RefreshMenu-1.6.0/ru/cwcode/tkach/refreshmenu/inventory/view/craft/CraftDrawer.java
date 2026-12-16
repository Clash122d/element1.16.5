// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.craft;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;

public class CraftDrawer extends ViewDrawer
{
    volatile CraftView view;
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        this.view = (CraftView)context.view();
        super.draw(context);
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        this.view = (CraftView)context.view();
        super.drawChars(context, characters);
    }
    
    @Override
    public void updateRequired(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        try {
            super.updateRequired(context);
            this.view = (CraftView)context.view();
            this.buffer = context.view().getInventory().getContents().clone();
            this.view.getCurrentPage().getIngredients().forEach((slot, ingredient) -> {
                if (ingredient.shouldRefresh(context)) {
                    final ItemStack item = this.getCachedItem(context, ingredient);
                    if (item != null) {
                        this.setItem(context, slot, item);
                    }
                }
                return;
            });
            this.drawBuffer(context);
        }
        finally {
            this.buffer = null;
        }
    }
    
    @Override
    protected ItemStack findItem(final MenuContext context, final int slot, final char shapeChar) {
        final ItemStack simpleIngredient = super.findItem(context, slot, shapeChar);
        if (simpleIngredient != null && !simpleIngredient.getType().isAir()) {
            return simpleIngredient;
        }
        final Ingredient ingredient = this.view.getCurrentPage().getIngredients().get(slot);
        if (ingredient != null) {
            return this.getCachedItem(context, ingredient);
        }
        return CraftDrawer.AIR;
    }
}
