// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.util.Optional;
import java.util.UUID;

class CooldownResolverImpl implements CooldownResolver
{
    private final CooldownStorage cooldownStorage;
    
    CooldownResolverImpl(final CooldownStorage cooldownStorage) {
        this.cooldownStorage = cooldownStorage;
    }
    
    @Override
    public Optional<Cooldown> resolveCooldown(final UUID uuid, final String cmd) {
        return Optional.ofNullable(this.cooldownStorage.getCooldownTable().get((Object)uuid, (Object)cmd.toLowerCase()));
    }
}
