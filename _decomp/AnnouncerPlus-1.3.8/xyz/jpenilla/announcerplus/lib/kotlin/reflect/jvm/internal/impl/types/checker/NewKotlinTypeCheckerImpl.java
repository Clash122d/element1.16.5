// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import org.jetbrains.annotations.NotNull;

public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker
{
    @NotNull
    private final KotlinTypeRefiner kotlinTypeRefiner;
    @NotNull
    private final KotlinTypePreparator kotlinTypePreparator;
    @NotNull
    private final OverridingUtil overridingUtil;
    
    public NewKotlinTypeCheckerImpl(@NotNull final KotlinTypeRefiner kotlinTypeRefiner, @NotNull final KotlinTypePreparator kotlinTypePreparator) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "xyz.jpenilla.announcerplus.lib.kotlinTypePreparator");
        this.kotlinTypeRefiner = kotlinTypeRefiner;
        this.kotlinTypePreparator = kotlinTypePreparator;
        final OverridingUtil withTypeRefiner = OverridingUtil.createWithTypeRefiner(this.getKotlinTypeRefiner());
        Intrinsics.checkNotNullExpressionValue(withTypeRefiner, "createWithTypeRefiner(...)");
        this.overridingUtil = withTypeRefiner;
    }
    
    @NotNull
    @Override
    public KotlinTypeRefiner getKotlinTypeRefiner() {
        return this.kotlinTypeRefiner;
    }
    
    @NotNull
    public KotlinTypePreparator getKotlinTypePreparator() {
        return this.kotlinTypePreparator;
    }
    
    @NotNull
    @Override
    public OverridingUtil getOverridingUtil() {
        return this.overridingUtil;
    }
    
    @Override
    public boolean isSubtypeOf(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        return this.isSubtypeOf(ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(true, false, null, this.getKotlinTypePreparator(), this.getKotlinTypeRefiner(), 6, null), subtype.unwrap(), supertype.unwrap());
    }
    
    @Override
    public boolean equalTypes(@NotNull final KotlinType a, @NotNull final KotlinType b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return this.equalTypes(ClassicTypeCheckerStateKt.createClassicTypeCheckerState$default(false, false, null, this.getKotlinTypePreparator(), this.getKotlinTypeRefiner(), 6, null), a.unwrap(), b.unwrap());
    }
    
    public final boolean equalTypes(@NotNull final TypeCheckerState $this$equalTypes, @NotNull final UnwrappedType a, @NotNull final UnwrappedType b) {
        Intrinsics.checkNotNullParameter($this$equalTypes, "<this>");
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return AbstractTypeChecker.INSTANCE.equalTypes($this$equalTypes, a, b);
    }
    
    public final boolean isSubtypeOf(@NotNull final TypeCheckerState $this$isSubtypeOf, @NotNull final UnwrappedType subType, @NotNull final UnwrappedType superType) {
        Intrinsics.checkNotNullParameter($this$isSubtypeOf, "<this>");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return AbstractTypeChecker.isSubtypeOf$default(AbstractTypeChecker.INSTANCE, $this$isSubtypeOf, subType, superType, false, 8, null);
    }
}
