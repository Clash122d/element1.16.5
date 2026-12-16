// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

import java.util.UUID;

class CooldownCleanerImpl implements CooldownCleaner
{
    private final CooldownStorage cooldownStorage;
    
    CooldownCleanerImpl(final CooldownStorage cooldownStorage) {
        this.cooldownStorage = cooldownStorage;
    }
    
    @Override
    public void clearAll() {
        this.cooldownStorage.getCooldownTable().clear();
    }
    
    @Override
    public void clearFor(final UUID uuid) {
        this.cooldownStorage.getCooldownTable().row((Object)uuid).clear();
    }
}
