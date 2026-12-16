// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public final class PackageFragmentProviderKt
{
    @NotNull
    public static final List<PackageFragmentDescriptor> packageFragments(@NotNull final PackageFragmentProvider $this$packageFragments, @NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter($this$packageFragments, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final List packageFragments = new ArrayList();
        collectPackageFragmentsOptimizedIfPossible($this$packageFragments, fqName, packageFragments);
        return packageFragments;
    }
    
    public static final boolean isEmpty(@NotNull final PackageFragmentProvider $this$isEmpty, @NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter($this$isEmpty, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return ($this$isEmpty instanceof PackageFragmentProviderOptimized) ? ((PackageFragmentProviderOptimized)$this$isEmpty).isEmpty(fqName) : packageFragments($this$isEmpty, fqName).isEmpty();
    }
    
    public static final void collectPackageFragmentsOptimizedIfPossible(@NotNull final PackageFragmentProvider $this$collectPackageFragmentsOptimizedIfPossible, @NotNull final FqName fqName, @NotNull final Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter($this$collectPackageFragmentsOptimizedIfPossible, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        if ($this$collectPackageFragmentsOptimizedIfPossible instanceof PackageFragmentProviderOptimized) {
            ((PackageFragmentProviderOptimized)$this$collectPackageFragmentsOptimizedIfPossible).collectPackageFragments(fqName, packageFragments);
        }
        else {
            packageFragments.addAll($this$collectPackageFragmentsOptimizedIfPossible.getPackageFragments(fqName));
        }
    }
}
