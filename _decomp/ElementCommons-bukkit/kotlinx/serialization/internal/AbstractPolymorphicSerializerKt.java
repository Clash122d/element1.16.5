// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.JvmName;
import kotlinx.serialization.SerializationException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u0016\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0001\u001a \u0010\u0000\u001a\u00020\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0001¨\u0006\u0007" }, d2 = { "throwSubtypeNotRegistered", "", "subClassName", "", "baseClass", "Lkotlin/reflect/KClass;", "subClass", "kotlinx-serialization-core" })
public final class AbstractPolymorphicSerializerKt
{
    @JvmName(name = "throwSubtypeNotRegistered")
    @NotNull
    public static final Void throwSubtypeNotRegistered(@Nullable final String subClassName, @NotNull final KClass<?> baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        final String scope = "in the polymorphic scope of '" + baseClass.getSimpleName() + '\'';
        throw new SerializationException((subClassName == null) ? ("Class discriminator was missing and no default serializers were registered " + scope + '.') : ("Serializer for subclass '" + subClassName + "' is not found " + scope + ".\nCheck if class with serial name '" + subClassName + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + subClassName + "' has to be '@Serializable', and the base class '" + baseClass.getSimpleName() + "' has to be sealed and '@Serializable'."));
    }
    
    @JvmName(name = "throwSubtypeNotRegistered")
    @NotNull
    public static final Void throwSubtypeNotRegistered(@NotNull final KClass<?> subClass, @NotNull final KClass<?> baseClass) {
        Intrinsics.checkNotNullParameter(subClass, "subClass");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String subClassName;
        if ((subClassName = subClass.getSimpleName()) == null) {
            subClassName = String.valueOf(subClass);
        }
        throwSubtypeNotRegistered(subClassName, baseClass);
        throw new KotlinNothingValueException();
    }
}
