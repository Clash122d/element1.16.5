// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nflexibleTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n295#2:175\n1734#2,3:176\n296#2:179\n1557#2:180\n1628#2,3:181\n1557#2:184\n1628#2,3:185\n*S KotlinDebug\n*F\n+ 1 flexibleTypes.kt\norg/jetbrains/kotlin/types/FlexibleTypesKt\n*L\n50#1:175\n51#1:176,3\n50#1:179\n62#1:180\n62#1:181,3\n65#1:184\n65#1:185,3\n*E\n" })
public final class FlexibleTypesKt
{
    public static final boolean isFlexible(@NotNull final KotlinType $this$isFlexible) {
        Intrinsics.checkNotNullParameter($this$isFlexible, "<this>");
        return $this$isFlexible.unwrap() instanceof FlexibleType;
    }
    
    @NotNull
    public static final FlexibleType asFlexibleType(@NotNull final KotlinType $this$asFlexibleType) {
        Intrinsics.checkNotNullParameter($this$asFlexibleType, "<this>");
        final UnwrappedType unwrap = $this$asFlexibleType.unwrap();
        Intrinsics.checkNotNull(unwrap, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (FlexibleType)unwrap;
    }
    
    @NotNull
    public static final SimpleType lowerIfFlexible(@NotNull final KotlinType $this$lowerIfFlexible) {
        Intrinsics.checkNotNullParameter($this$lowerIfFlexible, "<this>");
        final UnwrappedType $this$lowerIfFlexible_u24lambda_u244 = $this$lowerIfFlexible.unwrap();
        final int n = 0;
        final UnwrappedType unwrappedType = $this$lowerIfFlexible_u24lambda_u244;
        SimpleType lowerBound;
        if (unwrappedType instanceof FlexibleType) {
            lowerBound = ((FlexibleType)$this$lowerIfFlexible_u24lambda_u244).getLowerBound();
        }
        else {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            lowerBound = (SimpleType)$this$lowerIfFlexible_u24lambda_u244;
        }
        return lowerBound;
    }
    
    @NotNull
    public static final SimpleType upperIfFlexible(@NotNull final KotlinType $this$upperIfFlexible) {
        Intrinsics.checkNotNullParameter($this$upperIfFlexible, "<this>");
        final UnwrappedType $this$upperIfFlexible_u24lambda_u245 = $this$upperIfFlexible.unwrap();
        final int n = 0;
        final UnwrappedType unwrappedType = $this$upperIfFlexible_u24lambda_u245;
        SimpleType upperBound;
        if (unwrappedType instanceof FlexibleType) {
            upperBound = ((FlexibleType)$this$upperIfFlexible_u24lambda_u245).getUpperBound();
        }
        else {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            upperBound = (SimpleType)$this$upperIfFlexible_u24lambda_u245;
        }
        return upperBound;
    }
}
