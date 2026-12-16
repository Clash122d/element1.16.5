// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;

public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProviderOptimized
{
    @NotNull
    private final StorageManager storageManager;
    @NotNull
    private final KotlinMetadataFinder finder;
    @NotNull
    private final ModuleDescriptor moduleDescriptor;
    protected DeserializationComponents components;
    @NotNull
    private final MemoizedFunctionToNullable<FqName, PackageFragmentDescriptor> fragments;
    
    public AbstractDeserializedPackageFragmentProvider(@NotNull final StorageManager storageManager, @NotNull final KotlinMetadataFinder finder, @NotNull final ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.storageManager = storageManager;
        this.finder = finder;
        this.moduleDescriptor = moduleDescriptor;
        this.fragments = this.storageManager.createMemoizedFunctionWithNullableValues((Function1<? super FqName, ? extends PackageFragmentDescriptor>)new AbstractDeserializedPackageFragmentProvider$$Lambda$0(this));
    }
    
    @NotNull
    protected final StorageManager getStorageManager() {
        return this.storageManager;
    }
    
    @NotNull
    protected final KotlinMetadataFinder getFinder() {
        return this.finder;
    }
    
    @NotNull
    protected final ModuleDescriptor getModuleDescriptor() {
        return this.moduleDescriptor;
    }
    
    @NotNull
    protected final DeserializationComponents getComponents() {
        final DeserializationComponents components = this.components;
        if (components != null) {
            return components;
        }
        Intrinsics.throwUninitializedPropertyAccessException("components");
        return null;
    }
    
    protected final void setComponents(@NotNull final DeserializationComponents <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.components = <set-?>;
    }
    
    @Nullable
    protected abstract DeserializedPackageFragment findPackage(@NotNull final FqName p0);
    
    @Override
    public void collectPackageFragments(@NotNull final FqName fqName, @NotNull final Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        CollectionsKt.addIfNotNull(packageFragments, this.fragments.invoke(fqName));
    }
    
    @Override
    public boolean isEmpty(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final PackageFragmentDescriptor descriptor = this.fragments.isComputed(fqName) ? this.fragments.invoke(fqName) : this.findPackage(fqName);
        return descriptor == null;
    }
    
    @Deprecated(message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)")
    @NotNull
    @Override
    @java.lang.Deprecated
    public List<PackageFragmentDescriptor> getPackageFragments(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return CollectionsKt__CollectionsKt.listOfNotNull(this.fragments.invoke(fqName));
    }
    
    @NotNull
    @Override
    public Collection<FqName> getSubPackagesOf(@NotNull final FqName fqName, @NotNull final Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection)SetsKt__SetsKt.emptySet();
    }
    
    private static final PackageFragmentDescriptor fragments$lambda$1(final AbstractDeserializedPackageFragmentProvider this$0, final FqName fqName) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final DeserializedPackageFragment package1 = this$0.findPackage(fqName);
        DeserializedPackageFragment deserializedPackageFragment;
        if (package1 != null) {
            final DeserializedPackageFragment $this$fragments_u24lambda_u241_u24lambda_u240 = package1;
            final int n = 0;
            $this$fragments_u24lambda_u241_u24lambda_u240.initialize(this$0.getComponents());
            deserializedPackageFragment = $this$fragments_u24lambda_u241_u24lambda_u240;
        }
        else {
            deserializedPackageFragment = null;
        }
        return deserializedPackageFragment;
    }
}
