// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.jvm.functions.Function1;

class BuiltinMethodsWithDifferentJvmName$$Lambda$0 implements Function1
{
    private final SimpleFunctionDescriptor arg$0;
    
    public BuiltinMethodsWithDifferentJvmName$$Lambda$0(final SimpleFunctionDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isBuiltinFunctionWithDifferentNameInJvm$lambda$0(this.arg$0, (CallableMemberDescriptor)o);
    }
}
