// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu.buttons;

import lombok.Generated;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public abstract class AbstractMenuButton
{
    private ItemStack itemStack;
    
    public AbstractMenuButton(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    public abstract void onClick(final InventoryClickEvent p0);
    
    @Generated
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Generated
    public void setItemStack(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractMenuButton)) {
            return false;
        }
        final AbstractMenuButton other = (AbstractMenuButton)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$itemStack = this.getItemStack();
        final Object other$itemStack = other.getItemStack();
        if (this$itemStack == null) {
            if (other$itemStack == null) {
                return true;
            }
        }
        else if (this$itemStack.equals(other$itemStack)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractMenuButton;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $itemStack = this.getItemStack();
        result = result * 59 + (($itemStack == null) ? 43 : $itemStack.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractMenuButton(itemStack=" + String.valueOf(this.getItemStack());
    }
}
