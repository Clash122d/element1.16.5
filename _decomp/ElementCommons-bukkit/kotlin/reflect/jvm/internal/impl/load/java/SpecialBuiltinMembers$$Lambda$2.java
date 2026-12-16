// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function1;

class SpecialBuiltinMembers$$Lambda$2 implements Function1
{
    public static final SpecialBuiltinMembers$$Lambda$2 INSTANCE;
    
    public SpecialBuiltinMembers$$Lambda$2() {
    }
    
    static {
        INSTANCE = new SpecialBuiltinMembers$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getOverriddenSpecialBuiltin$lambda$3((CallableMemberDescriptor)o);
    }
}
