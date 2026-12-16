// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver;

import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0018
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0010\u0006
                                                   \u0002\b	\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b"\u0004\b\f\u0010¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/shopgiver/DamageModifier;", "", "until", "", "value", "", "<init>", "(JD)V", "getUntil", "()J", "getValue", "()D", "setValue", "(D)V", "element-shop-giver" })
public final class DamageModifier
{
    private final long until;
    private double value;
    
    public DamageModifier(final long until, final double value) {
        this.until = until;
        this.value = value;
    }
    
    public final long getUntil() {
        return this.until;
    }
    
    public final double getValue() {
        return this.value;
    }
    
    public final void setValue(final double <set-?>) {
        this.value = <set-?>;
    }
}
