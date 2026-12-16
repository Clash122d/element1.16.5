// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface NewTypeVariableConstructor extends TypeConstructor
{
    @Nullable
    TypeParameterDescriptor getOriginalTypeParameter();
}
