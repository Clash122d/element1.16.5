// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;

public class ObjectLeafValueHandler extends AbstractLeafValueHandler
{
    @Nullable
    public Object convert(@Nullable final Class<?> clazz, @Nullable final Object value) {
        if (clazz == Object.class) {
            return value;
        }
        return null;
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        return null;
    }
}
