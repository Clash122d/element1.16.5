// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util;

import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.jvm.functions.Function1;

class OperatorChecks$$Lambda$1 implements Function1
{
    public static final OperatorChecks$$Lambda$1 INSTANCE;
    
    public OperatorChecks$$Lambda$1() {
    }
    
    static {
        INSTANCE = new OperatorChecks$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return checks$lambda$6((FunctionDescriptor)o);
    }
}
