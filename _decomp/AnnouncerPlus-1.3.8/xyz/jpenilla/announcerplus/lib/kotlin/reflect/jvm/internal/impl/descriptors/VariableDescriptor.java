// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public interface VariableDescriptor extends ValueDescriptor
{
    VariableDescriptor substitute(@NotNull final TypeSubstitutor p0);
    
    boolean isVar();
    
    @Nullable
    ConstantValue<?> getCompileTimeInitializer();
    
    boolean isConst();
    
    boolean isLateInit();
}
