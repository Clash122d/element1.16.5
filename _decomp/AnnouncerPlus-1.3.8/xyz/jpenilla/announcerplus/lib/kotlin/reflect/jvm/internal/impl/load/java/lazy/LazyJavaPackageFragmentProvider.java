// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder$$Util;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;

public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized
{
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final CacheWithNotNullValues<FqName, LazyJavaPackageFragment> packageFragments;
    
    public LazyJavaPackageFragmentProvider(@NotNull final JavaResolverComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.c = new LazyJavaResolverContext(components, TypeParameterResolver.EMPTY.INSTANCE, LazyKt__LazyKt.lazyOf((JavaTypeQualifiersByElementType)null));
        this.packageFragments = this.c.getStorageManager().createCacheWithNotNullValues();
    }
    
    private final LazyJavaPackageFragment getPackageFragment(final FqName fqName) {
        final JavaPackage package$default = JavaClassFinder$$Util.findPackage$default(this.c.getComponents().getFinder(), fqName, false, 2, null);
        if (package$default == null) {
            return null;
        }
        final JavaPackage jPackage = package$default;
        return this.packageFragments.computeIfAbsent(fqName, new LazyJavaPackageFragmentProvider$$Lambda$0(this, jPackage));
    }
    
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    @Override
    @java.lang.Deprecated
    public List<LazyJavaPackageFragment> getPackageFragments(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return CollectionsKt__CollectionsKt.listOfNotNull(this.getPackageFragment(fqName));
    }
    
    @Override
    public void collectPackageFragments(@NotNull final FqName fqName, @NotNull final Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        CollectionsKt.addIfNotNull((Collection<LazyJavaPackageFragment>)packageFragments, this.getPackageFragment(fqName));
    }
    
    @Override
    public boolean isEmpty(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return JavaClassFinder$$Util.findPackage$default(this.c.getComponents().getFinder(), fqName, false, 2, null) == null;
    }
    
    @NotNull
    @Override
    public List<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        final LazyJavaPackageFragment packageFragment = this.getPackageFragment(fqName);
        Object emptyList = (packageFragment != null) ? packageFragment.getSubPackageFqNames$descriptors_jvm() : null;
        if (emptyList == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<FqName>)emptyList;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.c.getComponents().getModule();
    }
    
    private static final LazyJavaPackageFragment getPackageFragment$lambda$0(final LazyJavaPackageFragmentProvider this$0, final JavaPackage $jPackage) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($jPackage, "$jPackage");
        return new LazyJavaPackageFragment(this$0.c, $jPackage);
    }
}
