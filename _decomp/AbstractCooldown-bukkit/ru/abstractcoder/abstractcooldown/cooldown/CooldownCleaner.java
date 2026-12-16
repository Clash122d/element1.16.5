// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.util.UUID;

public interface CooldownCleaner
{
    void clearAll();
    
    void clearFor(final UUID uuid);
}
