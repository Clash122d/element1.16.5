// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0012\u0004\u0012\u0002H\u00040\u0007H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "useClassValue", "", "createCache", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CacheByClass;", "V", "", "compute", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Ljava/lang/Class;", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/CacheByClassKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n" })
public final class CacheByClassKt
{
    private static final boolean useClassValue;
    
    @NotNull
    public static final <V> CacheByClass<V> createCache(@NotNull final Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return CacheByClassKt.useClassValue ? new ClassValueCache<V>(compute) : ((CacheByClass)new ConcurrentHashMapCache<V>(compute));
    }
    
    static {
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final int n = 0;
            o = Result.constructor-impl(Class.forName("java.lang.ClassValue"));
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object o2 = o;
        Object o3;
        if (Result.isSuccess-impl(o2)) {
            final Result.Companion companion3 = Result.Companion;
            final Class it = (Class)o2;
            final int n2 = 0;
            o3 = Result.constructor-impl(true);
        }
        else {
            o3 = Result.constructor-impl(o2);
        }
        final Object arg0 = o3;
        final Boolean value = false;
        useClassValue = (boolean)(Result.isFailure-impl(arg0) ? value : arg0);
    }
}
