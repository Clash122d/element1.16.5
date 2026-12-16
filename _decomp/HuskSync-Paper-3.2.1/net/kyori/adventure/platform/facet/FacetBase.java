// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.platform.facet;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.libraries.annotations.Nullable;

public abstract class FacetBase<V> implements Facet<V>
{
    protected final Class<? extends V> viewerClass;
    
    protected FacetBase(@Nullable final Class<? extends V> viewerClass) {
        this.viewerClass = viewerClass;
    }
    
    @Override
    public boolean isSupported() {
        return this.viewerClass != null;
    }
    
    @Override
    public boolean isApplicable(@NotNull final V viewer) {
        return this.viewerClass != null && this.viewerClass.isInstance(viewer);
    }
}
