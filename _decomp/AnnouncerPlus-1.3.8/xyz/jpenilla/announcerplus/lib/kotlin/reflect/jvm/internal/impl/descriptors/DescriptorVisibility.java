// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import org.jetbrains.annotations.NotNull;

public abstract class DescriptorVisibility
{
    protected DescriptorVisibility() {
    }
    
    @NotNull
    public abstract Visibility getDelegate();
    
    public final boolean isPublicAPI() {
        return this.getDelegate().isPublicAPI();
    }
    
    public abstract boolean isVisible(@Nullable final ReceiverValue p0, @NotNull final DeclarationDescriptorWithVisibility p1, @NotNull final DeclarationDescriptor p2, final boolean p3);
    
    @Nullable
    public final Integer compareTo(@NotNull final DescriptorVisibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return this.getDelegate().compareTo(visibility.getDelegate());
    }
    
    @NotNull
    public abstract String getInternalDisplayName();
    
    @NotNull
    @Override
    public final String toString() {
        return this.getDelegate().toString();
    }
    
    @NotNull
    public abstract DescriptorVisibility normalize();
}
