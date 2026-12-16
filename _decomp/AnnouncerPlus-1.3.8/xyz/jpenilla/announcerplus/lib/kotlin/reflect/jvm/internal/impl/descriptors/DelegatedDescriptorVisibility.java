// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class DelegatedDescriptorVisibility extends DescriptorVisibility
{
    @NotNull
    private final Visibility delegate;
    
    public DelegatedDescriptorVisibility(@NotNull final Visibility delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }
    
    @NotNull
    @Override
    public Visibility getDelegate() {
        return this.delegate;
    }
    
    @NotNull
    @Override
    public String getInternalDisplayName() {
        return this.getDelegate().getInternalDisplayName();
    }
    
    @NotNull
    @Override
    public DescriptorVisibility normalize() {
        final DescriptorVisibility descriptorVisibility = DescriptorVisibilities.toDescriptorVisibility(this.getDelegate().normalize());
        Intrinsics.checkNotNullExpressionValue(descriptorVisibility, "toDescriptorVisibility(...)");
        return descriptorVisibility;
    }
}
