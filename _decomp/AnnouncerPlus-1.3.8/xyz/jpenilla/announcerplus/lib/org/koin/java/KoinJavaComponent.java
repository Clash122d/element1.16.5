// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.java;

import xyz.jpenilla.announcerplus.lib.org.koin.mp.KoinPlatformTools;
import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.LazyThreadSafetyMode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Lazy;
import xyz.jpenilla.announcerplus.lib.org.koin.core.parameter.ParametersHolder;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.org.koin.core.qualifier.Qualifier;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JC\u0010\u0003\u001a\u0002H\u0004\"\u0004\b\u0000\u0010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0007¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0007JE\u0010\u0010\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0007¢\u0006\u0002\u0010\rJD\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0012\"\u0004\b\u0000\u0010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0007JF\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00040\u0012\"\u0004\b\u0000\u0010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\u0004\u0018\u0001`\fH\u0007¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/java/KoinJavaComponent;", "", "()V", "get", "T", "clazz", "Ljava/lang/Class;", "qualifier", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/qualifier/Qualifier;", "parameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersHolder;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/parameter/ParametersDefinition;", "(Ljava/lang/Class;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "getKoin", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/Koin;", "getOrNull", "inject", "Lxyz/jpenilla/announcerplus/lib/kotlin/Lazy;", "injectOrNull", "koin-core" })
public final class KoinJavaComponent
{
    @NotNull
    public static final KoinJavaComponent INSTANCE;
    
    private KoinJavaComponent() {
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> inject(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0<? extends T>)new KoinJavaComponent$inject.KoinJavaComponent$inject$1((Class)clazz, qualifier, (Function0)parameters));
    }
    
    public static /* synthetic */ Lazy inject$default(final Class clazz, Qualifier qualifier, Function0 parameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            qualifier = null;
        }
        if ((n & 0x4) != 0x0) {
            parameters = null;
        }
        return inject(clazz, qualifier, parameters);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> injectOrNull(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LazyKt__LazyJVMKt.lazy((Function0<? extends T>)new KoinJavaComponent$injectOrNull.KoinJavaComponent$injectOrNull$1((Class)clazz, qualifier, (Function0)parameters));
    }
    
    public static /* synthetic */ Lazy injectOrNull$default(final Class clazz, Qualifier qualifier, Function0 parameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            qualifier = null;
        }
        if ((n & 0x4) != 0x0) {
            parameters = null;
        }
        return injectOrNull(clazz, qualifier, parameters);
    }
    
    @JvmStatic
    @JvmOverloads
    public static final <T> T get(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final KClass kClass = JvmClassMappingKt.getKotlinClass(clazz);
        final KoinJavaComponent instance = KoinJavaComponent.INSTANCE;
        return getKoin().get(kClass, qualifier, parameters);
    }
    
    public static /* synthetic */ Object get$default(final Class clazz, Qualifier qualifier, Function0 parameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            qualifier = null;
        }
        if ((n & 0x4) != 0x0) {
            parameters = null;
        }
        return get(clazz, qualifier, parameters);
    }
    
    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final <T> T getOrNull(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier, @Nullable final Function0<? extends ParametersHolder> parameters) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        final KClass kClass = JvmClassMappingKt.getKotlinClass(clazz);
        final KoinJavaComponent instance = KoinJavaComponent.INSTANCE;
        return getKoin().getOrNull(kClass, qualifier, parameters);
    }
    
    public static /* synthetic */ Object getOrNull$default(final Class clazz, Qualifier qualifier, Function0 parameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            qualifier = null;
        }
        if ((n & 0x4) != 0x0) {
            parameters = null;
        }
        return getOrNull(clazz, qualifier, parameters);
    }
    
    @JvmStatic
    @NotNull
    public static final Koin getKoin() {
        return KoinPlatformTools.INSTANCE.defaultContext().get();
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> inject(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return inject$default(clazz, qualifier, null, 4, null);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> inject(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return inject$default(clazz, null, null, 6, null);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> injectOrNull(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return injectOrNull$default(clazz, qualifier, null, 4, null);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final <T> Lazy<T> injectOrNull(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return injectOrNull$default(clazz, null, null, 6, null);
    }
    
    @JvmStatic
    @JvmOverloads
    public static final <T> T get(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)get$default(clazz, qualifier, null, 4, null);
    }
    
    @JvmStatic
    @JvmOverloads
    public static final <T> T get(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)get$default(clazz, null, null, 6, null);
    }
    
    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final <T> T getOrNull(@NotNull final Class<?> clazz, @Nullable final Qualifier qualifier) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)getOrNull$default(clazz, qualifier, null, 4, null);
    }
    
    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final <T> T getOrNull(@NotNull final Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T)getOrNull$default(clazz, null, null, 6, null);
    }
    
    static {
        INSTANCE = new KoinJavaComponent();
    }
}
