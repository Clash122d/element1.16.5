// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0016\u0010\u0003\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00028\u00002\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ClassValueCache;", "V", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/CacheByClass;", "compute", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Ljava/lang/Class;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "classValue", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/ComputableClassValue;", "get", "key", "(Ljava/lang/Class;)Ljava/lang/Object;", "clear", "", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@SourceDebugExtension({ "SMAP\nCacheByClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheByClass.kt\nkotlin/reflect/jvm/internal/ClassValueCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n" })
final class ClassValueCache<V> extends CacheByClass<V>
{
    @NotNull
    private volatile ComputableClassValue<V> classValue;
    
    public ClassValueCache(@NotNull final Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.classValue = new ComputableClassValue<V>(compute);
    }
    
    @Override
    public V get(@NotNull final Class<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final ComputableClassValue classValue = this.classValue;
        final Object value = ((SoftReference)classValue.get(key)).get();
        if (value != null) {
            final Object it = value;
            final int n = 0;
            return (V)it;
        }
        classValue.remove(key);
        final Object value2 = ((SoftReference)classValue.get(key)).get();
        if (value2 != null) {
            final Object it = value2;
            final int n2 = 0;
            return (V)it;
        }
        return (V)classValue.compute.invoke(key);
    }
    
    @Override
    public void clear() {
        this.classValue = this.classValue.createNewCopy();
    }
}
