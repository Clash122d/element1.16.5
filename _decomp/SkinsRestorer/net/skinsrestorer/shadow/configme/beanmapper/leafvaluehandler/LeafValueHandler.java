// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;

public interface LeafValueHandler
{
    @Nullable
    Object convert(@NotNull final TypeInformation p0, @Nullable final Object p1);
    
    @Nullable
    Object toExportValue(@Nullable final Object p0);
}
