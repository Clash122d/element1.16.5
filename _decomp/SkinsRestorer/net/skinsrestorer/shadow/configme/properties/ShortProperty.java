// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class ShortProperty extends TypeBasedProperty<Short>
{
    public ShortProperty(@NotNull final String path, @NotNull final Short defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.SHORT);
    }
}
