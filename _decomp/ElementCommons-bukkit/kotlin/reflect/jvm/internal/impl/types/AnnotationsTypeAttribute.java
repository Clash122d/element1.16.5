// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class AnnotationsTypeAttribute extends TypeAttribute<AnnotationsTypeAttribute>
{
    @NotNull
    private final Annotations annotations;
    
    public AnnotationsTypeAttribute(@NotNull final Annotations annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.annotations = annotations;
    }
    
    @NotNull
    public final Annotations getAnnotations() {
        return this.annotations;
    }
    
    @Nullable
    @Override
    public AnnotationsTypeAttribute intersect(@Nullable final AnnotationsTypeAttribute other) {
        return Intrinsics.areEqual(other, this) ? this : null;
    }
    
    @NotNull
    @Override
    public AnnotationsTypeAttribute add(@Nullable final AnnotationsTypeAttribute other) {
        if (other == null) {
            return this;
        }
        return new AnnotationsTypeAttribute(AnnotationsKt.composeAnnotations(this.annotations, other.annotations));
    }
    
    @NotNull
    @Override
    public KClass<? extends AnnotationsTypeAttribute> getKey() {
        return Reflection.getOrCreateKotlinClass(AnnotationsTypeAttribute.class);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof AnnotationsTypeAttribute && Intrinsics.areEqual(((AnnotationsTypeAttribute)other).annotations, this.annotations);
    }
    
    @Override
    public int hashCode() {
        return this.annotations.hashCode();
    }
}
