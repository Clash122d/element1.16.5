// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import org.jetbrains.annotations.Nullable;
import ia.m.aX;

public class PlayerHudWrapper
{
    protected final aX internal;
    protected final PlayerHudsHolderWrapper playerHUDsHolderWrapper;
    protected final int startOffsetX;
    
    public PlayerHudWrapper(final PlayerHudsHolderWrapper playerHUDsHolderWrapper, final String s) {
        this.playerHUDsHolderWrapper = playerHUDsHolderWrapper;
        this.internal = playerHUDsHolderWrapper.getInternal().au(s);
        if (this.internal != null) {
            this.startOffsetX = this.internal.dv();
        }
        else {
            this.startOffsetX = 0;
        }
    }
    
    @Nullable
    public aX getInternal() {
        return this.internal;
    }
    
    public boolean exists() {
        return this.internal != null;
    }
    
    public String getNamespacedID() {
        return this.internal.getNamespacedID();
    }
    
    public int getInitialOffsetX() {
        return this.startOffsetX;
    }
    
    public int getOffsetX() {
        return this.internal.dw();
    }
    
    public void setOffsetX(final int n) {
        this.internal.i(n);
    }
    
    public void setVisible(final boolean visible) {
        this.internal.setVisible(visible);
    }
    
    public boolean isVisible() {
        return this.internal.isVisible();
    }
}
