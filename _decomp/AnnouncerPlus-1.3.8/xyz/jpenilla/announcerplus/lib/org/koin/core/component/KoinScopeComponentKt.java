// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.component;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import xyz.jpenilla.announcerplus.lib.org.koin.core.scope.Scope;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.TypeQualifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.org.koin.ext.KClassExtKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u0002¢\u0006\u0002\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u000b\"\b\b\u0000\u0010\u0002*\u00020\u0005*\u0002H\u0002¢\u0006\u0002\u0010\f\u001a\u0019\u0010\r\u001a\u00020\u000e\"\b\b\u0000\u0010\u0002*\u00020\u0005*\u0002H\u0002¢\u0006\u0002\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u0002¢\u0006\u0002\u0010\u0011\u001a\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\b\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u0002¢\u0006\u0002\u0010\t¨\u0006\u0013" }, d2 = { "createScope", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "T", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinScopeComponent;", "source", "", "(Lorg/koin/core/component/KoinScopeComponent;Ljava/lang/Object;)Lorg/koin/core/scope/Scope;", "getOrCreateScope", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "(Lorg/koin/core/component/KoinScopeComponent;)Lkotlin/Lazy;", "getScopeId", "", "(Ljava/lang/Object;)Ljava/lang/String;", "getScopeName", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/TypeQualifier;", "(Ljava/lang/Object;)Lorg/koin/core/qualifier/TypeQualifier;", "getScopeOrNull", "(Lorg/koin/core/component/KoinScopeComponent;)Lorg/koin/core/scope/Scope;", "newScope", "koin-core" })
public final class KoinScopeComponentKt
{
    @NotNull
    public static final <T> String getScopeId(@NotNull final T $this$getScopeId) {
        Intrinsics.checkNotNullParameter($this$getScopeId, "<this>");
        return KClassExtKt.getFullName(Reflection.getOrCreateKotlinClass($this$getScopeId.getClass())) + '@' + $this$getScopeId.hashCode();
    }
    
    @NotNull
    public static final <T> TypeQualifier getScopeName(@NotNull final T $this$getScopeName) {
        Intrinsics.checkNotNullParameter($this$getScopeName, "<this>");
        return new TypeQualifier(Reflection.getOrCreateKotlinClass($this$getScopeName.getClass()));
    }
    
    @NotNull
    public static final <T extends KoinScopeComponent> Scope createScope(@NotNull final T $this$createScope, @Nullable final Object source) {
        Intrinsics.checkNotNullParameter($this$createScope, "<this>");
        return $this$createScope.getKoin().createScope(getScopeId($this$createScope), getScopeName($this$createScope), source);
    }
    
    @Nullable
    public static final <T extends KoinScopeComponent> Scope getScopeOrNull(@NotNull final T $this$getScopeOrNull) {
        Intrinsics.checkNotNullParameter($this$getScopeOrNull, "<this>");
        return $this$getScopeOrNull.getKoin().getScopeOrNull(getScopeId($this$getScopeOrNull));
    }
    
    @NotNull
    public static final <T extends KoinScopeComponent> Lazy<Scope> newScope(@NotNull final T $this$newScope) {
        Intrinsics.checkNotNullParameter($this$newScope, "<this>");
        return LazyKt__LazyJVMKt.lazy((Function0<? extends Scope>)new KoinScopeComponentKt$newScope.KoinScopeComponentKt$newScope$1((KoinScopeComponent)$this$newScope));
    }
    
    @NotNull
    public static final <T extends KoinScopeComponent> Lazy<Scope> getOrCreateScope(@NotNull final T $this$getOrCreateScope) {
        Intrinsics.checkNotNullParameter($this$getOrCreateScope, "<this>");
        return LazyKt__LazyJVMKt.lazy((Function0<? extends Scope>)new KoinScopeComponentKt$getOrCreateScope.KoinScopeComponentKt$getOrCreateScope$1((KoinScopeComponent)$this$getOrCreateScope));
    }
}
