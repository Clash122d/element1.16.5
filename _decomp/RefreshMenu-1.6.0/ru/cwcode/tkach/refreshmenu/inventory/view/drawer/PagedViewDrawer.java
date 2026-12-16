// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class PagedViewDrawer extends ViewDrawer
{
    volatile int dynamicItemIndex;
    volatile PagedView<? extends Ingredient> view;
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        this.setupPagedDrawer(context);
        super.draw(context);
    }
    
    private void setupPagedDrawer(final MenuContext context) {
        final View view = context.view();
        if (view instanceof PagedView) {
            final PagedView<? extends Ingredient> pagedView = (PagedView<? extends Ingredient>)view;
            this.view = pagedView;
            final int pageSize = pagedView.getShape().howMany(this.view.getDynamicChar());
            this.dynamicItemIndex = this.view.getPage() * pageSize;
            return;
        }
        throw new IllegalArgumentException("PagedViewDrawer can only be used with <? extends PagedView>");
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        this.setupPagedDrawer(context);
        super.drawChars(context, characters);
    }
    
    @Override
    public void updateRequired(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        try {
            super.updateRequired(context);
            this.setupPagedDrawer(context);
            this.buffer = context.view().getInventory().getContents().clone();
            final InventoryShape shape = context.view().getShape();
            final String joinedShape = shape.getJoinedShape();
            for (int i = 0; i < this.getDrawingSize(context) && this.dynamicItemIndex < this.view.getDynamic().size(); ++i) {
                if (joinedShape.charAt(i) == this.view.getDynamicChar()) {
                    final Ingredient ingredient = (Ingredient)this.view.getDynamic().get(this.dynamicItemIndex++);
                    if (ingredient.shouldRefresh(context)) {
                        final ItemStack item = this.getCachedItem(context, ingredient);
                        this.setItem(context, i, item);
                    }
                }
            }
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
        if (this.view.getDynamicChar() == shapeChar && this.dynamicItemIndex < this.view.getDynamic().size()) {
            return this.getCachedItem(context, (Ingredient)this.view.getDynamic().get(this.dynamicItemIndex++));
        }
        return PagedViewDrawer.AIR;
    }
}
