// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu.buttons;

import lombok.Generated;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class BackGroundButton extends AbstractMenuButton
{
    public BackGroundButton(final ItemStack itemStack) {
        super(itemStack);
    }
    
    @Override
    public void onClick(final InventoryClickEvent event) {
        event.setCancelled(true);
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BackGroundButton)) {
            return false;
        }
        final BackGroundButton other = (BackGroundButton)o;
        return other.canEqual(this) && super.equals(o);
    }
    
    @Generated
    @Override
    protected boolean canEqual(final Object other) {
        return other instanceof BackGroundButton;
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
        return "BackGroundButton()";
    }
}
