// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function2;

class DescriptorEquivalenceForOverrides$$Lambda$1 implements Function2
{
    public static final DescriptorEquivalenceForOverrides$$Lambda$1 INSTANCE;
    
    public DescriptorEquivalenceForOverrides$$Lambda$1() {
    }
    
    static {
        INSTANCE = new DescriptorEquivalenceForOverrides$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return areCallableDescriptorsEquivalent$lambda$1((DeclarationDescriptor)o, (DeclarationDescriptor)o2);
    }
}
