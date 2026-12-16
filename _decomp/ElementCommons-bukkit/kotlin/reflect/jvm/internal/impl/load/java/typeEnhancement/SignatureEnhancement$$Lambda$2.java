// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$2 implements Function1
{
    public static final SignatureEnhancement$$Lambda$2 INSTANCE;
    
    public SignatureEnhancement$$Lambda$2() {
    }
    
    static {
        INSTANCE = new SignatureEnhancement$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return enhanceSignature$lambda$10((CallableMemberDescriptor)o);
    }
}
