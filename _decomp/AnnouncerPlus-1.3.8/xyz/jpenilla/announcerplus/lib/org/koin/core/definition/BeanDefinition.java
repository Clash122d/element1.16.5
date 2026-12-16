// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.definition;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.koin.core.registry.ScopeRegistry;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.module.KoinDslMarker;

@KoinDslMarker
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bj\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012'\u0010\b\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\b\u0002\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0011¢\u0006\u0002\u0010\u0012J\t\u00100\u001a\u00020\u0004H\u00c6\u0003J\r\u00101\u001a\u0006\u0012\u0002\b\u00030\u0006H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J*\u00103\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\rH\u00c6\u0003J\t\u00104\u001a\u00020\u000fH\u00c6\u0003J\u0013\u00105\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0011H\u00c6\u0003J|\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\b\u0002\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042)\b\u0002\u0010\b\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0011H\u00c6\u0001J\u0013\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\u0012\u00109\u001a\u00020\u00142\n\u0010:\u001a\u0006\u0012\u0002\b\u00030\u0006J\b\u0010;\u001a\u00020<H\u0016J$\u0010=\u001a\u00020\u00142\n\u0010:\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010>\u001a\u00020\u0004J\b\u0010?\u001a\u00020@H\u0016R$\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R2\u0010\b\u001a#\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\tj\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0002\b\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010(R$\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006A" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/BeanDefinition;", "T", "", "scopeQualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "primaryType", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "qualifier", "definition", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Definition;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "kind", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Kind;", "secondaryTypes", "", "(Lorg/koin/core/qualifier/Qualifier;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function2;Lorg/koin/core/definition/Kind;Ljava/util/List;)V", "_createdAtStart", "", "get_createdAtStart$annotations", "()V", "get_createdAtStart", "()Z", "set_createdAtStart", "(Z)V", "callbacks", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/definition/Callbacks;", "getCallbacks", "()Lorg/koin/core/definition/Callbacks;", "setCallbacks", "(Lorg/koin/core/definition/Callbacks;)V", "getDefinition", "()Lkotlin/jvm/functions/Function2;", "getKind", "()Lorg/koin/core/definition/Kind;", "getPrimaryType", "()Lkotlin/reflect/KClass;", "getQualifier", "()Lorg/koin/core/qualifier/Qualifier;", "setQualifier", "(Lorg/koin/core/qualifier/Qualifier;)V", "getScopeQualifier", "getSecondaryTypes", "()Ljava/util/List;", "setSecondaryTypes", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hasType", "clazz", "hashCode", "", "is", "scopeDefinition", "toString", "", "koin-core" })
@SourceDebugExtension({ "SMAP\nBeanDefinition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeanDefinition.kt\norg/koin/core/definition/BeanDefinition\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n" })
public final class BeanDefinition<T>
{
    @NotNull
    private final Qualifier scopeQualifier;
    @NotNull
    private final KClass<?> primaryType;
    @Nullable
    private Qualifier qualifier;
    @NotNull
    private final Function2<Scope, ParametersHolder, T> definition;
    @NotNull
    private final Kind kind;
    @NotNull
    private List<? extends KClass<?>> secondaryTypes;
    @NotNull
    private Callbacks<T> callbacks;
    private boolean _createdAtStart;
    
    public BeanDefinition(@NotNull final Qualifier scopeQualifier, @NotNull final KClass<?> primaryType, @Nullable final Qualifier qualifier, @NotNull final Function2<? super Scope, ? super ParametersHolder, ? extends T> definition, @NotNull final Kind kind, @NotNull final List<? extends KClass<?>> secondaryTypes) {
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Intrinsics.checkNotNullParameter(primaryType, "primaryType");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        this.scopeQualifier = scopeQualifier;
        this.primaryType = primaryType;
        this.qualifier = qualifier;
        this.definition = (Function2<Scope, ParametersHolder, T>)definition;
        this.kind = kind;
        this.secondaryTypes = secondaryTypes;
        this.callbacks = new Callbacks<T>(null, 1, null);
    }
    
    @NotNull
    public final Qualifier getScopeQualifier() {
        return this.scopeQualifier;
    }
    
    @NotNull
    public final KClass<?> getPrimaryType() {
        return this.primaryType;
    }
    
    @Nullable
    public final Qualifier getQualifier() {
        return this.qualifier;
    }
    
    public final void setQualifier(@Nullable final Qualifier <set-?>) {
        this.qualifier = <set-?>;
    }
    
    @NotNull
    public final Function2<Scope, ParametersHolder, T> getDefinition() {
        return this.definition;
    }
    
    @NotNull
    public final Kind getKind() {
        return this.kind;
    }
    
    @NotNull
    public final List<KClass<?>> getSecondaryTypes() {
        return (List<KClass<?>>)this.secondaryTypes;
    }
    
    public final void setSecondaryTypes(@NotNull final List<? extends KClass<?>> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.secondaryTypes = <set-?>;
    }
    
    @NotNull
    public final Callbacks<T> getCallbacks() {
        return this.callbacks;
    }
    
    public final void setCallbacks(@NotNull final Callbacks<T> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.callbacks = <set-?>;
    }
    
    public final boolean get_createdAtStart() {
        return this._createdAtStart;
    }
    
    public final void set_createdAtStart(final boolean <set-?>) {
        this._createdAtStart = <set-?>;
    }
    
    @NotNull
    @Override
    public String toString() {
        final String defKind = this.kind.toString();
        final String defType = '\'' + KClassExtKt.getFullName(this.primaryType) + '\'';
        final Qualifier qualifier = this.qualifier;
        String string = null;
        Label_0082: {
            if (qualifier != null) {
                final Qualifier it = qualifier;
                final int n = 0;
                if ((string = ",qualifier:" + this.qualifier) != null) {
                    break Label_0082;
                }
            }
            string = "";
        }
        final String defName = string;
        final Qualifier it2 = this.scopeQualifier;
        final int n2 = 0;
        final String defScope = Intrinsics.areEqual(it2, ScopeRegistry.Companion.getRootScopeQualifier()) ? "" : (",scope:" + this.scopeQualifier);
        String string2;
        if (!this.secondaryTypes.isEmpty()) {
            final String typesAsString = CollectionsKt___CollectionsKt.joinToString$default(this.secondaryTypes, ",", null, null, 0, null, (Function1)BeanDefinition$toString$defOtherTypes$typesAsString.BeanDefinition$toString$defOtherTypes$typesAsString$1.INSTANCE, 30, null);
            string2 = ",binds:" + typesAsString;
        }
        else {
            string2 = "";
        }
        final String defOtherTypes = string2;
        return '[' + defKind + ':' + defType + defName + defScope + defOtherTypes + ']';
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type org.koin.core.definition.BeanDefinition<*>");
        final BeanDefinition beanDefinition = (BeanDefinition)other;
        return Intrinsics.areEqual(this.primaryType, ((BeanDefinition)other).primaryType) && Intrinsics.areEqual(this.qualifier, ((BeanDefinition)other).qualifier) && Intrinsics.areEqual(this.scopeQualifier, ((BeanDefinition)other).scopeQualifier);
    }
    
    public final boolean hasType(@NotNull final KClass<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return Intrinsics.areEqual(this.primaryType, clazz) || this.secondaryTypes.contains(clazz);
    }
    
    public final boolean is(@NotNull final KClass<?> clazz, @Nullable final Qualifier qualifier, @NotNull final Qualifier scopeDefinition) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scopeDefinition, "scopeDefinition");
        return this.hasType(clazz) && Intrinsics.areEqual(this.qualifier, qualifier) && Intrinsics.areEqual(this.scopeQualifier, scopeDefinition);
    }
    
    @Override
    public int hashCode() {
        final Qualifier qualifier = this.qualifier;
        int result = (qualifier != null) ? qualifier.hashCode() : 0;
        result = 31 * result + this.primaryType.hashCode();
        result = 31 * result + this.scopeQualifier.hashCode();
        return result;
    }
    
    @NotNull
    public final Qualifier component1() {
        return this.scopeQualifier;
    }
    
    @NotNull
    public final KClass<?> component2() {
        return this.primaryType;
    }
    
    @Nullable
    public final Qualifier component3() {
        return this.qualifier;
    }
    
    @NotNull
    public final Function2<Scope, ParametersHolder, T> component4() {
        return this.definition;
    }
    
    @NotNull
    public final Kind component5() {
        return this.kind;
    }
    
    @NotNull
    public final List<KClass<?>> component6() {
        return (List<KClass<?>>)this.secondaryTypes;
    }
    
    @NotNull
    public final BeanDefinition<T> copy(@NotNull final Qualifier scopeQualifier, @NotNull final KClass<?> primaryType, @Nullable final Qualifier qualifier, @NotNull final Function2<? super Scope, ? super ParametersHolder, ? extends T> definition, @NotNull final Kind kind, @NotNull final List<? extends KClass<?>> secondaryTypes) {
        Intrinsics.checkNotNullParameter(scopeQualifier, "scopeQualifier");
        Intrinsics.checkNotNullParameter(primaryType, "primaryType");
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(secondaryTypes, "secondaryTypes");
        return new BeanDefinition<T>(scopeQualifier, primaryType, qualifier, definition, kind, secondaryTypes);
    }
}
