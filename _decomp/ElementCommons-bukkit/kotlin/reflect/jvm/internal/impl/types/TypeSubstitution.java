// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

public abstract class TypeSubstitution
{
    @NotNull
    public static final Companion Companion;
    @JvmField
    @NotNull
    public static final TypeSubstitution EMPTY;
    
    @Nullable
    public abstract TypeProjection get(@NotNull final KotlinType p0);
    
    @NotNull
    public KotlinType prepareTopLevelType(@NotNull final KotlinType topLevelType, @NotNull final Variance position) {
        Intrinsics.checkNotNullParameter(topLevelType, "topLevelType");
        Intrinsics.checkNotNullParameter(position, "position");
        return topLevelType;
    }
    
    public boolean isEmpty() {
        return false;
    }
    
    public boolean approximateCapturedTypes() {
        return false;
    }
    
    public boolean approximateContravariantCapturedTypes() {
        return false;
    }
    
    @NotNull
    public Annotations filterAnnotations(@NotNull final Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        return annotations;
    }
    
    @NotNull
    public final TypeSubstitutor buildSubstitutor() {
        final TypeSubstitutor create = TypeSubstitutor.create(this);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
    
    @NotNull
    public final TypeSubstitution replaceWithNonApproximating() {
        return (TypeSubstitution)new TypeSubstitution$replaceWithNonApproximating.TypeSubstitution$replaceWithNonApproximating$1(this);
    }
    
    static {
        Companion = new Companion(null);
        EMPTY = (TypeSubstitution)new TypeSubstitution$Companion$EMPTY.TypeSubstitution$Companion$EMPTY$1();
    }
    
    public static final class Companion
    {
        private Companion() {
        }
    }
}
