// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.properties.inlinearray;

import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface InlineArrayConverter<T>
{
    @NotNull
    T[] fromString(final String p0);
    
    @NotNull
    String toExportValue(@NotNull final T[] p0);
}
