// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeWithEnhancement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,169:1\n1557#2:170\n1628#2,3:171\n1734#2,3:174\n*S KotlinDebug\n*F\n+ 1 TypeWithEnhancement.kt\norg/jetbrains/kotlin/types/TypeWithEnhancementKt\n*L\n97#1:170\n97#1:171,3\n112#1:174,3\n*E\n" })
public final class TypeWithEnhancementKt
{
    @Nullable
    public static final KotlinType getEnhancement(@NotNull final KotlinType $this$getEnhancement) {
        Intrinsics.checkNotNullParameter($this$getEnhancement, "<this>");
        return ($this$getEnhancement instanceof TypeWithEnhancement) ? ((TypeWithEnhancement)$this$getEnhancement).getEnhancement() : null;
    }
    
    @NotNull
    public static final UnwrappedType inheritEnhancement(@NotNull final UnwrappedType $this$inheritEnhancement, @NotNull final KotlinType origin, @NotNull final Function1<? super KotlinType, ? extends KotlinType> transform) {
        Intrinsics.checkNotNullParameter($this$inheritEnhancement, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(transform, "transform");
        final KotlinType enhancement = getEnhancement(origin);
        return wrapEnhancement($this$inheritEnhancement, (enhancement != null) ? ((KotlinType)transform.invoke(enhancement)) : null);
    }
    
    @NotNull
    public static final UnwrappedType inheritEnhancement(@NotNull final UnwrappedType $this$inheritEnhancement, @NotNull final KotlinType origin) {
        Intrinsics.checkNotNullParameter($this$inheritEnhancement, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return wrapEnhancement($this$inheritEnhancement, getEnhancement(origin));
    }
    
    @NotNull
    public static final UnwrappedType wrapEnhancement(@NotNull final UnwrappedType $this$wrapEnhancement, @Nullable final KotlinType enhancement) {
        Intrinsics.checkNotNullParameter($this$wrapEnhancement, "<this>");
        if ($this$wrapEnhancement instanceof TypeWithEnhancement) {
            return wrapEnhancement(((TypeWithEnhancement)$this$wrapEnhancement).getOrigin(), enhancement);
        }
        if (enhancement == null || Intrinsics.areEqual(enhancement, $this$wrapEnhancement)) {
            return $this$wrapEnhancement;
        }
        UnwrappedType unwrappedType;
        if ($this$wrapEnhancement instanceof SimpleType) {
            unwrappedType = new SimpleTypeWithEnhancement((SimpleType)$this$wrapEnhancement, enhancement);
        }
        else {
            if (!($this$wrapEnhancement instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            unwrappedType = new FlexibleTypeWithEnhancement((FlexibleType)$this$wrapEnhancement, enhancement);
        }
        return unwrappedType;
    }
}
