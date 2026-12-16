// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.jvm.functions.Function1;

class OperatorChecks$$Lambda$0 implements Function1
{
    public static final OperatorChecks$$Lambda$0 INSTANCE;
    
    public OperatorChecks$$Lambda$0() {
    }
    
    static {
        INSTANCE = new OperatorChecks$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return checks$lambda$2((FunctionDescriptor)o);
    }
}
