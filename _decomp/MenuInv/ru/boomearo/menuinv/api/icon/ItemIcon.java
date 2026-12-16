// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

public interface ItemIcon
{
    int getSlot();
    
    void setIconHandler(final IconHandler p0);
    
    IconHandler getIconHandler();
    
    void forceUpdate();
    
    boolean isForceUpdate();
}
