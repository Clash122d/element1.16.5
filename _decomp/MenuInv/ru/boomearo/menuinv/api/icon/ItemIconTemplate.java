// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import ru.boomearo.menuinv.api.SlotElement;

public class ItemIconTemplate extends SlotElement
{
    protected final IconHandlerFactory factory;
    
    public ItemIconTemplate(final int slot, final IconHandlerFactory factory) {
        super(slot);
        this.factory = factory;
    }
    
    public IconHandlerFactory getFactory() {
        return this.factory;
    }
}
