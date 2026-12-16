// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

public interface Cooldown
{
    boolean isExpire();
    
    long getTimeLeft();
}
