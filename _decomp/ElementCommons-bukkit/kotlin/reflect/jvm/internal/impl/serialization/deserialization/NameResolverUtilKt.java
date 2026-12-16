// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public final class NameResolverUtilKt
{
    @NotNull
    public static final ClassId getClassId(@NotNull final NameResolver $this$getClassId, final int index) {
        Intrinsics.checkNotNullParameter($this$getClassId, "<this>");
        return ClassId.Companion.fromString($this$getClassId.getQualifiedClassName(index), $this$getClassId.isLocalClassName(index));
    }
    
    @NotNull
    public static final Name getName(@NotNull final NameResolver $this$getName, final int index) {
        Intrinsics.checkNotNullParameter($this$getName, "<this>");
        final Name guessByFirstCharacter = Name.guessByFirstCharacter($this$getName.getString(index));
        Intrinsics.checkNotNullExpressionValue(guessByFirstCharacter, "guessByFirstCharacter(...)");
        return guessByFirstCharacter;
    }
}
