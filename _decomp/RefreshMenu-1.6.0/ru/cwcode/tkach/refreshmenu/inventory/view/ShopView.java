// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import org.jetbrains.annotations.NotNull;
import java.util.Optional;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public abstract class ShopView<T extends Ingredient> extends PagedView<T>
{
    protected T comboItem;
    protected int combo;
    
    public ShopView() {
        this.comboItem = null;
        this.combo = 0;
        this.getBehavior().bind(this.getDynamicChar(), ClickType.LEFT, this::operateOne);
        this.getBehavior().bind(this.getDynamicChar(), ClickType.RIGHT, this::operateMultiple);
        this.getBehavior().bind(this.getDynamicChar(), ClickType.SHIFT_RIGHT, this::operateAll);
    }
    
    protected abstract boolean makeOperation(final Player p0, final T p1, final boolean p2);
    
    protected abstract boolean preValidateOperation(final Player p0, final T p1);
    
    protected abstract void operationFeedback(final Player p0, final T p1, final int p2);
    
    private boolean preValidateOperation(final InventoryClickEvent event) {
        final T item = this.getClickedIngredient(event).orElse(null);
        return item != null && this.preValidateOperation((Player)event.getWhoClicked(), item);
    }
    
    private void operateOne(final InventoryClickEvent event) {
        this.combo = 0;
        this.comboItem = null;
        final T item = this.getClickedIngredient(event).orElse(null);
        if (item == null) {
            return;
        }
        if (this.makeOperation((Player)event.getWhoClicked(), item, false)) {
            this.sendFeedback(event, 1);
        }
    }
    
    private void operateMultiple(final InventoryClickEvent event) {
        if (!this.preValidateOperation(event)) {
            return;
        }
        final T item = this.getClickedIngredient(event).orElse(null);
        if (item == null) {
            return;
        }
        if (this.comboItem == item) {
            ++this.combo;
        }
        else {
            this.comboItem = item;
            this.combo = 0;
        }
        int operations = (int)Math.pow(2.0, this.combo + 1);
        int successOperation = 0;
        while (operations-- > 0 && this.makeOperation((Player)event.getWhoClicked(), item, true)) {
            ++successOperation;
        }
        this.sendFeedback(event, successOperation);
    }
    
    private void operateAll(final InventoryClickEvent event) {
        if (!this.preValidateOperation(event)) {
            return;
        }
        this.combo = 0;
        int successOperation = 0;
        final T item = this.getClickedIngredient(event).orElse(null);
        if (item == null) {
            return;
        }
        while (this.makeOperation((Player)event.getWhoClicked(), item, true)) {
            ++successOperation;
        }
        this.sendFeedback(event, successOperation);
    }
    
    private void sendFeedback(final InventoryClickEvent event, final int successOperation) {
        final T item = this.getClickedIngredient(event).orElse(null);
        if (item == null) {
            return;
        }
        this.operationFeedback((Player)event.getWhoClicked(), item, successOperation);
    }
    
    @NotNull
    private Optional<T> getClickedIngredient(final InventoryClickEvent event) {
        return this.getDynamic(event.getSlot());
    }
}
