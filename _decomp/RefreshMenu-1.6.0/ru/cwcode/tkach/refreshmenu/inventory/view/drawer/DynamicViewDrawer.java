// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import java.util.HashMap;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.view.DynamicView;
import java.util.Map;

public class DynamicViewDrawer extends ViewDrawer
{
    Map<Character, Integer> dynamicItemIndex;
    volatile DynamicView view;
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        this.setupDynamicDrawer(context);
        super.draw(context);
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        this.setupDynamicDrawer(context);
        super.drawChars(context, characters);
    }
    
    @Override
    public void updateRequired(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        try {
            super.updateRequired(context);
            this.setupDynamicDrawer(context);
            this.buffer = context.view().getInventory().getContents().clone();
            final InventoryShape shape = context.view().getShape();
            final String joinedShape = shape.getJoinedShape();
            for (int i = 0; i < this.getDrawingSize(context); ++i) {
                final char character = joinedShape.charAt(i);
                final List<? extends Ingredient> dynamic = this.view.getDynamicIngredients(character);
                if (dynamic != null) {
                    final Integer index = this.dynamicItemIndex.getOrDefault(character, 0);
                    if (index < dynamic.size()) {
                        this.dynamicItemIndex.put(character, index + 1);
                        final Ingredient ingredient = (Ingredient)dynamic.get(index);
                        if (ingredient.shouldRefresh(context)) {
                            final ItemStack item = this.getCachedItem(context, ingredient);
                            this.setItem(context, i, item);
                        }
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
        if (this.view.getDynamicCharacters().contains(shapeChar)) {
            final Integer index = this.dynamicItemIndex.getOrDefault(shapeChar, 0);
            final List<? extends Ingredient> dynamicIngredients = this.view.getDynamicIngredients(shapeChar);
            if (index < dynamicIngredients.size()) {
                this.dynamicItemIndex.put(shapeChar, index + 1);
                return this.getCachedItem(context, (Ingredient)dynamicIngredients.get(index));
            }
        }
        return DynamicViewDrawer.AIR;
    }
    
    private void setupDynamicDrawer(final MenuContext context) {
        final View view = context.view();
        if (view instanceof final DynamicView dynamicView) {
            this.view = dynamicView;
            this.dynamicItemIndex = new HashMap<Character, Integer>();
            return;
        }
        throw new IllegalArgumentException("DynamicViewDrawer can only be used with <? extends DynamicView>");
    }
}
