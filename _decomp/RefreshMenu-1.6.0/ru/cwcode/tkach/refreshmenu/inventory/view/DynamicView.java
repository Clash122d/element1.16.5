// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Optional;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.DynamicViewDrawer;
import java.util.Set;
import java.util.HashMap;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.List;
import java.util.Map;
import ru.cwcode.tkach.refreshmenu.refresh.Refreshable;

public class DynamicView extends View implements Refreshable
{
    Map<Character, List<? extends Ingredient>> dynamicIngredients;
    Player viewer;
    
    public DynamicView() {
        this.dynamicIngredients = new HashMap<Character, List<? extends Ingredient>>();
    }
    
    @Override
    public void open(final Player player) {
        super.open(this.viewer = player);
    }
    
    public List<? extends Ingredient> getDynamicIngredients(final char character) {
        return this.dynamicIngredients.get(character);
    }
    
    public Set<Character> getDynamicCharacters() {
        return this.dynamicIngredients.keySet();
    }
    
    public void setDynamic(final char character, final List<? extends Ingredient> ingredients) {
        this.dynamicIngredients.put(character, ingredients);
    }
    
    @Override
    public DynamicViewDrawer getDrawer() {
        return (DynamicViewDrawer)this.drawer;
    }
    
    @Override
    protected void initializeDrawer() {
        this.drawer = new DynamicViewDrawer();
    }
    
    public Optional<Ingredient> getDynamic(final int slot) {
        final String joinedShape = this.shape.getJoinedShape();
        final char countedChar = joinedShape.charAt(slot);
        if (!this.dynamicIngredients.containsKey(countedChar)) {
            return Optional.empty();
        }
        int index = -1;
        for (int i = 0; i <= slot; ++i) {
            if (joinedShape.charAt(i) == countedChar) {
                ++index;
            }
        }
        if (index == -1) {
            return Optional.empty();
        }
        final List<? extends Ingredient> ingredients = this.getDynamicIngredients(countedChar);
        if (ingredients.size() <= index) {
            return Optional.empty();
        }
        return Optional.ofNullable((Ingredient)ingredients.get(index));
    }
    
    @Override
    public void refresh() {
        if (this.getInventory().getViewers().isEmpty()) {
            return;
        }
        this.updateRequired(this.viewer);
    }
    
    @Override
    protected boolean handleIngredientClickAction(final InventoryClickEvent event, final char character) {
        final boolean isHandled = super.handleIngredientClickAction(event, character);
        if (isHandled) {
            return true;
        }
        int slot = event.getSlot();
        if (event.getView().getInventory(event.getRawSlot()) != this.getInventory()) {
            slot = this.getInventory().getSize() + ((slot < 9) ? (slot + 27) : (slot - 9));
        }
        final List<? extends Ingredient> dynamic = this.dynamicIngredients.get(character);
        final Ingredient clickedIngredient = (dynamic != null) ? this.getDynamic(slot).orElse(null) : this.shape.getIngredientMap().get(character);
        if (clickedIngredient == null) {
            return false;
        }
        this.execute((Player)event.getWhoClicked(), () -> {
            final MenuContext context = new MenuContext(this, (Player)event.getWhoClicked());
            clickedIngredient.onClick(context, event);
            event.getView().setItem(event.getSlot(), clickedIngredient.getItem(context));
            return;
        });
        return true;
    }
    
    public Player getViewer() {
        return this.viewer;
    }
}
