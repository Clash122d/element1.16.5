// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$0 implements Function1
{
    public static final SignatureEnhancement$$Lambda$0 INSTANCE;
    
    public SignatureEnhancement$$Lambda$0() {
    }
    
    static {
        INSTANCE = new SignatureEnhancement$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return enhanceSignature$lambda$2((CallableMemberDescriptor)o);
    }
}
