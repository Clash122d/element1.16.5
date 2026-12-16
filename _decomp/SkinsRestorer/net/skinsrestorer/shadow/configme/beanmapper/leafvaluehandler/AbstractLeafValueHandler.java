// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;

public abstract class AbstractLeafValueHandler implements LeafValueHandler
{
    @Nullable
    @Override
    public Object convert(@NotNull final TypeInformation typeInformation, @Nullable final Object value) {
        return this.convert(typeInformation.getSafeToWriteClass(), value);
    }
    
    @Nullable
    protected abstract Object convert(@Nullable final Class<?> p0, @Nullable final Object p1);
}
