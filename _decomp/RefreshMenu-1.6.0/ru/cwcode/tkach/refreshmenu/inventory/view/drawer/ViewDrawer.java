// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.drawer;

import org.bukkit.Material;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;
import java.util.Map;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.List;
import java.util.Collection;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.inventory.ItemStack;

public class ViewDrawer extends AbstractDrawer
{
    public static ItemStack AIR;
    public volatile ItemStack[] buffer;
    
    public ViewDrawer() {
        this.buffer = null;
    }
    
    @Override
    public void draw(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        try {
            this.buffer = context.view().getInventory().getContents().clone();
            final InventoryShape shape = context.view().getShape();
            final String joinedShape = shape.getJoinedShape();
            for (int i = 0; i < Math.min(joinedShape.length(), this.getDrawingSize(context)); ++i) {
                final char currShapeChar = joinedShape.charAt(i);
                final ItemStack item = this.findItem(context, i, currShapeChar);
                this.setItem(context, i, item);
            }
            this.drawBuffer(context);
        }
        finally {
            this.buffer = null;
        }
    }
    
    @Override
    public void drawChars(final MenuContext context, final Collection<Character> characters) {
        if (this.buffer != null) {
            return;
        }
        if (characters.isEmpty()) {
            return;
        }
        try {
            this.buffer = context.view().getInventory().getContents().clone();
            final InventoryShape shape = context.view().getShape();
            final String joinedShape = shape.getJoinedShape();
            for (int i = 0; i < this.getDrawingSize(context); ++i) {
                final char currShapeChar = joinedShape.charAt(i);
                if (characters.contains(currShapeChar)) {
                    final ItemStack item = this.findItem(context, i, currShapeChar);
                    this.setItem(context, i, item);
                }
            }
            this.drawBuffer(context);
        }
        finally {
            this.buffer = null;
        }
    }
    
    @Override
    public void updateRequired(final MenuContext context) {
        if (this.buffer != null) {
            return;
        }
        this.drawChars(context, getRequiredUpdateCharacters(context));
    }
    
    @NotNull
    protected static List<Character> getRequiredUpdateCharacters(final MenuContext context) {
        final InventoryShape shape = context.view().getShape();
        return shape.getIngredientMap().entrySet().stream().filter(x -> x.getValue().shouldRefresh(context)).map((Function<? super Object, ? extends Character>)Map.Entry::getKey).toList();
    }
    
    protected void drawBuffer(final MenuContext context) {
        context.view().getInventory().setContents(this.buffer);
        this.buffer = null;
    }
    
    protected int getDrawingSize(final MenuContext context) {
        return NumbersUtils.notGreater(context.view().getShape().getJoinedShape().length(), context.view().getInventory().getSize());
    }
    
    protected void setItem(final MenuContext context, final int slot, @Nullable final ItemStack item) {
        this.buffer[slot] = ((item == null) ? ViewDrawer.AIR : item);
    }
    
    protected ItemStack findItem(final MenuContext context, final int slot, final char currShapeChar) {
        final HashMap<Character, Ingredient> ingredientMap = context.view().getShape().getIngredientMap();
        if (ingredientMap.containsKey(currShapeChar)) {
            return this.getCachedItem(context, ingredientMap.get(currShapeChar));
        }
        return null;
    }
    
    static {
        ViewDrawer.AIR = new ItemStack(Material.AIR);
    }
}
