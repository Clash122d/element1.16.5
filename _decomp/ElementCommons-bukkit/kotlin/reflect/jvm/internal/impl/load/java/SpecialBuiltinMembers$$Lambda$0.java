// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function1;

class SpecialBuiltinMembers$$Lambda$0 implements Function1
{
    public static final SpecialBuiltinMembers$$Lambda$0 INSTANCE;
    
    public SpecialBuiltinMembers$$Lambda$0() {
    }
    
    static {
        INSTANCE = new SpecialBuiltinMembers$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getOverriddenBuiltinWithDifferentJvmName$lambda$0((CallableMemberDescriptor)o);
    }
}
