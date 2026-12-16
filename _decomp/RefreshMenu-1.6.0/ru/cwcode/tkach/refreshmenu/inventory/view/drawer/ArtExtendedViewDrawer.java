// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.HashMap;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.view.ArtExtendedView;

public class ArtExtendedViewDrawer extends ExtendedViewDrawer
{
    volatile ArtExtendedView<? extends Ingredient, ? extends ArtIngredient> view;
    volatile HashMap<Character, Integer> artDraws;
    
    public ArtExtendedViewDrawer() {
        this.artDraws = new HashMap<Character, Integer>();
    }
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        final View view = context.view();
        if (view instanceof ArtExtendedView) {
            final ArtExtendedView<? extends Ingredient, ? extends ArtIngredient> artExtendedView = (ArtExtendedView<? extends Ingredient, ? extends ArtIngredient>)view;
            this.view = artExtendedView;
            super.draw(context);
            return;
        }
        throw new IllegalArgumentException("ArtExtendedViewDrawer can only be used with <? extends ArtExtendedView>");
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        final View view = context.view();
        if (view instanceof ArtExtendedView) {
            final ArtExtendedView<? extends Ingredient, ? extends ArtIngredient> artExtendedView = (ArtExtendedView<? extends Ingredient, ? extends ArtIngredient>)view;
            this.view = artExtendedView;
            super.drawChars(context, characters);
            return;
        }
        throw new IllegalArgumentException("ArtExtendedViewDrawer can only be used with <? extends ArtExtendedView>");
    }
    
    @Override
    protected ItemStack findItem(final MenuContext context, final int slot, final char shapeChar) {
        final ItemStack item = super.findItem(context, slot, shapeChar);
        if (item != null && !item.getType().isAir()) {
            return item;
        }
        final ArtIngredient art = (ArtIngredient)this.view.getArts().get(shapeChar);
        if (art == null) {
            return null;
        }
        final int draws = this.artDraws.getOrDefault(shapeChar, 0);
        if (art.getMaxDraws() > -1 && draws >= art.getMaxDraws()) {
            return null;
        }
        this.artDraws.put(shapeChar, draws + 1);
        return this.getCachedItem(context, (Ingredient)this.view.getArts().get(shapeChar));
    }
}
