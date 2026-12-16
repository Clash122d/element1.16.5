// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties;

import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import net.skinsrestorer.shadow.configme.properties.types.EnumPropertyType;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class EnumProperty<E extends Enum<E>> extends TypeBasedProperty<E>
{
    public EnumProperty(@NotNull final Class<E> clazz, @NotNull final String path, @NotNull final E defaultValue) {
        super(path, defaultValue, EnumPropertyType.of(clazz));
    }
}
