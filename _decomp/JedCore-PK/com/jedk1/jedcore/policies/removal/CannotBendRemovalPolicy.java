// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.policies.removal;

import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.BendingPlayer;

public class CannotBendRemovalPolicy implements RemovalPolicy
{
    private BendingPlayer bPlayer;
    private boolean ignoreBinds;
    private boolean ignoreCooldowns;
    private CoreAbility ability;
    
    public CannotBendRemovalPolicy(final BendingPlayer bPlayer, final CoreAbility ability) {
        this(bPlayer, ability, false, false);
    }
    
    public CannotBendRemovalPolicy(final BendingPlayer bPlayer, final CoreAbility ability, final boolean ignoreBinds, final boolean ignoreCooldowns) {
        this.bPlayer = bPlayer;
        this.ability = ability;
        this.ignoreBinds = ignoreBinds;
        this.ignoreCooldowns = ignoreCooldowns;
    }
    
    @Override
    public boolean shouldRemove() {
        if (this.ignoreBinds && this.ignoreCooldowns) {
            return !this.bPlayer.canBendIgnoreBindsCooldowns(this.ability);
        }
        if (this.ignoreBinds) {
            return !this.bPlayer.canBendIgnoreBinds(this.ability);
        }
        if (this.ignoreCooldowns) {
            return !this.bPlayer.canBendIgnoreCooldowns(this.ability);
        }
        return !this.bPlayer.canBend(this.ability);
    }
    
    @Override
    public String getName() {
        return "CannotBend";
    }
}
