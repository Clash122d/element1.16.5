// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.serializer.configurate4;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.ConfigurationNode;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.event.DataComponentValue;

public interface ConfigurateDataComponentValue extends DataComponentValue
{
    @NotNull
    default ConfigurateDataComponentValue capturingDataComponentValue(@NotNull final ConfigurationNode existing) {
        return SnapshottingConfigurateDataComponentValue.create(existing);
    }
    
    void applyTo(@NotNull final ConfigurationNode node);
}
