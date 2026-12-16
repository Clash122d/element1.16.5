// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu.buttons;

import lombok.Generated;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class CloseButton extends AbstractMenuButton
{
    public CloseButton(final ItemStack itemStack) {
        super(itemStack);
    }
    
    @Override
    public void onClick(final InventoryClickEvent event) {
        event.setCancelled(true);
        event.getWhoClicked().closeInventory();
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CloseButton)) {
            return false;
        }
        final CloseButton other = (CloseButton)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof CloseButton;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = super.hashCode();
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CloseButton()";
    }
}
