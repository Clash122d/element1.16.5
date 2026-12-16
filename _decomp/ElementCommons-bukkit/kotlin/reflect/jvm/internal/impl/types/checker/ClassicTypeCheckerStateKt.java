// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import org.jetbrains.annotations.NotNull;

public final class ClassicTypeCheckerStateKt
{
    @NotNull
    public static final TypeCheckerState createClassicTypeCheckerState(final boolean isErrorTypeEqualsToAnything, final boolean isStubTypeEqualsToAnything, @NotNull final ClassicTypeSystemContext typeSystemContext, @NotNull final KotlinTypePreparator kotlinTypePreparator, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(isErrorTypeEqualsToAnything, isStubTypeEqualsToAnything, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }
}
