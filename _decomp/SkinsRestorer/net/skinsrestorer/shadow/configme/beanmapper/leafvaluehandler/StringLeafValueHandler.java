// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;

public class StringLeafValueHandler extends AbstractLeafValueHandler
{
    @Nullable
    public Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if (clazz == String.class && (value instanceof String || value instanceof Number || value instanceof Boolean)) {
            return value.toString();
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        return (value instanceof String) ? value : null;
    }
}
