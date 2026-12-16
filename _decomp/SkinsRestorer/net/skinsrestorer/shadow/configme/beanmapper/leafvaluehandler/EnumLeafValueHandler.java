// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;

public class EnumLeafValueHandler extends AbstractLeafValueHandler
{
    @Nullable
    public Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if (value instanceof String && Enum.class.isAssignableFrom(clazz)) {
            final String givenText = (String)value;
            for (final Enum e : (Enum[])clazz.getEnumConstants()) {
                if (e.name().equalsIgnoreCase(givenText)) {
                    return e;
                }
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        if (value instanceof Enum) {
            return ((Enum)value).name();
        }
        return null;
    }
}
