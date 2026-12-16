// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.registry;

import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinitionKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceContext;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.ModuleKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.SingleInstanceFactory;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceFactory;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\r\u0010\u0019\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u001cJ\u001a\u0010\u001d\u001a\u00020\u00162\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u001eH\u0002JH\u0010\u001f\u001a\u00020\u0016\"\u0006\b\u0000\u0010 \u0018\u00012\u0006\u0010!\u001a\u0002H 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0012\b\u0002\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0%2\b\b\u0002\u0010'\u001a\u00020(H\u0081\b¢\u0006\u0002\u0010)J\\\u0010*\u001a\u00020\u0016\"\u0006\b\u0000\u0010 \u0018\u00012\u0006\u0010!\u001a\u0002H 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\u0012\b\u0002\u0010$\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0%2\b\b\u0002\u0010'\u001a\u00020(2\u0006\u0010+\u001a\u00020#2\n\u0010,\u001a\u00060\u0007j\u0002`-H\u0081\b¢\u0006\u0002\u0010.J\u0015\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u000201H\u0000¢\u0006\u0002\b2J-\u00103\u001a\b\u0012\u0004\u0012\u0002H 0%\"\u0004\b\u0000\u0010 2\n\u00104\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u00105\u001a\u000206H\u0000¢\u0006\u0002\b7J\u0018\u00108\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H\u0002J#\u00109\u001a\u00020\u00162\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180;2\u0006\u0010'\u001a\u00020(H\u0000¢\u0006\u0002\b<J1\u0010=\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\n\u00104\u001a\u0006\u0012\u0002\b\u00030&2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020#H\u0000¢\u0006\u0002\b>J=\u0010?\u001a\u0004\u0018\u0001H \"\u0004\b\u0000\u0010 2\b\u0010\"\u001a\u0004\u0018\u00010#2\n\u00104\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010+\u001a\u00020#2\u0006\u00105\u001a\u000206H\u0000¢\u0006\u0004\b@\u0010AJ2\u0010B\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(2\n\u0010C\u001a\u00060\u0007j\u0002`\b2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\t2\b\b\u0002\u0010E\u001a\u00020(H\u0007J\u0006\u0010F\u001a\u00020\u000eJ\u0010\u0010G\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001b\u0010H\u001a\u00020\u00162\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180;H\u0000¢\u0006\u0002\bIR\"\u0010\u0005\u001a\u0016\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR2\u0010\f\u001a&\u0012\u0004\u0012\u00020\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\rj\u0012\u0012\u0004\u0012\u00020\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u0011\u001a\u0016\u0012\b\u0012\u00060\u0007j\u0002`\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006J" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry;", "", "_koin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "(Lorg/koin/core/Koin;)V", "_instances", "", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/IndexKey;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "get_koin", "()Lorg/koin/core/Koin;", "eagerInstances", "Ljava/util/HashMap;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "instances", "", "getInstances", "()Ljava/util/Map;", "addAllEagerInstances", "", "module", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "close", "close$koin_core", "createAllEagerInstances", "createAllEagerInstances$koin_core", "createEagerInstances", "", "declareRootInstance", "T", "instance", "qualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "secondaryTypes", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "allowOverride", "", "(Ljava/lang/Object;Lorg/koin/core/qualifier/Qualifier;Ljava/util/List;Z)V", "declareScopedInstance", "scopeQualifier", "scopeID", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeID;", "(Ljava/lang/Object;Lorg/koin/core/qualifier/Qualifier;Ljava/util/List;ZLorg/koin/core/qualifier/Qualifier;Ljava/lang/String;)V", "dropScopeInstances", "scope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "dropScopeInstances$koin_core", "getAll", "clazz", "instanceContext", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "getAll$koin_core", "loadModule", "loadModules", "modules", "", "loadModules$koin_core", "resolveDefinition", "resolveDefinition$koin_core", "resolveInstance", "resolveInstance$koin_core", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "saveMapping", "mapping", "factory", "logWarning", "size", "unloadModule", "unloadModules", "unloadModules$koin_core", "koin-core" })
@SourceDebugExtension({ "SMAP\nInstanceRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstanceRegistry.kt\norg/koin/core/registry/InstanceRegistry\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n*L\n1#1,196:1\n1855#2,2:197\n1855#2,2:199\n1855#2,2:205\n1855#2,2:214\n1855#2,2:223\n800#2,11:225\n1855#2,2:236\n766#2:240\n857#2,2:241\n766#2:243\n857#2,2:244\n1549#2:246\n1620#2,3:247\n1855#2,2:250\n1855#2,2:252\n37#3,2:201\n215#4,2:203\n215#4,2:238\n112#5,7:207\n112#5,7:216\n*S KotlinDebug\n*F\n+ 1 InstanceRegistry.kt\norg/koin/core/registry/InstanceRegistry\n*L\n47#1:197,2\n54#1:199,2\n91#1:205,2\n129#1:214,2\n148#1:223,2\n155#1:225,11\n155#1:236,2\n167#1:240\n167#1:241,2\n170#1:243\n170#1:244,2\n176#1:246\n176#1:247,3\n180#1:250,2\n184#1:252,2\n60#1:201,2\n66#1:203,2\n159#1:238,2\n121#1:207,7\n144#1:216,7\n*E\n" })
public final class InstanceRegistry
{
    @NotNull
    private final Koin _koin;
    @NotNull
    private final Map<String, InstanceFactory<?>> _instances;
    @NotNull
    private final HashMap<Integer, SingleInstanceFactory<?>> eagerInstances;
    
    public InstanceRegistry(@NotNull final Koin _koin) {
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this._koin = _koin;
        this._instances = KoinPlatformTools.INSTANCE.safeHashMap();
        this.eagerInstances = new HashMap<Integer, SingleInstanceFactory<?>>();
    }
    
    @NotNull
    public final Koin get_koin() {
        return this._koin;
    }
    
    @NotNull
    public final Map<String, InstanceFactory<?>> getInstances() {
        return this._instances;
    }
    
    public final void loadModules$koin_core(@NotNull final Set<Module> modules, final boolean allowOverride) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Iterable $this$forEach$iv = modules;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Module module = (Module)element$iv;
            final int n = 0;
            this.loadModule(module, allowOverride);
            this.addAllEagerInstances(module);
        }
    }
    
    private final void addAllEagerInstances(final Module module) {
        final Iterable $this$forEach$iv = module.getEagerInstances();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SingleInstanceFactory factory = (SingleInstanceFactory)element$iv;
            final int n = 0;
            this.eagerInstances.put(factory.hashCode(), factory);
        }
    }
    
    public final void createAllEagerInstances$koin_core() {
        final Collection<SingleInstanceFactory<?>> values = this.eagerInstances.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        final Collection $this$toTypedArray$iv = values;
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        final SingleInstanceFactory[] original = thisCollection$iv.toArray(new SingleInstanceFactory[0]);
        final ArrayList instances = CollectionsKt__CollectionsKt.arrayListOf((Object[])Arrays.copyOf((T[])original, original.length));
        this.eagerInstances.clear();
        this.createEagerInstances(instances);
    }
    
    private final void loadModule(final Module module, final boolean allowOverride) {
        final Map $this$forEach$iv = module.getMappings();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final String mapping = (String)entry.getKey();
            final InstanceFactory factory = (InstanceFactory)entry.getValue();
            saveMapping$default(this, allowOverride, mapping, factory, false, 8, null);
        }
    }
    
    @KoinInternalApi
    public final void saveMapping(final boolean allowOverride, @NotNull final String mapping, @NotNull final InstanceFactory<?> factory, final boolean logWarning) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (this._instances.containsKey(mapping)) {
            if (!allowOverride) {
                ModuleKt.overrideError(factory, mapping);
            }
            else if (logWarning) {
                this._koin.getLogger().warn("(+) override index '" + mapping + "' -> '" + factory.getBeanDefinition() + '\'');
            }
        }
        this._koin.getLogger().debug("(+) index '" + mapping + "' -> '" + factory.getBeanDefinition() + '\'');
        this._instances.put(mapping, factory);
    }
    
    public static /* synthetic */ void saveMapping$default(final InstanceRegistry instanceRegistry, final boolean allowOverride, final String mapping, final InstanceFactory factory, boolean logWarning, final int n, final Object o) {
        if ((n & 0x8) != 0x0) {
            logWarning = true;
        }
        instanceRegistry.saveMapping(allowOverride, mapping, factory, logWarning);
    }
    
    private final void createEagerInstances(final Collection<? extends SingleInstanceFactory<?>> instances) {
        final InstanceContext defaultContext = new InstanceContext(this._koin.getLogger(), this._koin.getScopeRegistry().getRootScope(), null, 4, null);
        final Iterable $this$forEach$iv = instances;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final SingleInstanceFactory factory = (SingleInstanceFactory)element$iv;
            final int n = 0;
            factory.get(defaultContext);
        }
    }
    
    @Nullable
    public final InstanceFactory<?> resolveDefinition$koin_core(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @NotNull final Qualifier scopeQualifier) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        final String indexKey = BeanDefinitionKt.indexKey(clazz, qualifier, scopeQualifier);
        return this._instances.get(indexKey);
    }
    
    @Nullable
    public final <T> T resolveInstance$koin_core(@Nullable final Qualifier qualifier, @NotNull final KClass<?> clazz, @NotNull final Qualifier scopeQualifier, @NotNull final InstanceContext instanceContext) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Intrinsics.checkNotNullParameter(instanceContext, "instanceContext");
        final InstanceFactory<?> resolveDefinition$koin_core = this.resolveDefinition$koin_core(clazz, qualifier, scopeQualifier);
        Object o = (resolveDefinition$koin_core != null) ? resolveDefinition$koin_core.get(instanceContext) : null;
        if (o == null) {
            o = null;
        }
        return (T)o;
    }
    
    public final void dropScopeInstances$koin_core(@NotNull final Scope scope) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "scope"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this */
        //     8: getfield        xyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry._instances:Ljava/util/Map;
        //    11: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore_2        /* $this$filterIsInstance$iv */
        //    20: iconst_0       
        //    21: istore_3        /* $i$f$filterIsInstance */
        //    22: aload_2         /* $this$filterIsInstance$iv */
        //    23: astore          4
        //    25: new             Ljava/util/ArrayList;
        //    28: dup            
        //    29: invokespecial   java/util/ArrayList.<init>:()V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$filterIsInstanceTo
        //    40: aload           $this$filterIsInstanceTo$iv$iv
        //    42: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    47: astore          7
        //    49: aload           7
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            89
        //    59: aload           7
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          element$iv$iv
        //    68: aload           element$iv$iv
        //    70: instanceof      Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/ScopedInstanceFactory;
        //    73: ifeq            49
        //    76: aload           destination$iv$iv
        //    78: aload           element$iv$iv
        //    80: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    85: pop            
        //    86: goto            49
        //    89: aload           destination$iv$iv
        //    91: checkcast       Ljava/util/List;
        //    94: nop            
        //    95: checkcast       Ljava/lang/Iterable;
        //    98: astore_2       
        //    99: nop            
        //   100: iconst_0       
        //   101: istore_3        /* $i$f$forEach */
        //   102: aload_2         /* $this$forEach$iv */
        //   103: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   108: astore          4
        //   110: aload           4
        //   112: invokeinterface java/util/Iterator.hasNext:()Z
        //   117: ifeq            149
        //   120: aload           4
        //   122: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   127: astore          element$iv
        //   129: aload           element$iv
        //   131: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/ScopedInstanceFactory;
        //   134: astore          factory
        //   136: iconst_0       
        //   137: istore          $i$a$-forEach-InstanceRegistry$dropScopeInstances$1
        //   139: aload           factory
        //   141: aload_1         /* scope */
        //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/ScopedInstanceFactory.drop:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;)V
        //   145: nop            
        //   146: goto            110
        //   149: nop            
        //   150: return         
        //    StackMapTable: 00 04 FF 00 31 00 08 07 00 02 07 01 C5 07 00 88 01 07 00 88 07 00 C7 01 07 00 8E 00 00 27 FF 00 14 00 06 07 00 02 07 01 C5 07 00 88 01 07 00 8E 07 00 04 00 00 26
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void close$koin_core() {
        final Map $this$forEach$iv = this._instances;
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n = 0;
            final InstanceFactory factory = (InstanceFactory)entry.getValue();
            factory.dropAll();
        }
        this._instances.clear();
    }
    
    @NotNull
    public final <T> List<T> getAll$koin_core(@NotNull final KClass<?> clazz, @NotNull final InstanceContext instanceContext) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "clazz"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* instanceContext */
        //     8: ldc_w           "instanceContext"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: getfield        xyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry._instances:Ljava/util/Map;
        //    18: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore_3       
        //    27: nop            
        //    28: iconst_0       
        //    29: istore          $i$f$filter
        //    31: aload_3         /* $this$filter$iv */
        //    32: astore          5
        //    34: new             Ljava/util/ArrayList;
        //    37: dup            
        //    38: invokespecial   java/util/ArrayList.<init>:()V
        //    41: checkcast       Ljava/util/Collection;
        //    44: astore          destination$iv$iv
        //    46: iconst_0       
        //    47: istore          $i$f$filterTo
        //    49: aload           $this$filterTo$iv$iv
        //    51: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    56: astore          8
        //    58: aload           8
        //    60: invokeinterface java/util/Iterator.hasNext:()Z
        //    65: ifeq            121
        //    68: aload           8
        //    70: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    75: astore          element$iv$iv
        //    77: aload           element$iv$iv
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //    82: astore          factory
        //    84: iconst_0       
        //    85: istore          $i$a$-filter-InstanceRegistry$getAll$1
        //    87: aload           factory
        //    89: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory.getBeanDefinition:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //    92: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.getScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //    95: aload_2         /* instanceContext */
        //    96: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext.getScope:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
        //    99: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.getScopeQualifier:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;
        //   102: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   105: ifeq            58
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            58
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/lang/Iterable;
        //   130: astore_3       
        //   131: nop            
        //   132: iconst_0       
        //   133: istore          $i$f$filter
        //   135: aload_3         /* $this$filter$iv */
        //   136: astore          5
        //   138: new             Ljava/util/ArrayList;
        //   141: dup            
        //   142: invokespecial   java/util/ArrayList.<init>:()V
        //   145: checkcast       Ljava/util/Collection;
        //   148: astore          destination$iv$iv
        //   150: iconst_0       
        //   151: istore          $i$f$filterTo
        //   153: aload           $this$filterTo$iv$iv
        //   155: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   160: astore          8
        //   162: aload           8
        //   164: invokeinterface java/util/Iterator.hasNext:()Z
        //   169: ifeq            244
        //   172: aload           8
        //   174: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   179: astore          element$iv$iv
        //   181: aload           element$iv$iv
        //   183: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   186: astore          factory
        //   188: iconst_0       
        //   189: istore          $i$a$-filter-InstanceRegistry$getAll$2
        //   191: aload           factory
        //   193: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory.getBeanDefinition:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   196: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.getPrimaryType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;
        //   199: aload_1         /* clazz */
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   203: ifne            223
        //   206: aload           factory
        //   208: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory.getBeanDefinition:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;
        //   211: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition.getSecondaryTypes:()Ljava/util/List;
        //   214: aload_1         /* clazz */
        //   215: invokeinterface java/util/List.contains:(Ljava/lang/Object;)Z
        //   220: ifeq            227
        //   223: iconst_1       
        //   224: goto            228
        //   227: iconst_0       
        //   228: ifeq            162
        //   231: aload           destination$iv$iv
        //   233: aload           element$iv$iv
        //   235: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   240: pop            
        //   241: goto            162
        //   244: aload           destination$iv$iv
        //   246: checkcast       Ljava/util/List;
        //   249: nop            
        //   250: checkcast       Ljava/lang/Iterable;
        //   253: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.distinct:(Ljava/lang/Iterable;)Ljava/util/List;
        //   256: checkcast       Ljava/lang/Iterable;
        //   259: astore_3       
        //   260: nop            
        //   261: iconst_0       
        //   262: istore          $i$f$map
        //   264: aload_3         /* $this$map$iv */
        //   265: astore          5
        //   267: new             Ljava/util/ArrayList;
        //   270: dup            
        //   271: aload_3         /* $this$map$iv */
        //   272: bipush          10
        //   274: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   277: invokespecial   java/util/ArrayList.<init>:(I)V
        //   280: checkcast       Ljava/util/Collection;
        //   283: astore          destination$iv$iv
        //   285: iconst_0       
        //   286: istore          $i$f$mapTo
        //   288: aload           $this$mapTo$iv$iv
        //   290: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   295: astore          8
        //   297: aload           8
        //   299: invokeinterface java/util/Iterator.hasNext:()Z
        //   304: ifeq            348
        //   307: aload           8
        //   309: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   314: astore          item$iv$iv
        //   316: aload           destination$iv$iv
        //   318: aload           item$iv$iv
        //   320: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;
        //   323: astore          10
        //   325: astore          12
        //   327: iconst_0       
        //   328: istore          $i$a$-map-InstanceRegistry$getAll$3
        //   330: aload           it
        //   332: aload_2         /* instanceContext */
        //   333: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory.get:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;)Ljava/lang/Object;
        //   336: aload           12
        //   338: swap           
        //   339: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   344: pop            
        //   345: goto            297
        //   348: aload           destination$iv$iv
        //   350: checkcast       Ljava/util/List;
        //   353: nop            
        //   354: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass<*>;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;)Ljava/util/List<TT;>;
        //    StackMapTable: 00 09 FF 00 3A 00 09 07 00 02 07 01 AD 07 01 3E 07 00 88 01 07 00 88 07 00 C7 01 07 00 8E 00 00 3E 28 FE 00 3C 07 00 04 07 00 F9 01 03 40 01 F8 00 0F 34 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final void unloadModules$koin_core(@NotNull final Set<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Iterable $this$forEach$iv = modules;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Module it = (Module)element$iv;
            final int n = 0;
            this.unloadModule(it);
        }
    }
    
    private final void unloadModule(final Module module) {
        final Set<String> keySet = module.getMappings().keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        final Iterable $this$forEach$iv = keySet;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final String mapping = (String)element$iv;
            final int n = 0;
            if (this._instances.containsKey(mapping)) {
                final InstanceFactory instanceFactory = this._instances.get(mapping);
                if (instanceFactory != null) {
                    instanceFactory.dropAll();
                }
                this._instances.remove(mapping);
            }
        }
    }
    
    public final int size() {
        return this._instances.size();
    }
}
