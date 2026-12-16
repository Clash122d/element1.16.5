// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class StringProperty extends TypeBasedProperty<String>
{
    public StringProperty(@NotNull final String path, @NotNull final String defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.STRING);
    }
}
