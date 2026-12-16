// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import java.util.List;

public class InventoryMenuPattern
{
    private final MenuPattern info;
    private final List<InventoryMenuSlot> slots;
    private final List<InventoryMenuTransition> transitions;
    
    public InventoryMenuPattern(final MenuPattern info, final List<InventoryMenuSlot> slots, final List<InventoryMenuTransition> transitions) {
        this.info = info;
        this.slots = slots;
        this.transitions = transitions;
    }
    
    public String getPattern() {
        return this.info.value();
    }
    
    public List<InventoryMenuSlot> getSlots() {
        return this.slots;
    }
    
    public List<InventoryMenuTransition> getTransitions() {
        return this.transitions;
    }
}
