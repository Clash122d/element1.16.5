// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class IntegerProperty extends TypeBasedProperty<Integer>
{
    public IntegerProperty(@NotNull final String path, @NotNull final Integer defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.INTEGER);
    }
}
