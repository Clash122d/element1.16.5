// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;

public final class JavaDescriptorResolver
{
    @NotNull
    private final LazyJavaPackageFragmentProvider packageFragmentProvider;
    @NotNull
    private final JavaResolverCache javaResolverCache;
    
    public JavaDescriptorResolver(@NotNull final LazyJavaPackageFragmentProvider packageFragmentProvider, @NotNull final JavaResolverCache javaResolverCache) {
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(javaResolverCache, "javaResolverCache");
        this.packageFragmentProvider = packageFragmentProvider;
        this.javaResolverCache = javaResolverCache;
    }
    
    @NotNull
    public final LazyJavaPackageFragmentProvider getPackageFragmentProvider() {
        return this.packageFragmentProvider;
    }
    
    @Nullable
    public final ClassDescriptor resolveClass(@NotNull final JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        final FqName fqName = javaClass.getFqName();
        if (fqName != null && javaClass.getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
            return this.javaResolverCache.getClassResolvedFromSource(fqName);
        }
        final JavaClass outerClass2 = javaClass.getOuterClass();
        if (outerClass2 != null) {
            final JavaClass outerClass = outerClass2;
            final int n = 0;
            final ClassDescriptor resolveClass = this.resolveClass(outerClass);
            final MemberScope memberScope;
            final MemberScope outerClassScope = memberScope = ((resolveClass != null) ? resolveClass.getUnsubstitutedInnerClassesScope() : null);
            final ClassifierDescriptor classifierDescriptor = (memberScope != null) ? memberScope.getContributedClassifier(javaClass.getName(), NoLookupLocation.FROM_JAVA_LOADER) : null;
            return (classifierDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)classifierDescriptor) : null;
        }
        if (fqName == null) {
            return null;
        }
        final LazyJavaPackageFragmentProvider packageFragmentProvider = this.packageFragmentProvider;
        final FqName parent = fqName.parent();
        Intrinsics.checkNotNullExpressionValue(parent, "parent(...)");
        final LazyJavaPackageFragment lazyJavaPackageFragment = CollectionsKt___CollectionsKt.firstOrNull((List<? extends LazyJavaPackageFragment>)packageFragmentProvider.getPackageFragments(parent));
        return (lazyJavaPackageFragment != null) ? lazyJavaPackageFragment.findClassifierByJavaClass$descriptors_jvm(javaClass) : null;
    }
}
