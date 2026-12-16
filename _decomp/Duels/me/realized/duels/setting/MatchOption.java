// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.setting;

import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import me.realized.duels.config.modern.duels.DuelsConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;

public enum MatchOption
{
    NONE, 
    DOUBLE_ABILITY_DAMAGE, 
    FIXED_ABILITY_COOLDOWN, 
    LIMITED_ABILITIES, 
    DOUBLE_MAX_HEARTS, 
    VOID_MAGIC, 
    RANDOM_ABILITIES;
    
    public String getDisplayName(final ConfigurationProvider<DuelsConfiguration> configurationProvider) {
        return LegacyComponentSerializer.legacySection().serialize(((DuelsConfiguration)configurationProvider.get()).getMenu().getParameters().getDisplayNames().get(this).asComponent());
    }
}
