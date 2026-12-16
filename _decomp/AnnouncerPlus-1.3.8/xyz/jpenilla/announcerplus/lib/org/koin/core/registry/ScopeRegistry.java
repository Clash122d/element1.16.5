// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.registry;

import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.QualifierKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.Module;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.ScopeAlreadyCreatedException;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.StringQualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\b\u0010\u001a\u001a\u00020\u0018H\u0002J(\u0010\u001b\u001a\u00020\r2\n\u0010\u001c\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u001d\u001a\u00020\u00072\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0001J\u0015\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\rH\u0000¢\u0006\u0002\b!J\u0019\u0010\u001f\u001a\u00020\u00182\n\u0010\u001c\u001a\u00060\u000bj\u0002`\fH\u0000¢\u0006\u0002\b!J\u0016\u0010\"\u001a\u0004\u0018\u00010\r2\n\u0010\u001c\u001a\u00060\u000bj\u0002`\fH\u0001J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%H\u0002J\u0014\u0010&\u001a\u00020\u00182\f\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006)" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry;", "", "_koin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "(Lorg/koin/core/Koin;)V", "_scopeDefinitions", "Ljava/util/HashSet;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashSet;", "_scopes", "", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeID;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "rootScope", "getRootScope$annotations", "()V", "getRootScope", "()Lorg/koin/core/scope/Scope;", "scopeDefinitions", "", "getScopeDefinitions", "()Ljava/util/Set;", "close", "", "close$koin_core", "closeAllScopes", "createScope", "scopeId", "qualifier", "source", "deleteScope", "scope", "deleteScope$koin_core", "getScopeOrNull", "loadModule", "module", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/module/Module;", "loadScopes", "modules", "Companion", "koin-core" })
@SourceDebugExtension({ "SMAP\nScopeRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeRegistry.kt\norg/koin/core/registry/ScopeRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n1#2:115\n1855#3,2:116\n1855#3,2:118\n*S KotlinDebug\n*F\n+ 1 ScopeRegistry.kt\norg/koin/core/registry/ScopeRegistry\n*L\n92#1:116,2\n98#1:118,2\n*E\n" })
public final class ScopeRegistry
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Koin _koin;
    @NotNull
    private final HashSet<Qualifier> _scopeDefinitions;
    @NotNull
    private final Map<String, Scope> _scopes;
    @NotNull
    private final Scope rootScope;
    @NotNull
    private static final String ROOT_SCOPE_ID = "_root_";
    @NotNull
    private static final StringQualifier rootScopeQualifier;
    
    public ScopeRegistry(@NotNull final Koin _koin) {
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this._koin = _koin;
        this._scopeDefinitions = new HashSet<Qualifier>();
        this._scopes = KoinPlatformTools.INSTANCE.safeHashMap();
        this.rootScope = new Scope(ScopeRegistry.rootScopeQualifier, "_root_", true, this._koin);
        this._scopeDefinitions.add(this.rootScope.getScopeQualifier());
        this._scopes.put(this.rootScope.getId(), this.rootScope);
    }
    
    @NotNull
    public final Set<Qualifier> getScopeDefinitions() {
        return this._scopeDefinitions;
    }
    
    @NotNull
    public final Scope getRootScope() {
        return this.rootScope;
    }
    
    @PublishedApi
    @Nullable
    public final Scope getScopeOrNull(@NotNull final String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        return this._scopes.get(scopeId);
    }
    
    @PublishedApi
    @NotNull
    public final Scope createScope(@NotNull final String scopeId, @NotNull final Qualifier qualifier, @Nullable final Object source) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        Intrinsics.checkNotNullParameter(qualifier, "qualifier");
        this._koin.getLogger().debug("| (+) Scope - id:'" + scopeId + "' q:'" + qualifier + '\'');
        if (!this._scopeDefinitions.contains(qualifier)) {
            this._koin.getLogger().debug("| Scope '" + qualifier + "' not defined. Creating it ...");
            this._scopeDefinitions.add(qualifier);
        }
        if (this._scopes.containsKey(scopeId)) {
            throw new ScopeAlreadyCreatedException("Scope with id '" + scopeId + "' is already created");
        }
        final Scope scope = new Scope(qualifier, scopeId, false, this._koin, 4, null);
        if (source != null) {
            final Object it = source;
            final int n = 0;
            this._koin.getLogger().debug("|- Scope source set id:'" + scopeId + "' -> " + source);
            scope.set_source(source);
        }
        scope.linkTo(this.rootScope);
        this._scopes.put(scopeId, scope);
        return scope;
    }
    
    public final void deleteScope$koin_core(@NotNull final String scopeId) {
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        final Scope scope = this._scopes.get(scopeId);
        if (scope != null) {
            final Scope it = scope;
            final int n = 0;
            this.deleteScope$koin_core(it);
        }
    }
    
    public final void deleteScope$koin_core(@NotNull final Scope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this._koin.getInstanceRegistry().dropScopeInstances$koin_core(scope);
        this._scopes.remove(scope.getId());
    }
    
    public final void close$koin_core() {
        this.closeAllScopes();
        this._scopes.clear();
        this._scopeDefinitions.clear();
    }
    
    private final void closeAllScopes() {
        final Iterable $this$forEach$iv = CollectionsKt___CollectionsKt.toList((Iterable<?>)this._scopes.values());
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Scope scope = (Scope)element$iv;
            final int n = 0;
            scope.close();
        }
    }
    
    public final void loadScopes(@NotNull final Set<Module> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        final Iterable $this$forEach$iv = modules;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Module it = (Module)element$iv;
            final int n = 0;
            this.loadModule(it);
        }
    }
    
    private final void loadModule(final Module module) {
        this._scopeDefinitions.addAll((Collection<?>)module.getScopes());
    }
    
    public static final /* synthetic */ StringQualifier access$getRootScopeQualifier$cp() {
        return ScopeRegistry.rootScopeQualifier;
    }
    
    static {
        Companion = new Companion(null);
        rootScopeQualifier = QualifierKt._q("_root_");
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/ScopeRegistry$Companion;", "", "()V", "ROOT_SCOPE_ID", "", "rootScopeQualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/StringQualifier;", "getRootScopeQualifier$annotations", "getRootScopeQualifier", "()Lorg/koin/core/qualifier/StringQualifier;", "koin-core" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final StringQualifier getRootScopeQualifier() {
            return ScopeRegistry.access$getRootScopeQualifier$cp();
        }
    }
}
