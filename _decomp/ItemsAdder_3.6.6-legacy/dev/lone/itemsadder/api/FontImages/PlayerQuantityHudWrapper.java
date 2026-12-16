// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import ia.m.G;
import ia.m.aX;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import dev.lone.itemsadder.c;
import ia.m.aZ;

public class PlayerQuantityHudWrapper extends PlayerHudWrapper
{
    protected final aZ internalQuantityHud;
    
    public PlayerQuantityHudWrapper(final PlayerHudsHolderWrapper playerHudsHolderWrapper, final String s) {
        super(playerHudsHolderWrapper, s);
        this.internalQuantityHud = (aZ)this.internal;
    }
    
    @Override
    public aZ getInternal() {
        return (aZ)this.internal;
    }
    
    public void setFloatValue(final float n) {
        if (a.a((HumanEntity)this.playerHUDsHolderWrapper.getPlayer(), this.internalQuantityHud, c.API, true)) {
            return;
        }
        G.k().aV.a(this.playerHUDsHolderWrapper.getPlayer(), this.internalQuantityHud.lm, n);
        this.internalQuantityHud.a(n, this.playerHUDsHolderWrapper.getPlayer());
    }
    
    public float getFloatValue() {
        return this.internalQuantityHud.dp();
    }
}
