// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.scope;

import xyz.jpenilla.announcerplus.lib.org.koin.core.error.MissingPropertyException;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import xyz.jpenilla.announcerplus.lib.org.koin.core.instance.InstanceContext;
import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTimeTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Level;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.NoBeanDefFoundException;
import xyz.jpenilla.announcerplus.lib.org.koin.core.error.ClosedScopeException;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.koin.core.logger.Logger;
import xyz.jpenilla.announcerplus.lib.org.koin.core.annotation.KoinInternalApi;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.ArrayDeque;
import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinDslMarker;

@KoinDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0006\u00100\u001a\u000201J\u001b\u00102\u001a\u0002012\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u000004H\u0000¢\u0006\u0002\b5JH\u00106\u001a\u000201\"\u0006\b\u0000\u00107\u0018\u00012\u0006\u00108\u001a\u0002H72\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\u0012\b\u0002\u0010:\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030;042\b\b\u0002\u0010<\u001a\u00020\tH\u0086\b¢\u0006\u0002\u0010=JA\u0010>\u001a\u0004\u0018\u0001H7\"\u0004\b\u0000\u001072\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;2\b\u00109\u001a\u0004\u0018\u00010\u00042\u0014\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0002¢\u0006\u0002\u0010CJA\u0010D\u001a\u0002H7\"\u0004\b\u0000\u001072\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`B¢\u0006\u0002\u0010CJA\u0010D\u001a\u0002H7\"\n\b\u0000\u00107\u0018\u0001*\u00020\u00012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\u0016\b\n\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010EJ\u001b\u0010F\u001a\b\u0012\u0004\u0012\u0002H704\"\n\b\u0000\u00107\u0018\u0001*\u00020\u0001H\u0086\bJ\u001e\u0010F\u001a\b\u0012\u0004\u0012\u0002H704\"\u0004\b\u0000\u001072\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;J!\u0010G\u001a\u0004\u0018\u0001H7\"\u0004\b\u0000\u001072\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;H\u0002¢\u0006\u0002\u0010HJ\u0006\u0010I\u001a\u00020\u000bJC\u0010J\u001a\u0004\u0018\u0001H7\"\u0004\b\u0000\u001072\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;2\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`B¢\u0006\u0002\u0010CJC\u0010J\u001a\u0004\u0018\u0001H7\"\n\b\u0000\u00107\u0018\u0001*\u00020\u00012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\u0016\b\n\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010EJ\u001d\u0010K\u001a\u0002H7\"\b\b\u0000\u00107*\u00020\u00012\u0006\u0010L\u001a\u00020\u0006¢\u0006\u0002\u0010MJ%\u0010K\u001a\u0002H7\"\b\b\u0000\u00107*\u00020\u00012\u0006\u0010L\u001a\u00020\u00062\u0006\u0010N\u001a\u0002H7¢\u0006\u0002\u0010OJ\u001f\u0010P\u001a\u0004\u0018\u0001H7\"\b\b\u0000\u00107*\u00020\u00012\u0006\u0010L\u001a\u00020\u0006¢\u0006\u0002\u0010MJ\u0012\u0010Q\u001a\u00020\u00002\n\u0010R\u001a\u00060\u0006j\u0002`\u0007J\u001c\u0010S\u001a\u0004\u0018\u0001H7\"\n\b\u0000\u00107\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0002\u0010!JL\u0010T\u001a\b\u0012\u0004\u0012\u0002H70U\"\n\b\u0000\u00107\u0018\u0001*\u00020\u00012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010V\u001a\u00020W2\u0016\b\n\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0086\b\u00f8\u0001\u0000JN\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H70U\"\n\b\u0000\u00107\u0018\u0001*\u00020\u00012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010V\u001a\u00020W2\u0016\b\n\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0086\b\u00f8\u0001\u0000J\u0006\u0010Y\u001a\u00020\tJ\u001f\u0010Z\u001a\u0002012\u0012\u0010[\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\\\"\u00020\u0000¢\u0006\u0002\u0010]J\u000e\u0010^\u001a\u0002012\u0006\u0010_\u001a\u00020\u000fJ?\u0010`\u001a\u0002H7\"\u0004\b\u0000\u001072\b\u00109\u001a\u0004\u0018\u00010\u00042\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;2\u0014\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0002¢\u0006\u0002\u0010bJL\u0010c\u001a\u0004\b\u0002H7\"\u0004\b\u0000\u001072\b\u00109\u001a\u0004\u0018\u00010\u00042\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;2\u0006\u0010d\u001a\u00020e2\u0014\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0018\u00010Aj\u0004\u0018\u0001`BH\u0002\u00f8\u0001\u0001¢\u0006\u0002\u0010fJ\u001e\u0010g\u001a\u00020h2\b\u00109\u001a\u0004\u0018\u00010\u00042\n\u0010?\u001a\u0006\u0012\u0002\b\u00030;H\u0002J\b\u0010i\u001a\u00020\u0006H\u0016J\u001f\u0010j\u001a\u0002012\u0012\u0010[\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\\\"\u00020\u0000¢\u0006\u0002\u0010]R\u001e\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R8\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0017j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018`\u001a8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u001c\u0010\u001dR&\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010&R\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00000\u000ej\b\u0012\u0004\u0012\u00020\u0000`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b9¨\u0006k" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/Lockable;", "scopeQualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "id", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeID;", "isRoot", "", "_koin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "(Lorg/koin/core/qualifier/Qualifier;Ljava/lang/String;ZLorg/koin/core/Koin;)V", "_callbacks", "Ljava/util/ArrayList;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/ScopeCallback;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ArrayList;", "_closed", "get_koin$annotations", "()V", "get_koin", "()Lorg/koin/core/Koin;", "_parameterStackLocal", "Ljava/lang/ThreadLocal;", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/ArrayDeque;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/mp/ThreadLocal;", "get_parameterStackLocal$annotations", "get_parameterStackLocal", "()Ljava/lang/ThreadLocal;", "_source", "get_source$annotations", "get_source", "()Ljava/lang/Object;", "set_source", "(Ljava/lang/Object;)V", "closed", "getClosed", "()Z", "getId", "()Ljava/lang/String;", "linkedScopes", "logger", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;", "getLogger", "()Lorg/koin/core/logger/Logger;", "getScopeQualifier", "()Lorg/koin/core/qualifier/Qualifier;", "close", "", "create", "links", "", "create$koin_core", "declare", "T", "instance", "qualifier", "secondaryTypes", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "allowOverride", "(Ljava/lang/Object;Lorg/koin/core/qualifier/Qualifier;Ljava/util/List;Z)V", "findInOtherScope", "clazz", "parameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersDefinition;", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "get", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getAll", "getFromSource", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "getKoin", "getOrNull", "getProperty", "key", "(Ljava/lang/String;)Ljava/lang/Object;", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "getPropertyOrNull", "getScope", "scopeID", "getSource", "inject", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "mode", "Lxyz/jpenilla/announcerplus/lib/kotlin/LazyThreadSafetyMode;", "injectOrNull", "isNotClosed", "linkTo", "scopes", "", "([Lorg/koin/core/scope/Scope;)V", "registerCallback", "callback", "resolveInstance", "parameterDef", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "resolveValue", "instanceContext", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/instance/InstanceContext;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "throwDefinitionNotFound", "", "toString", "unlink", "koin-core" })
@SourceDebugExtension({ "SMAP\nScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scope.kt\norg/koin/core/scope/Scope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1#2:408\n1360#3:409\n1446#3,5:410\n*S KotlinDebug\n*F\n+ 1 Scope.kt\norg/koin/core/scope/Scope\n*L\n366#1:409\n366#1:410,5\n*E\n" })
public final class Scope
{
    @NotNull
    private final Qualifier scopeQualifier;
    @NotNull
    private final String id;
    private final boolean isRoot;
    @NotNull
    private final Koin _koin;
    @NotNull
    private final ArrayList<Scope> linkedScopes;
    @Nullable
    private Object _source;
    @NotNull
    private final ArrayList<ScopeCallback> _callbacks;
    @NotNull
    private final ThreadLocal<ArrayDeque<ParametersHolder>> _parameterStackLocal;
    private boolean _closed;
    
    public Scope(@NotNull final Qualifier scopeQualifier, @NotNull final String id, final boolean isRoot, @NotNull final Koin _koin) {
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(_koin, "_koin");
        this.scopeQualifier = scopeQualifier;
        this.id = id;
        this.isRoot = isRoot;
        this._koin = _koin;
        this.linkedScopes = new ArrayList<Scope>();
        this._callbacks = new ArrayList<ScopeCallback>();
        this._parameterStackLocal = new ThreadLocal<ArrayDeque<ParametersHolder>>();
    }
    
    @NotNull
    public final Qualifier getScopeQualifier() {
        return this.scopeQualifier;
    }
    
    @NotNull
    public final String getId() {
        return this.id;
    }
    
    public final boolean isRoot() {
        return this.isRoot;
    }
    
    @NotNull
    public final Koin get_koin() {
        return this._koin;
    }
    
    @Nullable
    public final Object get_source() {
        return this._source;
    }
    
    public final void set_source(@Nullable final Object <set-?>) {
        this._source = <set-?>;
    }
    
    public final boolean getClosed() {
        return this._closed;
    }
    
    public final boolean isNotClosed() {
        return !this.getClosed();
    }
    
    @NotNull
    public final ThreadLocal<ArrayDeque<ParametersHolder>> get_parameterStackLocal() {
        return this._parameterStackLocal;
    }
    
    @NotNull
    public final Logger getLogger() {
        return this._koin.getLogger();
    }
    
    public final void create$koin_core(@NotNull final List<Scope> links) {
        Intrinsics.checkNotNullParameter(links, "links");
        this.linkedScopes.addAll(links);
    }
    
    public final void linkTo(@NotNull final Scope... scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (!this.isRoot) {
            CollectionsKt__MutableCollectionsKt.addAll(this.linkedScopes, scopes);
            return;
        }
        throw new IllegalStateException("Can't add scope link to a root scope".toString());
    }
    
    public final void unlink(@NotNull final Scope... scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        if (!this.isRoot) {
            CollectionsKt__MutableCollectionsKt.removeAll(this.linkedScopes, scopes);
            return;
        }
        throw new IllegalStateException("Can't remove scope link to a root scope".toString());
    }
    
    @Nullable
    public final <T> T getOrNull(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object value;
        try {
            value = this.get(clazz, qualifier, parameters);
        }
        catch (final ClosedScopeException e) {
            this._koin.getLogger().debug("* Scope closed - no instance found for " + KClassExtKt.getFullName(clazz) + " on scope " + this);
            value = null;
        }
        catch (final NoBeanDefFoundException e2) {
            this._koin.getLogger().debug("* No instance found for type '" + KClassExtKt.getFullName(clazz) + "' on scope '" + this + '\'');
            value = null;
        }
        return (T)value;
    }
    
    public final <T> T get(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object resolveInstance;
        if (this._koin.getLogger().isAt(Level.DEBUG)) {
            String string = null;
            Label_0067: {
                if (qualifier != null) {
                    final Qualifier it = qualifier;
                    final int n = 0;
                    if ((string = " with qualifier '" + qualifier + '\'') != null) {
                        break Label_0067;
                    }
                }
                string = "";
            }
            final String qualifierString = string;
            final String scopeId = this.isRoot ? "" : ("- scope:'" + this.id);
            this._koin.getLogger().display(Level.DEBUG, "|- '" + KClassExtKt.getFullName(clazz) + '\'' + qualifierString + ' ' + scopeId + "...");
            final long start = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final Object instance = this.resolveInstance(qualifier, clazz, parameters);
            final long stop = KoinPlatformTimeTools.INSTANCE.getTimeInNanoSeconds();
            final double duration = (stop - start) / 1000000.0;
            this._koin.getLogger().display(Level.DEBUG, "|- '" + KClassExtKt.getFullName(clazz) + "' in " + duration + " ms");
            resolveInstance = instance;
        }
        else {
            resolveInstance = this.resolveInstance(qualifier, clazz, parameters);
        }
        return (T)resolveInstance;
    }
    
    private final <T> T resolveInstance(final Qualifier qualifier, final KClass<?> clazz, final Function0<? extends ParametersHolder> parameterDef) {
        if (this._closed) {
            throw new ClosedScopeException("Scope '" + this.id + "' is closed");
        }
        final ParametersHolder parameters = (parameterDef != null) ? ((ParametersHolder)parameterDef.invoke()) : null;
        ArrayDeque localDeque = null;
        if (parameters != null) {
            this._koin.getLogger().log(Level.DEBUG, (Function0<String>)new Scope$resolveInstance.Scope$resolveInstance$1(parameters));
            ArrayDeque arrayDeque;
            if ((arrayDeque = this._parameterStackLocal.get()) == null) {
                final ArrayDeque arrayDeque2 = new ArrayDeque();
                final ThreadLocal<ArrayDeque<ParametersHolder>> parameterStackLocal = this._parameterStackLocal;
                final ArrayDeque p0 = arrayDeque2;
                final int n = 0;
                parameterStackLocal.set(p0);
                arrayDeque = arrayDeque2;
            }
            localDeque = arrayDeque;
            localDeque.addFirst(parameters);
        }
        final InstanceContext instanceContext = new InstanceContext(this._koin.getLogger(), this, parameters);
        final Object value = this.resolveValue(qualifier, clazz, instanceContext, parameterDef);
        if (localDeque != null) {
            this._koin.getLogger().debug("| << parameters");
            localDeque.removeFirstOrNull();
        }
        return (T)value;
    }
    
    private final <T> T resolveValue(final Qualifier qualifier, final KClass<?> clazz, final InstanceContext instanceContext, final Function0<? extends ParametersHolder> parameterDef) {
        Object o;
        if ((o = this._koin.getInstanceRegistry().resolveInstance$koin_core(qualifier, clazz, this.scopeQualifier, instanceContext)) == null) {
            final Scope $this$resolveValue_u24lambda_u241 = this;
            final int n = 0;
            $this$resolveValue_u24lambda_u241._koin.getLogger().debug("|- ? t:'" + KClassExtKt.getFullName(clazz) + "' - q:'" + qualifier + "' look in injected parameters");
            final ArrayDeque arrayDeque = $this$resolveValue_u24lambda_u241._parameterStackLocal.get();
            Object orNull = null;
            Label_0115: {
                if (arrayDeque != null) {
                    final ParametersHolder parametersHolder = (ParametersHolder)arrayDeque.firstOrNull();
                    if (parametersHolder != null) {
                        o = (orNull = parametersHolder.getOrNull(clazz));
                        break Label_0115;
                    }
                }
                o = (orNull = null);
            }
            if (orNull == null) {
                final Scope $this$resolveValue_u24lambda_u242 = this;
                final int n2 = 0;
                Object o2;
                if (!$this$resolveValue_u24lambda_u242.isRoot) {
                    $this$resolveValue_u24lambda_u242._koin.getLogger().debug("|- ? t:'" + KClassExtKt.getFullName(clazz) + "' - q:'" + qualifier + "' look at scope source");
                    final Object source2 = $this$resolveValue_u24lambda_u242._source;
                    if (source2 != null) {
                        final Object source = source2;
                        final int n3 = 0;
                        if (clazz.isInstance(source) && qualifier == null) {
                            if ((o2 = (o = $this$resolveValue_u24lambda_u242._source)) == null) {
                                o = (o2 = null);
                            }
                        }
                        else {
                            o = (o2 = null);
                        }
                    }
                    else {
                        o = (o2 = null);
                    }
                }
                else {
                    o = (o2 = null);
                }
                if (o2 == null) {
                    final Scope $this$resolveValue_u24lambda_u243 = this;
                    final int n4 = 0;
                    $this$resolveValue_u24lambda_u243._koin.getLogger().debug("|- ? t:'" + KClassExtKt.getFullName(clazz) + "' - q:'" + qualifier + "' look in other scopes");
                    if ((o = $this$resolveValue_u24lambda_u243.findInOtherScope(clazz, qualifier, parameterDef)) == null) {
                        final Scope $this$resolveValue_u24lambda_u244 = this;
                        final int n5 = 0;
                        if (parameterDef != null) {
                            $this$resolveValue_u24lambda_u244._parameterStackLocal.remove();
                            $this$resolveValue_u24lambda_u244._koin.getLogger().debug("|- << parameters");
                        }
                        $this$resolveValue_u24lambda_u244.throwDefinitionNotFound(qualifier, clazz);
                        throw new KotlinNothingValueException();
                    }
                }
            }
        }
        return (T)o;
    }
    
    private final <T> T getFromSource(final KClass<?> clazz) {
        Object source;
        if (clazz.isInstance(this._source)) {
            if ((source = this._source) == null) {
                source = null;
            }
        }
        else {
            source = null;
        }
        return (T)source;
    }
    
    private final <T> T findInOtherScope(final KClass<?> clazz, final Qualifier qualifier, final Function0<? extends ParametersHolder> parameters) {
        Object instance = null;
        for (final Scope scope : this.linkedScopes) {
            instance = scope.getOrNull(clazz, qualifier, parameters);
            if (instance != null) {
                break;
            }
        }
        return (T)instance;
    }
    
    private final Void throwDefinitionNotFound(final Qualifier qualifier, final KClass<?> clazz) {
        String string = null;
        Label_0044: {
            if (qualifier != null) {
                final Qualifier it = qualifier;
                final int n = 0;
                if ((string = " and qualifier '" + qualifier + '\'') != null) {
                    break Label_0044;
                }
            }
            string = "";
        }
        final String qualifierString = string;
        throw new NoBeanDefFoundException("No definition found for type '" + KClassExtKt.getFullName(clazz) + '\'' + qualifierString + ". Check your Modules configuration and add missing type and/or qualifier!");
    }
    
    @NotNull
    public final Koin getKoin() {
        return this._koin;
    }
    
    @NotNull
    public final Scope getScope(@NotNull final String scopeID) {
        Intrinsics.checkNotNullParameter(scopeID, "scopeID");
        return this.getKoin().getScope(scopeID);
    }
    
    public final void registerCallback(@NotNull final ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this._callbacks.add(callback);
    }
    
    @NotNull
    public final <T> List<T> getAll(@NotNull final KClass<?> clazz) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "clazz"
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: new             Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;
        //    10: dup            
        //    11: aload_0         /* this */
        //    12: getfield        xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope._koin:Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getLogger:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;
        //    18: aload_0         /* this */
        //    19: aconst_null    
        //    20: iconst_4       
        //    21: aconst_null    
        //    22: invokespecial   xyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext.<init>:(Lxyz/jpenilla/announcerplus/lib/org/koin/core/logger/Logger;Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;ILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    25: astore_2        /* context */
        //    26: aload_0         /* this */
        //    27: getfield        xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope._koin:Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/Koin.getInstanceRegistry:()Lxyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry;
        //    33: aload_1         /* clazz */
        //    34: aload_2         /* context */
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/registry/InstanceRegistry.getAll$koin_core:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;Lxyz/jpenilla/announcerplus/lib/org/koin/core/instance/InstanceContext;)Ljava/util/List;
        //    38: checkcast       Ljava/util/Collection;
        //    41: aload_0         /* this */
        //    42: getfield        xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.linkedScopes:Ljava/util/ArrayList;
        //    45: checkcast       Ljava/lang/Iterable;
        //    48: astore_3       
        //    49: astore          12
        //    51: iconst_0       
        //    52: istore          $i$f$flatMap
        //    54: aload_3         /* $this$flatMap$iv */
        //    55: astore          5
        //    57: new             Ljava/util/ArrayList;
        //    60: dup            
        //    61: invokespecial   java/util/ArrayList.<init>:()V
        //    64: checkcast       Ljava/util/Collection;
        //    67: astore          destination$iv$iv
        //    69: iconst_0       
        //    70: istore          $i$f$flatMapTo
        //    72: aload           $this$flatMapTo$iv$iv
        //    74: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    79: astore          8
        //    81: aload           8
        //    83: invokeinterface java/util/Iterator.hasNext:()Z
        //    88: ifeq            132
        //    91: aload           8
        //    93: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    98: astore          element$iv$iv
        //   100: aload           element$iv$iv
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;
        //   105: astore          scope
        //   107: iconst_0       
        //   108: istore          $i$a$-flatMap-Scope$getAll$1
        //   110: aload           scope
        //   112: aload_1         /* clazz */
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope.getAll:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;)Ljava/util/List;
        //   116: checkcast       Ljava/lang/Iterable;
        //   119: astore          list$iv$iv
        //   121: aload           destination$iv$iv
        //   123: aload           list$iv$iv
        //   125: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   128: pop            
        //   129: goto            81
        //   132: aload           destination$iv$iv
        //   134: checkcast       Ljava/util/List;
        //   137: nop            
        //   138: aload           12
        //   140: swap           
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   147: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass<*>;)Ljava/util/List<TT;>;
        //    StackMapTable: 00 02 FF 00 51 00 0D 07 00 02 07 01 9D 07 01 A2 07 02 2D 01 07 02 2D 07 00 C7 01 07 01 ED 00 00 00 07 00 C7 00 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final <T> T getProperty(@NotNull final String key, @NotNull final T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return this._koin.getProperty(key, defaultValue);
    }
    
    @Nullable
    public final <T> T getPropertyOrNull(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this._koin.getProperty(key);
    }
    
    @NotNull
    public final <T> T getProperty(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final Object property = this._koin.getProperty(key);
        if (property == null) {
            throw new MissingPropertyException("Property '" + key + "' not found");
        }
        return (T)property;
    }
    
    public final void close() {
        KoinPlatformTools.INSTANCE.synchronized((Object)this, (Function0<?>)new Scope$close.Scope$close$1(this));
    }
    
    @NotNull
    @Override
    public String toString() {
        return "['" + this.id + "']";
    }
}
