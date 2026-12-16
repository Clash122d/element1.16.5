// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.bootstrap.modules;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.reflections.Reflections;
import ru.elementcraft.commons.__libraries__.org.reflections.util.FilterBuilder;
import java.util.function.Predicate;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanners;
import ru.elementcraft.commons.__libraries__.org.reflections.scanners.Scanner;
import ru.elementcraft.commons.__libraries__.org.reflections.util.ConfigurationBuilder;
import ru.elementcraft.commons.__libraries__.org.reflections.Configuration;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.FactoryModuleBuilder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.AbstractModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000(
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\u001c
                                                   \u0002\u0018\u0002
                                                   \u0000\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020	H\u0014J\u0012\u0010
                                                   \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006""" }, d2 = { "Lru/elementcraft/commons/universal/bootstrap/modules/AssistedInjectModule;", "Lru/elementcraft/commons/__libraries__/com/google/inject/AbstractModule;", "packageName", "", "classLoader", "Ljava/lang/ClassLoader;", "<init>", "(Ljava/lang/String;Ljava/lang/ClassLoader;)V", "configure", "", "simpleAssistedFactories", "", "Ljava/lang/Class;", "universal" })
@SourceDebugExtension({ """
                        SMAP
                        AssistedInjectModule.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 AssistedInjectModule.kt
                        ru/elementcraft/commons/universal/bootstrap/modules/AssistedInjectModule
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,26:1
                        1863#2,2:27
                        *S KotlinDebug
                        *F
                        + 1 AssistedInjectModule.kt
                        ru/elementcraft/commons/universal/bootstrap/modules/AssistedInjectModule
                        *L
                        14#1:27,2
                        *E
                        """ })
public class AssistedInjectModule extends AbstractModule
{
    @NotNull
    private final String packageName;
    @NotNull
    private final ClassLoader classLoader;
    
    public AssistedInjectModule(@NotNull final String packageName, @NotNull final ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.packageName = packageName;
        this.classLoader = classLoader;
    }
    
    @Override
    protected void configure() {
        final Iterable $this$forEach$iv = this.simpleAssistedFactories();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Class it = (Class)element$iv;
            final int n = 0;
            this.install(new FactoryModuleBuilder().build((Class<Object>)it));
        }
    }
    
    private final Iterable<Class<?>> simpleAssistedFactories() {
        final Set<Class<?>> subTypes = new Reflections(new ConfigurationBuilder().forPackage(this.packageName, this.classLoader).setScanners(Scanners.SubTypes.filterResultsBy(AssistedInjectModule::simpleAssistedFactories$lambda$1)).filterInputsBy(new FilterBuilder().includePackage(this.packageName))).getSubTypesOf(Object.class);
        Intrinsics.checkNotNullExpressionValue(subTypes, "getSubTypesOf(...)");
        return subTypes;
    }
    
    private static final boolean simpleAssistedFactories$lambda$1(final String it) {
        return true;
    }
}
