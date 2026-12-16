// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.Unit;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import org.jetbrains.annotations.NotNull;

public final class RuntimeModuleData
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final DeserializationComponents deserialization;
    @NotNull
    private final PackagePartScopeCache packagePartScopeCache;
    
    private RuntimeModuleData(final DeserializationComponents deserialization, final PackagePartScopeCache packagePartScopeCache) {
        this.deserialization = deserialization;
        this.packagePartScopeCache = packagePartScopeCache;
    }
    
    @NotNull
    public final DeserializationComponents getDeserialization() {
        return this.deserialization;
    }
    
    @NotNull
    public final PackagePartScopeCache getPackagePartScopeCache() {
        return this.packagePartScopeCache;
    }
    
    @NotNull
    public final ModuleDescriptor getModule() {
        return this.deserialization.getModuleDescriptor();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final RuntimeModuleData create(@NotNull final ClassLoader classLoader) {
            Intrinsics.checkNotNullParameter(classLoader, "classLoader");
            final ReflectKotlinClassFinder kotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            final DeserializationComponentsForJava.Companion companion = DeserializationComponentsForJava.Companion;
            final KotlinClassFinder kotlinClassFinder2 = kotlinClassFinder;
            final ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
            final DeserializationComponentsForJava.Companion.ModuleData moduleData = companion.createModuleData(kotlinClassFinder2, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.INSTANCE, RuntimeSourceElementFactory.INSTANCE);
            return new RuntimeModuleData(moduleData.getDeserializationComponentsForJava().getComponents(), new PackagePartScopeCache(moduleData.getDeserializedDescriptorResolver(), kotlinClassFinder), null);
        }
    }
}
