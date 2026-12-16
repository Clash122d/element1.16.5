// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;

class DescriptorEquivalenceForOverrides$$Lambda$0 implements Function2
{
    public static final DescriptorEquivalenceForOverrides$$Lambda$0 INSTANCE;
    
    public DescriptorEquivalenceForOverrides$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DescriptorEquivalenceForOverrides$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return areTypeParametersEquivalent$lambda$0((DeclarationDescriptor)o, (DeclarationDescriptor)o2);
    }
}
