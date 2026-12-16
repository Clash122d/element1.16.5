// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public interface PackageViewDescriptorFactory
{
    @NotNull
    public static final Companion Companion = PackageViewDescriptorFactory.Companion.$$INSTANCE;
    
    @NotNull
    PackageViewDescriptor compute(@NotNull final ModuleDescriptorImpl p0, @NotNull final FqName p1, @NotNull final StorageManager p2);
    
    public static final class Default implements PackageViewDescriptorFactory
    {
        @NotNull
        public static final Default INSTANCE;
        
        private Default() {
        }
        
        @NotNull
        @Override
        public PackageViewDescriptor compute(@NotNull final ModuleDescriptorImpl module, @NotNull final FqName fqName, @NotNull final StorageManager storageManager) {
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            return new LazyPackageViewDescriptorImpl(module, fqName, storageManager);
        }
        
        static {
            INSTANCE = new Default();
        }
    }
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final ModuleCapability<PackageViewDescriptorFactory> CAPABILITY;
        
        private Companion() {
        }
        
        @NotNull
        public final ModuleCapability<PackageViewDescriptorFactory> getCAPABILITY() {
            return Companion.CAPABILITY;
        }
        
        static {
            $$INSTANCE = new Companion();
            CAPABILITY = new ModuleCapability<PackageViewDescriptorFactory>("PackageViewDescriptorFactory");
        }
    }
}
