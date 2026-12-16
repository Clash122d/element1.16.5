// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;

class DescriptorEquivalenceForOverrides$$Lambda$3 implements Function2
{
    private final CallableDescriptor arg$0;
    private final CallableDescriptor arg$1;
    
    public DescriptorEquivalenceForOverrides$$Lambda$3(final CallableDescriptor arg$0, final CallableDescriptor arg$2) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return areCallableDescriptorsEquivalent$lambda$3$lambda$2(this.arg$0, this.arg$1, (DeclarationDescriptor)o, (DeclarationDescriptor)o2);
    }
}
