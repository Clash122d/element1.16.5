// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bungee;

import java.util.Optional;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.skinsrestorer.api.property.SkinProperty;
import net.md_5.bungee.connection.InitialHandler;

public interface SkinApplyBungeeAdapter
{
    void applyToHandler(final InitialHandler handler, final SkinProperty textures) throws ReflectiveOperationException;
    
    Optional<SkinProperty> getSkinProperty(final ProxiedPlayer player);
}
