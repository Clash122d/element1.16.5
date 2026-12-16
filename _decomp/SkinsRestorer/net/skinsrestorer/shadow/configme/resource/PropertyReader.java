// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.util.List;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Set;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface PropertyReader
{
    boolean contains(@NotNull final String p0);
    
    @NotNull
    Set<String> getKeys(final boolean p0);
    
    @NotNull
    Set<String> getChildKeys(@NotNull final String p0);
    
    @Nullable
    Object getObject(@NotNull final String p0);
    
    @Nullable
    String getString(@NotNull final String p0);
    
    @Nullable
    Integer getInt(@NotNull final String p0);
    
    @Nullable
    Double getDouble(@NotNull final String p0);
    
    @Nullable
    Boolean getBoolean(@NotNull final String p0);
    
    @Nullable
    List<?> getList(@NotNull final String p0);
}
