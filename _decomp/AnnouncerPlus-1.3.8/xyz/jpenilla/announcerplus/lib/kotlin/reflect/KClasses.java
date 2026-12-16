// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.LowPriorityInOverloadResolution;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0010\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010\u0005\u001a-\u0010\u0006\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0007" }, d2 = { "cast", "T", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "safeCast", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@JvmName(name = "KClasses")
@SourceDebugExtension({ "SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n+ 2 KClassesImpl.kt\nkotlin/reflect/KClassesImplKt\n*L\n1#1,46:1\n9#2:47\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/KClasses\n*L\n25#1:47\n*E\n" })
public final class KClasses
{
    @SinceKotlin(version = "1.4")
    @LowPriorityInOverloadResolution
    @NotNull
    public static final <T> T cast(@NotNull final KClass<T> $this$cast, @Nullable final Object value) {
        Intrinsics.checkNotNullParameter($this$cast, "<this>");
        if (!$this$cast.isInstance(value)) {
            final StringBuilder append = new StringBuilder().append("Value cannot be cast to ");
            final KClass $this$qualifiedOrSimpleName$iv = $this$cast;
            final int $i$f$getQualifiedOrSimpleName = 0;
            throw new ClassCastException(append.append($this$qualifiedOrSimpleName$iv.getQualifiedName()).toString());
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
        return (T)value;
    }
    
    @SinceKotlin(version = "1.4")
    @LowPriorityInOverloadResolution
    @Nullable
    public static final <T> T safeCast(@NotNull final KClass<T> $this$safeCast, @Nullable final Object value) {
        Intrinsics.checkNotNullParameter($this$safeCast, "<this>");
        Object o;
        if ($this$safeCast.isInstance(value)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
            o = value;
        }
        else {
            o = null;
        }
        return (T)o;
    }
}
