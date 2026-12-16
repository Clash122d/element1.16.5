// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLiteralAnnotationArgument;

public final class ReflectJavaLiteralAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaLiteralAnnotationArgument
{
    @NotNull
    private final Object value;
    
    public ReflectJavaLiteralAnnotationArgument(@Nullable final Name name, @NotNull final Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(name, null);
        this.value = value;
    }
    
    @NotNull
    @Override
    public Object getValue() {
        return this.value;
    }
}
