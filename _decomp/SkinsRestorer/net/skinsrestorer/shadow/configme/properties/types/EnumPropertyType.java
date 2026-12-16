// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.types;

import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public class EnumPropertyType<E extends Enum<E>> implements PropertyType<E>
{
    private Class<E> enumType;
    
    public EnumPropertyType(@NotNull final Class<E> enumType) {
        this.enumType = enumType;
    }
    
    @NotNull
    public static <E extends Enum<E>> EnumPropertyType<E> of(@NotNull final Class<E> type) {
        return new EnumPropertyType<E>(type);
    }
    
    @Nullable
    @Override
    public E convert(@Nullable final Object object, @NotNull final ConvertErrorRecorder errorRecorder) {
        if (this.enumType.isInstance(object)) {
            return (E)object;
        }
        if (!(object instanceof String)) {
            return null;
        }
        final String name = (String)object;
        for (final E entry : this.enumType.getEnumConstants()) {
            if (entry.name().equalsIgnoreCase(name)) {
                return entry;
            }
        }
        return null;
    }
    
    @NotNull
    @Override
    public Object toExportValue(@NotNull final E value) {
        return value.name();
    }
}
