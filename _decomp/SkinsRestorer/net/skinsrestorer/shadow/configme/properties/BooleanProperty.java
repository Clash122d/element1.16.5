// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class BooleanProperty extends TypeBasedProperty<Boolean>
{
    public BooleanProperty(@NotNull final String path, @NotNull final Boolean defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.BOOLEAN);
    }
}
