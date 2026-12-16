// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.time.Duration;
import java.util.UUID;

class CooldownFactoryImpl implements CooldownFactory
{
    private final CooldownStorage cooldownStorage;
    
    CooldownFactoryImpl(final CooldownStorage cooldownStorage) {
        this.cooldownStorage = cooldownStorage;
    }
    
    @Override
    public Cooldown createCooldown(final UUID uuid, final String cmd, final Duration duration) {
        final Cooldown cooldown = new CooldownImpl(System.currentTimeMillis() + duration.toMillis());
        this.cooldownStorage.getCooldownTable().put((Object)uuid, (Object)cmd, (Object)cooldown);
        return cooldown;
    }
}
