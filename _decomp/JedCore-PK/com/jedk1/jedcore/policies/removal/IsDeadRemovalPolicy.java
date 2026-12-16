// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.policies.removal;

import org.bukkit.entity.Player;

public class IsDeadRemovalPolicy implements RemovalPolicy
{
    private Player player;
    
    public IsDeadRemovalPolicy(final Player player) {
        this.player = player;
    }
    
    @Override
    public boolean shouldRemove() {
        return this.player == null || !this.player.isOnline() || this.player.isDead();
    }
    
    @Override
    public String getName() {
        return "IsDead";
    }
}
