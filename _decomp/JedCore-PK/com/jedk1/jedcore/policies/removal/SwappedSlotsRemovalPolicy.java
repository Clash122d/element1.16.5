// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.policies.removal;

import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.ability.CoreAbility;

public class SwappedSlotsRemovalPolicy<T extends CoreAbility> implements RemovalPolicy
{
    private BendingPlayer bPlayer;
    private Class<? extends T> type;
    
    public SwappedSlotsRemovalPolicy(final BendingPlayer bPlayer, final Class<? extends T> type) {
        this.bPlayer = bPlayer;
        this.type = type;
    }
    
    @Override
    public boolean shouldRemove() {
        final CoreAbility bound = this.bPlayer.getBoundAbility();
        return bound == null || !bound.getClass().isAssignableFrom(this.type);
    }
    
    @Override
    public String getName() {
        return "SwappedSlots";
    }
}
