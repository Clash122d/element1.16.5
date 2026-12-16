// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function1;

class JvmBuiltInClassDescriptorFactory$$Lambda$1 implements Function1
{
    public static final JvmBuiltInClassDescriptorFactory$$Lambda$1 INSTANCE;
    
    public JvmBuiltInClassDescriptorFactory$$Lambda$1() {
    }
    
    static {
        INSTANCE = new JvmBuiltInClassDescriptorFactory$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _init_$lambda$0((ModuleDescriptor)o);
    }
}
