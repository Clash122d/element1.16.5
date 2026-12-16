// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.example;

import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public final class ExampleSession extends InventorySessionImpl
{
    private final List<ItemStack> items;
    
    public ExampleSession() {
        this.items = new ArrayList<ItemStack>();
    }
    
    public List<ItemStack> getItems() {
        return this.items;
    }
    
    @Override
    public String toString() {
        return "ExampleSession(items=" + this.getItems() + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExampleSession)) {
            return false;
        }
        final ExampleSession other = (ExampleSession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Object this$items = this.getItems();
        final Object other$items = other.getItems();
        if (this$items == null) {
            if (other$items == null) {
                return true;
            }
        }
        else if (this$items.equals(other$items)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof ExampleSession;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $items = this.getItems();
        result = result * 59 + (($items == null) ? 43 : $items.hashCode());
        return result;
    }
}
