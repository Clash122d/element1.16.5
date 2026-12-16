// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.full;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.KTypeImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¨\u0006\u0007" }, d2 = { "withNullability", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "nullable", "", "isSubtypeOf", "other", "isSupertypeOf", "xyz.jpenilla.announcerplus.lib.kotlin-reflection" })
@JvmName(name = "KTypes")
public final class KTypes
{
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final KType withNullability(@NotNull final KType $this$withNullability, final boolean nullable) {
        Intrinsics.checkNotNullParameter($this$withNullability, "<this>");
        return ((KTypeImpl)$this$withNullability).makeNullableAsSpecified$kotlin_reflection(nullable);
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSubtypeOf(@NotNull final KType $this$isSubtypeOf, @NotNull final KType other) {
        Intrinsics.checkNotNullParameter($this$isSubtypeOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return TypeUtilsKt.isSubtypeOf(((KTypeImpl)$this$isSubtypeOf).getType(), ((KTypeImpl)other).getType());
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSupertypeOf(@NotNull final KType $this$isSupertypeOf, @NotNull final KType other) {
        Intrinsics.checkNotNullParameter($this$isSupertypeOf, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return isSubtypeOf(other, $this$isSupertypeOf);
    }
}
