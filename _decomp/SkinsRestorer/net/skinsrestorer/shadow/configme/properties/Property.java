// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.convertresult.PropertyValue;
import net.skinsrestorer.shadow.configme.resource.PropertyReader;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface Property<T>
{
    @NotNull
    String getPath();
    
    @NotNull
    PropertyValue<T> determineValue(@NotNull final PropertyReader p0);
    
    default boolean isValidInResource(@NotNull final PropertyReader propertyReader) {
        return this.determineValue(propertyReader).isValidInResource();
    }
    
    @NotNull
    T getDefaultValue();
    
    boolean isValidValue(@Nullable final T p0);
    
    @Nullable
    Object toExportValue(@Nullable final T p0);
}
