// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.ServiceLoader;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

public interface BuiltInsLoader
{
    @NotNull
    public static final Companion Companion = BuiltInsLoader.Companion.$$INSTANCE;
    
    @NotNull
    PackageFragmentProvider createPackageFragmentProvider(@NotNull final StorageManager p0, @NotNull final ModuleDescriptor p1, @NotNull final Iterable<? extends ClassDescriptorFactory> p2, @NotNull final PlatformDependentDeclarationFilter p3, @NotNull final AdditionalClassPartsProvider p4, final boolean p5);
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final Lazy<BuiltInsLoader> Instance$delegate;
        
        private Companion() {
        }
        
        @NotNull
        public final BuiltInsLoader getInstance() {
            return Companion.Instance$delegate.getValue();
        }
        
        private static final BuiltInsLoader Instance_delegate$lambda$0() {
            final ServiceLoader implementations = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
            Intrinsics.checkNotNull(implementations);
            final BuiltInsLoader builtInsLoader = CollectionsKt___CollectionsKt.firstOrNull((Iterable<? extends BuiltInsLoader>)implementations);
            if (builtInsLoader == null) {
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
            return builtInsLoader;
        }
        
        static {
            $$INSTANCE = new Companion();
            Instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<? extends BuiltInsLoader>)BuiltInsLoader$Companion$$Lambda$0.INSTANCE);
        }
    }
}
