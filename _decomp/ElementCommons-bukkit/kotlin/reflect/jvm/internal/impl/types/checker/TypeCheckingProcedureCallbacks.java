// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface TypeCheckingProcedureCallbacks
{
    boolean assertEqualTypeConstructors(@NotNull final TypeConstructor p0, @NotNull final TypeConstructor p1);
}
