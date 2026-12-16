// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.config.mapped;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.Config;
import org.jetbrains.annotations.NotNull;
import java.util.Collections;
import java.util.List;

public interface MappedConfig extends MappedConfigSection
{
    @NotNull
    default List<String> getHeader() {
        return Collections.emptyList();
    }
    
    default boolean beforeLoad(final Config rawConfig) {
        return false;
    }
}
