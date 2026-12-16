// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$1 implements Function1
{
    private final ValueParameterDescriptor arg$0;
    
    public SignatureEnhancement$$Lambda$1(final ValueParameterDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return enhanceSignature$lambda$9$lambda$8(this.arg$0, (CallableMemberDescriptor)o);
    }
}
