// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.HashMap;
import lombok.Generated;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import java.util.Map;

public final class ExternalAbilityStarter
{
    private static final Map<String, AbilityStarter> STARTERS;
    
    public static void registerAbilityStarted(final String ability, final AbilityStarter abilityStarter) {
        ExternalAbilityStarter.STARTERS.put(ability, abilityStarter);
    }
    
    public static void startAbility(final String ability, final Player player, final LivingEntity livingEntity) {
        final AbilityStarter abilityStarter = ExternalAbilityStarter.STARTERS.get(ability);
        if (abilityStarter == null) {
            throw new IllegalStateException("Starter is not found for ability " + ability);
        }
        abilityStarter.start(player, livingEntity);
    }
    
    @Generated
    private ExternalAbilityStarter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        STARTERS = new HashMap<String, AbilityStarter>();
    }
    
    public interface AbilityStarter
    {
        void start(final Player player, final LivingEntity livingEntity);
    }
}
