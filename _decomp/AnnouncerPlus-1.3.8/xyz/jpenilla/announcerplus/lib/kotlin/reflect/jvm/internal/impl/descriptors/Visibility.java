// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class Visibility
{
    @NotNull
    private final String name;
    private final boolean isPublicAPI;
    
    protected Visibility(@NotNull final String name, final boolean isPublicAPI) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.isPublicAPI = isPublicAPI;
    }
    
    public final boolean isPublicAPI() {
        return this.isPublicAPI;
    }
    
    @NotNull
    public String getInternalDisplayName() {
        return this.name;
    }
    
    @Nullable
    public Integer compareTo(@NotNull final Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return Visibilities.INSTANCE.compareLocal$compiler_common(this, visibility);
    }
    
    @NotNull
    @Override
    public final String toString() {
        return this.getInternalDisplayName();
    }
    
    @NotNull
    public Visibility normalize() {
        return this;
    }
}
