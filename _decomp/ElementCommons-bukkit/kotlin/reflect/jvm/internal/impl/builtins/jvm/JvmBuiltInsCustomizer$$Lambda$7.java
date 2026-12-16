// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function1;

class JvmBuiltInsCustomizer$$Lambda$7 implements Function1
{
    private final JvmBuiltInsCustomizer arg$0;
    
    public JvmBuiltInsCustomizer$$Lambda$7(final JvmBuiltInsCustomizer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isMutabilityViolation$lambda$14(this.arg$0, (CallableMemberDescriptor)o);
    }
}
