// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0010\u0010\u0005\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0006H\u0000\u001a\b\u0010\u0007\u001a\u00020\bH\u0000\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "moduleByClassLoader", "Ljava/util/concurrent/ConcurrentMap;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/WeakClassLoaderBox;", "Ljava/lang/ref/WeakReference;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "getOrCreateModule", "Ljava/lang/Class;", "clearModuleByClassLoaderCache", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nmoduleByClassLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 moduleByClassLoader.kt\nkotlin/reflect/jvm/internal/ModuleByClassLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n" })
public final class ModuleByClassLoaderKt
{
    @NotNull
    private static final ConcurrentMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>> moduleByClassLoader;
    
    @NotNull
    public static final RuntimeModuleData getOrCreateModule(@NotNull final Class<?> $this$getOrCreateModule) {
        Intrinsics.checkNotNullParameter($this$getOrCreateModule, "<this>");
        final ClassLoader classLoader = ReflectClassUtilKt.getSafeClassLoader($this$getOrCreateModule);
        final WeakClassLoaderBox key = new WeakClassLoaderBox(classLoader);
        final WeakReference cached = ModuleByClassLoaderKt.moduleByClassLoader.get(key);
        if (cached != null) {
            final RuntimeModuleData runtimeModuleData = (RuntimeModuleData)cached.get();
            if (runtimeModuleData != null) {
                final RuntimeModuleData it = runtimeModuleData;
                final int n = 0;
                return it;
            }
            ModuleByClassLoaderKt.moduleByClassLoader.remove(key, cached);
        }
        final RuntimeModuleData module = RuntimeModuleData.Companion.create(classLoader);
        try {
            while (true) {
                final WeakReference<RuntimeModuleData> weakReference = ModuleByClassLoaderKt.moduleByClassLoader.putIfAbsent(key, new WeakReference<RuntimeModuleData>(module));
                if (weakReference == null) {
                    return module;
                }
                final WeakReference ref = weakReference;
                final RuntimeModuleData result = (RuntimeModuleData)ref.get();
                if (result != null) {
                    return result;
                }
                ModuleByClassLoaderKt.moduleByClassLoader.remove(key, ref);
            }
        }
        finally {
            key.setTemporaryStrongRef(null);
        }
    }
    
    public static final void clearModuleByClassLoaderCache() {
        ModuleByClassLoaderKt.moduleByClassLoader.clear();
    }
    
    static {
        moduleByClassLoader = new ConcurrentHashMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>>();
    }
}
