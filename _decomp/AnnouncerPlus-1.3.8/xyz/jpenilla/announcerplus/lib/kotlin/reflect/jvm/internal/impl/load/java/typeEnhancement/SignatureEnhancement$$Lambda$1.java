// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class SignatureEnhancement$$Lambda$1 implements Function1
{
    private final ValueParameterDescriptor arg$0;
    
    public SignatureEnhancement$$Lambda$1(final ValueParameterDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return enhanceSignature$lambda$8$lambda$7(this.arg$0, (CallableMemberDescriptor)o);
    }
}
