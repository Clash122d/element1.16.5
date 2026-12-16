// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public interface PackageFragmentProviderOptimized extends PackageFragmentProvider
{
    void collectPackageFragments(@NotNull final FqName p0, @NotNull final Collection<PackageFragmentDescriptor> p1);
    
    boolean isEmpty(@NotNull final FqName p0);
}
