// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.module;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.FactoryInstanceFactory;
import java.util.Map;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinitionKt;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.Kind;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.ScopeRegistry;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.KoinDefinition;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.TypeQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.org.koin.dsl.ScopeDSL;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceFactory;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.SingleInstanceFactory;
import java.util.HashSet;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@KoinDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002JQ\u0010*\u001a\b\u0012\u0004\u0012\u0002H,0+\"\u0006\b\u0000\u0010,\u0018\u00012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%2)\b\b\u0010.\u001a#\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002H,0/j\b\u0012\u0004\u0012\u0002H,`2¢\u0006\u0002\b3H\u0086\b\u00f8\u0001\u0000JY\u0010*\u001a\b\u0012\u0004\u0012\u0002H,0+\"\u0006\b\u0000\u0010,\u0018\u00012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%2)\b\b\u0010.\u001a#\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002H,0/j\b\u0012\u0004\u0012\u0002H,`2¢\u0006\u0002\b32\u0006\u00104\u001a\u00020%H\u0081\b\u00f8\u0001\u0000J\b\u00105\u001a\u000206H\u0016J\u001f\u00107\u001a\u0002082\u0012\u00109\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000:\"\u00020\u0000¢\u0006\u0002\u0010;J\u0014\u00107\u001a\u0002082\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00000<J\u0014\u0010=\u001a\u0002082\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0007J\u0014\u0010?\u001a\u0002082\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0007J\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00000A2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00000AH\u0086\u0002J\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00000A2\u0006\u00109\u001a\u00020\u0000H\u0086\u0002J\u0014\u0010C\u001a\u0002082\n\u0010>\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0007J \u0010D\u001a\u0002082\n\u0010E\u001a\u00060\u0013j\u0002`\u001e2\n\u0010*\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0001J)\u0010F\u001a\u0002082\u0006\u0010-\u001a\u00020%2\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u0002080H¢\u0006\u0002\b3H\u0007J-\u0010F\u001a\u000208\"\u0006\b\u0000\u0010,\u0018\u00012\u0017\u0010G\u001a\u0013\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u0002080H¢\u0006\u0002\b3H\u0087\b\u00f8\u0001\u0000J[\u0010J\u001a\b\u0012\u0004\u0012\u0002H,0+\"\u0006\b\u0000\u0010,\u0018\u00012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010K\u001a\u00020\u00032)\b\b\u0010.\u001a#\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002H,0/j\b\u0012\u0004\u0012\u0002H,`2¢\u0006\u0002\b3H\u0086\b\u00f8\u0001\u0000R\u001c\u0010\u0002\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bRT\u0010\r\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b`\f2\u001e\u0010\t\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\nj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b`\f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\bRH\u0010\u001c\u001a.\u0012\b\u0012\u00060\u0013j\u0002`\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001dj\u0016\u0012\b\u0012\u00060\u0013j\u0002`\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f` 8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010#R,\u0010$\u001a\u0012\u0012\u0004\u0012\u00020%0\nj\b\u0012\u0004\u0012\u00020%`\f8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006L" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "", "_createdAtStart", "", "(Z)V", "get_createdAtStart$annotations", "()V", "get_createdAtStart", "()Z", "<set-?>", "Ljava/util/HashSet;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashSet;", "eagerInstances", "getEagerInstances", "()Ljava/util/HashSet;", "setEagerInstances$koin_core", "(Ljava/util/HashSet;)V", "id", "", "getId", "()Ljava/lang/String;", "includedModules", "", "getIncludedModules$annotations", "getIncludedModules", "()Ljava/util/List;", "isLoaded", "mappings", "Ljava/util/HashMap;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/IndexKey;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "getMappings$annotations", "getMappings", "()Ljava/util/HashMap;", "scopes", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "getScopes$annotations", "getScopes", "equals", "other", "factory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/KoinDefinition;", "T", "qualifier", "definition", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Definition;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "scopeQualifier", "hashCode", "", "includes", "", "module", "", "([Lorg/koin/core/module/Module;)V", "", "indexPrimaryType", "instanceFactory", "indexSecondaryTypes", "plus", "", "modules", "prepareForCreationAtStart", "saveMapping", "mapping", "scope", "scopeSet", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/org/koin/dsl/ScopeDSL;", "single", "createdAtStart", "koin-core" })
@SourceDebugExtension({ "SMAP\nModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Module.kt\norg/koin/core/module/Module\n+ 2 Module.kt\norg/koin/core/module/ModuleKt\n+ 3 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n160#1:271\n161#1,2:288\n160#1:290\n161#1,2:293\n200#2,6:248\n206#2:268\n215#2:272\n216#2:287\n215#2,2:291\n215#2:295\n216#2:310\n215#2,2:311\n105#3,14:254\n105#3,14:273\n105#3,14:296\n1855#4,2:269\n*S KotlinDebug\n*F\n+ 1 Module.kt\norg/koin/core/module/Module\n*L\n151#1:271\n151#1:288,2\n151#1:290\n151#1:293,2\n108#1:248,6\n108#1:268\n151#1:272\n151#1:287\n151#1:291,2\n160#1:295\n160#1:310\n160#1:311,2\n108#1:254,14\n151#1:273,14\n160#1:296,14\n126#1:269,2\n*E\n" })
public final class Module
{
    private final boolean _createdAtStart;
    @NotNull
    private final String id;
    @NotNull
    private HashSet<SingleInstanceFactory<?>> eagerInstances;
    @NotNull
    private final HashMap<String, InstanceFactory<?>> mappings;
    @NotNull
    private final HashSet<Qualifier> scopes;
    @NotNull
    private final List<Module> includedModules;
    
    public Module(final boolean _createdAtStart) {
        this._createdAtStart = _createdAtStart;
        this.id = KoinPlatformTools.INSTANCE.generateId();
        this.eagerInstances = new HashSet<SingleInstanceFactory<?>>();
        this.mappings = new HashMap<String, InstanceFactory<?>>();
        this.scopes = new HashSet<Qualifier>();
        this.includedModules = new ArrayList<Module>();
    }
    
    public final boolean get_createdAtStart() {
        return this._createdAtStart;
    }
    
    @NotNull
    public final String getId() {
        return this.id;
    }
    
    @NotNull
    public final HashSet<SingleInstanceFactory<?>> getEagerInstances() {
        return this.eagerInstances;
    }
    
    public final void setEagerInstances$koin_core(@NotNull final HashSet<SingleInstanceFactory<?>> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.eagerInstances = <set-?>;
    }
    
    @NotNull
    public final HashMap<String, InstanceFactory<?>> getMappings() {
        return this.mappings;
    }
    
    public final boolean isLoaded() {
        return this.mappings.size() > 0;
    }
    
    @NotNull
    public final HashSet<Qualifier> getScopes() {
        return this.scopes;
    }
    
    @NotNull
    public final List<Module> getIncludedModules() {
        return this.includedModules;
    }
    
    public final void includes(@NotNull final Module... module) {
        Intrinsics.checkNotNullParameter(module, "module");
        CollectionsKt__MutableCollectionsKt.addAll(this.includedModules, module);
    }
    
    public final void includes(@NotNull final Collection<Module> module) {
        Intrinsics.checkNotNullParameter(module, "module");
        CollectionsKt__MutableCollectionsKt.addAll((Collection<? super Object>)this.includedModules, (Iterable<?>)module);
    }
    
    @KoinDslMarker
    public final void scope(@NotNull final Qualifier qualifier, @NotNull final Function1<? super ScopeDSL, Unit> scopeSet) {
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        Intrinsics.checkNotNullParameter(scopeSet, "scopeSet");
        scopeSet.invoke(new ScopeDSL(qualifier, this));
        this.scopes.add(qualifier);
    }
    
    @KoinInternalApi
    public final void indexPrimaryType(@NotNull final InstanceFactory<?> instanceFactory) {
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        final BeanDefinition def = instanceFactory.getBeanDefinition();
        final String mapping = BeanDefinitionKt.indexKey(def.getPrimaryType(), def.getQualifier(), def.getScopeQualifier());
        this.saveMapping(mapping, instanceFactory);
    }
    
    @KoinInternalApi
    public final void indexSecondaryTypes(@NotNull final InstanceFactory<?> instanceFactory) {
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        final BeanDefinition def = instanceFactory.getBeanDefinition();
        final Iterable $this$forEach$iv = def.getSecondaryTypes();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final KClass clazz = (KClass)element$iv;
            final int n = 0;
            final String mapping = BeanDefinitionKt.indexKey(clazz, def.getQualifier(), def.getScopeQualifier());
            this.saveMapping(mapping, instanceFactory);
        }
    }
    
    @KoinInternalApi
    public final void prepareForCreationAtStart(@NotNull final SingleInstanceFactory<?> instanceFactory) {
        Intrinsics.checkNotNullParameter(instanceFactory, "instanceFactory");
        this.eagerInstances.add(instanceFactory);
    }
    
    @PublishedApi
    public final void saveMapping(@NotNull final String mapping, @NotNull final InstanceFactory<?> factory) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.mappings.put(mapping, factory);
    }
    
    @NotNull
    public final List<Module> plus(@NotNull final Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return CollectionsKt__CollectionsKt.listOf(new Module[] { this, module });
    }
    
    @NotNull
    public final List<Module> plus(@NotNull final List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        return CollectionsKt___CollectionsKt.plus((Collection<? extends Module>)CollectionsKt__CollectionsJVMKt.listOf(this), (Iterable<? extends Module>)modules);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final Module module = (Module)other;
        return Intrinsics.areEqual(this.id, ((Module)other).id);
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    public Module() {
        this(false, 1, null);
    }
}
