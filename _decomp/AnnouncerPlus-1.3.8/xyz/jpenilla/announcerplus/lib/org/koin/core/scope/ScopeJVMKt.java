// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.scope;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000*\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006\r" }, d2 = { "get", "T", "", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/scope/Scope;", "clazz", "Ljava/lang/Class;", "qualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "parameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersDefinition;", "(Lorg/koin/core/scope/Scope;Ljava/lang/Class;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "koin-core" })
public final class ScopeJVMKt
{
    @JvmOverloads
    @NotNull
    public static final <T> T get(@NotNull final Scope $this$get, @NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final KClass kClass = JvmClassMappingKt.getKotlinClass(clazz);
        return $this$get.get(kClass, qualifier, parameters);
    }
    
    public static /* synthetic */ Object get$default(final Scope $this$get, final Class clazz, Qualifier qualifier, Function0 parameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            qualifier = null;
        }
        if ((n & 0x4) != 0x0) {
            parameters = null;
        }
        return get($this$get, clazz, qualifier, parameters);
    }
    
    @JvmOverloads
    @NotNull
    public static final <T> T get(@NotNull final Scope $this$get, @NotNull final Class<?> clazz, @Nullable final Qualifier qualifier) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)get$default($this$get, clazz, qualifier, null, 4, null);
    }
    
    @JvmOverloads
    @NotNull
    public static final <T> T get(@NotNull final Scope $this$get, @NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter($this$get, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)get$default($this$get, clazz, null, null, 6, null);
    }
}
