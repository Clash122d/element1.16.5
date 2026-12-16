// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PrimitivePropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class DoubleProperty extends TypeBasedProperty<Double>
{
    public DoubleProperty(@NotNull final String path, final double defaultValue) {
        super(path, defaultValue, PrimitivePropertyType.DOUBLE);
    }
}
