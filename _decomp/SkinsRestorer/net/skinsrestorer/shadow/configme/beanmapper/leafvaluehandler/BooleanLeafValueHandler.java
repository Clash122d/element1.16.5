// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;

public class BooleanLeafValueHandler extends AbstractLeafValueHandler
{
    @Nullable
    public Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if ((clazz == Boolean.TYPE || clazz == Boolean.class) && value instanceof Boolean) {
            return value;
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        return (value instanceof Boolean) ? value : null;
    }
}
