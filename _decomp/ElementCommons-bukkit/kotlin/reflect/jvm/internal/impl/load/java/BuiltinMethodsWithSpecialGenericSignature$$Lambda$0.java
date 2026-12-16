// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function1;

class BuiltinMethodsWithSpecialGenericSignature$$Lambda$0 implements Function1
{
    public static final BuiltinMethodsWithSpecialGenericSignature$$Lambda$0 INSTANCE;
    
    public BuiltinMethodsWithSpecialGenericSignature$$Lambda$0() {
    }
    
    static {
        INSTANCE = new BuiltinMethodsWithSpecialGenericSignature$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getOverriddenBuiltinFunctionWithErasedValueParametersInJava$lambda$0((CallableMemberDescriptor)o);
    }
}
