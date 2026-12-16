// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

public final class AnnotationValue extends ConstantValue<AnnotationDescriptor>
{
    public AnnotationValue(@NotNull final AnnotationDescriptor value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(value);
    }
    
    @NotNull
    @Override
    public KotlinType getType(@NotNull final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return this.getValue().getType();
    }
}
