// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core;

import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.ModuleKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.ScopeNotCreatedException;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinScopeComponentKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinScopeComponent;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.TypeQualifier;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Lambda;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.EmptyLogger;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Logger;
import xyz.jpenilla.announcerplus.lib.org.koin.core.extension.ExtensionManager;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.PropertyRegistry;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.InstanceRegistry;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.ScopeRegistry;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u001d\u0010 \u001a\u00020!\"\b\b\u0000\u0010\"*\u00020#2\u0006\u0010$\u001a\u0002H\"¢\u0006\u0002\u0010%J#\u0010 \u001a\u00020!\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\f\b\u0002\u0010&\u001a\u00060'j\u0002`(H\u0086\bJ-\u0010 \u001a\u00020!\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\u0010&\u001a\u00060'j\u0002`(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0001H\u0086\bJ&\u0010 \u001a\u00020!2\n\u0010&\u001a\u00060'j\u0002`(2\u0006\u0010*\u001a\u00020+2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0001JH\u0010,\u001a\u00020\u001e\"\u0006\b\u0000\u0010\"\u0018\u00012\u0006\u0010-\u001a\u0002H\"2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0012\b\u0002\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003000/2\b\b\u0002\u00101\u001a\u000202H\u0086\b¢\u0006\u0002\u00103J\u000e\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020'J\u0012\u00106\u001a\u00020\u001e2\n\u0010&\u001a\u00060'j\u0002`(JA\u00107\u001a\u0002H\"\"\u0004\b\u0000\u0010\"2\n\u00108\u001a\u0006\u0012\u0002\b\u0003002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<¢\u0006\u0002\u0010=JA\u00107\u001a\u0002H\"\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0016\b\n\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010>J\u0017\u0010?\u001a\b\u0012\u0004\u0012\u0002H\"0/\"\u0006\b\u0000\u0010\"\u0018\u0001H\u0086\bJ!\u0010@\u001a\u00020!\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\u0010&\u001a\u00060'j\u0002`(H\u0086\bJ&\u0010@\u001a\u00020!2\n\u0010&\u001a\u00060'j\u0002`(2\u0006\u0010*\u001a\u00020+2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0001JC\u0010A\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"2\n\u00108\u001a\u0006\u0012\u0002\b\u0003002\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<¢\u0006\u0002\u0010=JC\u0010A\u001a\u0004\u0018\u0001H\"\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\u0016\b\n\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010>J\u001f\u0010B\u001a\u0004\u0018\u0001H\"\"\b\b\u0000\u0010\"*\u00020\u00012\u0006\u00105\u001a\u00020'¢\u0006\u0002\u0010CJ%\u0010B\u001a\u0002H\"\"\b\b\u0000\u0010\"*\u00020\u00012\u0006\u00105\u001a\u00020'2\u0006\u0010D\u001a\u0002H\"¢\u0006\u0002\u0010EJ\u0012\u0010F\u001a\u00020!2\n\u0010&\u001a\u00060'j\u0002`(J\u0014\u0010G\u001a\u0004\u0018\u00010!2\n\u0010&\u001a\u00060'j\u0002`(JL\u0010H\u001a\b\u0012\u0004\u0012\u0002H\"0I\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010J\u001a\u00020K2\u0016\b\n\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<H\u0086\b\u00f8\u0001\u0000JN\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\"0I\"\n\b\u0000\u0010\"\u0018\u0001*\u00020\u00012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+2\b\b\u0002\u0010J\u001a\u00020K2\u0016\b\n\u00109\u001a\u0010\u0012\u0004\u0012\u00020;\u0018\u00010:j\u0004\u0018\u0001`<H\u0086\b\u00f8\u0001\u0000J(\u0010M\u001a\u00020\u001e2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020O0/2\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u0010\u001f\u001a\u000202J\u0016\u0010P\u001a\u00020\u001e2\u0006\u00105\u001a\u00020'2\u0006\u0010Q\u001a\u00020\u0001J\u0010\u0010R\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0014\u0010S\u001a\u00020\u001e2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020O0/R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006T" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "", "()V", "extensionManager", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/extension/ExtensionManager;", "getExtensionManager$annotations", "getExtensionManager", "()Lorg/koin/core/extension/ExtensionManager;", "instanceRegistry", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry;", "getInstanceRegistry$annotations", "getInstanceRegistry", "()Lorg/koin/core/registry/InstanceRegistry;", "<set-?>", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "logger", "getLogger$annotations", "getLogger", "()Lorg/koin/core/logger/Logger;", "propertyRegistry", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/PropertyRegistry;", "getPropertyRegistry$annotations", "getPropertyRegistry", "()Lorg/koin/core/registry/PropertyRegistry;", "scopeRegistry", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;", "getScopeRegistry$annotations", "getScopeRegistry", "()Lorg/koin/core/registry/ScopeRegistry;", "close", "", "createEagerInstances", "createScope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;", "t", "(Lorg/koin/core/component/KoinScopeComponent;)Lorg/koin/core/scope/Scope;", "scopeId", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeID;", "source", "qualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "declare", "instance", "secondaryTypes", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "allowOverride", "", "(Ljava/lang/Object;Lorg/koin/core/qualifier/Qualifier;Ljava/util/List;Z)V", "deleteProperty", "key", "deleteScope", "get", "clazz", "parameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersDefinition;", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getAll", "getOrCreateScope", "getOrNull", "getProperty", "(Ljava/lang/String;)Ljava/lang/Object;", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getScope", "getScopeOrNull", "inject", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "mode", "Lxyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode;", "injectOrNull", "loadModules", "modules", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "setProperty", "value", "setupLogger", "unloadModules", "koin-core" })
@SourceDebugExtension({ "SMAP\nKoin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Koin.kt\norg/koin/core/Koin\n+ 2 Scope.kt\norg/koin/core/scope/Scope\n+ 3 InstanceRegistry.kt\norg/koin/core/registry/InstanceRegistry\n+ 4 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Measure.kt\norg/koin/core/time/MeasureKt\n*L\n1#1,335:1\n109#2:336\n124#2:337\n136#2:338\n160#2:339\n356#2:367\n143#3,2:340\n145#3,4:349\n149#3,3:354\n152#3:358\n145#3,8:359\n112#4,7:342\n1855#5:353\n1856#5:357\n33#6:368\n47#6,4:369\n*S KotlinDebug\n*F\n+ 1 Koin.kt\norg/koin/core/Koin\n*L\n83#1:336\n97#1:337\n108#1:338\n121#1:339\n176#1:367\n168#1:340,2\n168#1:349,4\n168#1:354,3\n168#1:358\n168#1:359,8\n168#1:342,7\n168#1:353\n168#1:357\n329#1:368\n329#1:369,4\n*E\n" })
public final class Koin
{
    @NotNull
    private final ScopeRegistry scopeRegistry;
    @NotNull
    private final InstanceRegistry instanceRegistry;
    @NotNull
    private final PropertyRegistry propertyRegistry;
    @NotNull
    private final ExtensionManager extensionManager;
    @NotNull
    private Logger logger;
    
    public Koin() {
        this.scopeRegistry = new ScopeRegistry(this);
        this.instanceRegistry = new InstanceRegistry(this);
        this.propertyRegistry = new PropertyRegistry(this);
        this.extensionManager = new ExtensionManager(this);
        this.logger = new EmptyLogger();
    }
    
    @NotNull
    public final ScopeRegistry getScopeRegistry() {
        return this.scopeRegistry;
    }
    
    @NotNull
    public final InstanceRegistry getInstanceRegistry() {
        return this.instanceRegistry;
    }
    
    @NotNull
    public final PropertyRegistry getPropertyRegistry() {
        return this.propertyRegistry;
    }
    
    @NotNull
    public final ExtensionManager getExtensionManager() {
        return this.extensionManager;
    }
    
    @NotNull
    public final Logger getLogger() {
        return this.logger;
    }
    
    @KoinInternalApi
    public final void setupLogger(@NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }
    
    public final <T> T get(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.scopeRegistry.getRootScope().get(clazz, qualifier, parameters);
    }
    
    @Nullable
    public final <T> T getOrNull(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.scopeRegistry.getRootScope().getOrNull(clazz, qualifier, parameters);
    }
    
    @NotNull
    public final Scope createScope(@NotNull final String scopeId, @NotNull final Qualifier qualifier, @Nullable final Object source) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        return this.scopeRegistry.createScope(scopeId, qualifier, source);
    }
    
    @NotNull
    public final <T extends KoinScopeComponent> Scope createScope(@NotNull final T t) {
        Intrinsics.checkNotNullParameter(t, "t");
        final String scopeId = KoinScopeComponentKt.getScopeId(t);
        final TypeQualifier qualifier = KoinScopeComponentKt.getScopeName(t);
        return this.scopeRegistry.createScope(scopeId, qualifier, null);
    }
    
    @NotNull
    public final Scope getOrCreateScope(@NotNull final String scopeId, @NotNull final Qualifier qualifier, @Nullable final Object source) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        Scope scope;
        if ((scope = this.scopeRegistry.getScopeOrNull(scopeId)) == null) {
            scope = this.createScope(scopeId, qualifier, source);
        }
        return scope;
    }
    
    @NotNull
    public final Scope getScope(@NotNull final String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        final Scope scopeOrNull = this.scopeRegistry.getScopeOrNull(scopeId);
        if (scopeOrNull == null) {
            throw new ScopeNotCreatedException("No scope found for id '" + scopeId + '\'');
        }
        return scopeOrNull;
    }
    
    @Nullable
    public final Scope getScopeOrNull(@NotNull final String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        return this.scopeRegistry.getScopeOrNull(scopeId);
    }
    
    public final void deleteScope(@NotNull final String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        this.scopeRegistry.deleteScope$koin_core(scopeId);
    }
    
    @NotNull
    public final <T> T getProperty(@NotNull final String key, @NotNull final T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object property;
        if ((property = this.propertyRegistry.getProperty(key)) == null) {
            property = defaultValue;
        }
        return (T)property;
    }
    
    @Nullable
    public final <T> T getProperty(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.propertyRegistry.getProperty(key);
    }
    
    public final void setProperty(@NotNull final String key, @NotNull final Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.propertyRegistry.saveProperty$koin_core(key, value);
    }
    
    public final void deleteProperty(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.propertyRegistry.deleteProperty(key);
    }
    
    public final void close() {
        this.scopeRegistry.close$koin_core();
        this.instanceRegistry.close$koin_core();
        this.propertyRegistry.close();
        this.extensionManager.close();
    }
    
    public final void loadModules(@NotNull final List<Module> modules, final boolean allowOverride, final boolean createEagerInstances) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Set flattedModules = ModuleKt.flatten(modules);
        this.instanceRegistry.loadModules$koin_core(flattedModules, allowOverride);
        this.scopeRegistry.loadScopes(flattedModules);
        if (createEagerInstances) {
            this.createEagerInstances();
        }
    }
    
    public final void unloadModules(@NotNull final List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Set flattedModules = ModuleKt.flatten(modules);
        this.instanceRegistry.unloadModules$koin_core(flattedModules);
    }
    
    public final void createEagerInstances() {
        this.logger.debug("Create eager instances ...");
        final int $i$f$measureDuration = 0;
        final int $i$f$measureTimedValue = 0;
        final long start$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final int n = 0;
        this.instanceRegistry.createAllEagerInstances$koin_core();
        final Object value$iv$iv = Unit.INSTANCE;
        final long stop$iv$iv = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
        final double duration = new Pair<Object, Number>((A)value$iv$iv, (stop$iv$iv - start$iv$iv) / 1000000.0).getSecond().doubleValue();
        this.logger.debug("Created eager instances in " + duration + " ms");
    }
}
