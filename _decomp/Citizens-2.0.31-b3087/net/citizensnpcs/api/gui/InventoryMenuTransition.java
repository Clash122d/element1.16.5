// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

public class InventoryMenuTransition
{
    private final InventoryMenuSlot slot;
    private final Class<? extends InventoryMenuPage> transition;
    
    public InventoryMenuTransition(final InventoryMenuSlot slot, final Class<? extends InventoryMenuPage> transition) {
        this.slot = slot;
        this.transition = transition;
    }
    
    Class<? extends InventoryMenuPage> accept(final InventoryMenuSlot accept) {
        return accept.equals(this.slot) ? this.transition : null;
    }
    
    public InventoryMenuSlot getSlot() {
        return this.slot;
    }
}
