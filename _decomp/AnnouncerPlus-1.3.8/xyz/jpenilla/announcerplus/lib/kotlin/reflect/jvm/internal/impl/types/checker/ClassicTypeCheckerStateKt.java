// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import org.jetbrains.annotations.NotNull;

public final class ClassicTypeCheckerStateKt
{
    @NotNull
    public static final TypeCheckerState createClassicTypeCheckerState(final boolean isErrorTypeEqualsToAnything, final boolean isStubTypeEqualsToAnything, @NotNull final ClassicTypeSystemContext typeSystemContext, @NotNull final KotlinTypePreparator kotlinTypePreparator, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "xyz.jpenilla.announcerplus.lib.kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
        return new TypeCheckerState(isErrorTypeEqualsToAnything, isStubTypeEqualsToAnything, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
