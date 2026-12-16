// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

public abstract class SlotElement
{
    protected final int slot;
    
    public int getSlot() {
        return this.slot;
    }
    
    public SlotElement(final int slot) {
        this.slot = slot;
    }
}
