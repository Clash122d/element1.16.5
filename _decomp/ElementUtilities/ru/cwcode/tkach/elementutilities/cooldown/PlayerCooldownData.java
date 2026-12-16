// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown;

import java.util.Collection;
import java.util.Optional;
import ru.cwcode.cwutils.datetime.Expireable;
import ru.cwcode.tkach.elementutilities.cooldown.data.Cooldown;
import java.util.HashMap;
import ru.cwcode.tkach.elementutilities.cooldown.data.CooldownData;
import java.util.Map;

public class PlayerCooldownData
{
    Map<String, CooldownData> cooldowns;
    
    public PlayerCooldownData() {
        this.cooldowns = new HashMap<String, CooldownData>();
    }
    
    public void addCooldown(final Cooldown cooldown) {
        this.cooldowns.put(cooldown.getKey(), new CooldownData(cooldown.getKey(), new Expireable(cooldown.getCooldown(), System.currentTimeMillis())));
    }
    
    public Optional<CooldownData> getCooldown(final Cooldown cooldown) {
        return Optional.ofNullable(this.cooldowns.get(cooldown.getKey()));
    }
    
    public Collection<CooldownData> getCooldowns() {
        return this.cooldowns.values();
    }
    
    public void clearCooldown() {
        this.cooldowns.clear();
    }
}
