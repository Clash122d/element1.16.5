// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.types;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;

public interface PropertyType<T>
{
    @Nullable
    T convert(@Nullable final Object p0, @NotNull final ConvertErrorRecorder p1);
    
    @Nullable
    Object toExportValue(final T p0);
}
