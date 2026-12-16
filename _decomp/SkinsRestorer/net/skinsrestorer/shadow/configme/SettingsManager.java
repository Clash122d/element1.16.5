// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.Property;

public interface SettingsManager
{
     <T> T getProperty(@NotNull final Property<T> p0);
    
     <T> void setProperty(@NotNull final Property<T> p0, @NotNull final T p1);
    
    void reload();
    
    void save();
}
