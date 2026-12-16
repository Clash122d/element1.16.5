// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class LongProperty extends TypeBasedProperty<Long>
{
    public LongProperty(@NotNull final String path, @NotNull final Long defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.LONG);
    }
}
