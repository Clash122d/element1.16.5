// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import org.jetbrains.annotations.Nullable;
import ia.m.G;
import ia.m.bt;
import org.bukkit.entity.Player;

public class PlayerHudsHolderWrapper
{
    private final Player player;
    private final bt internal;
    
    public PlayerHudsHolderWrapper(final Player player) {
        this.player = player;
        this.internal = G.k().aW.lX.get(player);
    }
    
    @Nullable
    public bt getInternal() {
        return this.internal;
    }
    
    public boolean exists() {
        return this.internal != null;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public void recalculateOffsets() {
        this.internal.recalculateOffsets();
    }
    
    public void sendUpdate() {
        this.internal.dY();
    }
}
