// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.types;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigType;

public class SectionConfigType extends ConfigType<ConfigSection>
{
    public SectionConfigType(final String name) {
        super(name, "value is not a configuration section");
    }
    
    @Override
    protected boolean isConvertibleRawValue(@Nullable final Object rawValue) {
        return rawValue instanceof ConfigSection;
    }
    
    @NotNull
    @Override
    protected ConfigSection fromRawValue(@NotNull final Object rawValue) {
        return (ConfigSection)rawValue;
    }
    
    @NotNull
    @Override
    protected Object toRawValue(@NotNull final ConfigSection configValue) {
        return configValue;
    }
}
