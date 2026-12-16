// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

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
        return enhanceSignature$lambda$9((CallableMemberDescriptor)o);
    }
}
