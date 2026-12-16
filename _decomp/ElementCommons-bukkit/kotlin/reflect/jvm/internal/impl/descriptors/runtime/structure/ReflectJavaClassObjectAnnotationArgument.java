// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;

public final class ReflectJavaClassObjectAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaClassObjectAnnotationArgument
{
    @NotNull
    private final Class<?> klass;
    
    public ReflectJavaClassObjectAnnotationArgument(@Nullable final Name name, @NotNull final Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        super(name, null);
        this.klass = klass;
    }
    
    @NotNull
    @Override
    public JavaType getReferencedType() {
        return ReflectJavaType.Factory.create(this.klass);
    }
}
