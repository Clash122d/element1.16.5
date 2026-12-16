// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.module;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.ScopedInstanceFactory;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.FactoryInstanceFactory;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.ScopeRegistry;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.BeanDefinition;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.definition.Kind;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.SingleInstanceFactory;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.DefinitionOverrideException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042)\b\b\u0010\u0005\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00020\u0006j\b\u0012\u0004\u0012\u0002H\u0002`\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0087\b\u00f8\u0001\u0000\u001aY\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042)\b\b\u0010\u0005\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00020\u0006j\b\u0012\u0004\u0012\u0002H\u0002`\t¢\u0006\u0002\b\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0087\b\u00f8\u0001\u0000\u001a[\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000f\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042)\b\b\u0010\u0005\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00020\u0006j\b\u0012\u0004\u0012\u0002H\u0002`\t¢\u0006\u0002\b\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0087\b\u00f8\u0001\u0000\u001a\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u001a \u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00182\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001bH\u0001\u001a!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014*\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010\u001d\u001a\u00020\u0012H\u0086\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001e" }, d2 = { "_factoryInstanceFactory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/FactoryInstanceFactory;", "T", "qualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "definition", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Definition;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "scopeQualifier", "_scopedInstanceFactory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/ScopedInstanceFactory;", "_singleInstanceFactory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/SingleInstanceFactory;", "flatten", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "modules", "", "overrideError", "", "factory", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceFactory;", "mapping", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/IndexKey;", "plus", "module", "koin-core" })
@SourceDebugExtension({ "SMAP\nModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Module.kt\norg/koin/core/module/ModuleKt\n+ 2 BeanDefinition.kt\norg/koin/core/definition/BeanDefinitionKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,247:1\n105#2,14:248\n105#2,14:262\n105#2,14:276\n1#3:290\n1855#4,2:291\n*S KotlinDebug\n*F\n+ 1 Module.kt\norg/koin/core/module/ModuleKt\n*L\n205#1:248,14\n215#1:262,14\n225#1:276,14\n240#1:291,2\n*E\n" })
public final class ModuleKt
{
    @PublishedApi
    public static final void overrideError(@NotNull final InstanceFactory<?> factory, @NotNull final String mapping) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        throw new DefinitionOverrideException("Already existing definition for " + factory.getBeanDefinition() + " at " + mapping);
    }
    
    @NotNull
    public static final List<Module> plus(@NotNull final List<Module> $this$plus, @NotNull final Module module) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        return CollectionsKt___CollectionsKt.plus((Collection<? extends Module>)$this$plus, (Iterable<? extends Module>)CollectionsKt__CollectionsJVMKt.listOf(module));
    }
    
    @NotNull
    public static final Set<Module> flatten(@NotNull final List<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Set $this$flatten_u24lambda_u241 = new LinkedHashSet();
        final int n = 0;
        flatten$flat(modules, $this$flatten_u24lambda_u241);
        return $this$flatten_u24lambda_u241;
    }
    
    private static final void flatten$flat(final List<Module> modules, final Set<Module> newModules) {
        final Iterable $this$forEach$iv = modules;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Module it = (Module)element$iv;
            final int n = 0;
            newModules.add(it);
            flatten$flat(it.getIncludedModules(), newModules);
        }
    }
}
