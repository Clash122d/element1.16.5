// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorUtilsKt$$Lambda$3 implements Function1
{
    private final boolean arg$0;
    
    public DescriptorUtilsKt$$Lambda$3(final boolean arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return overriddenTreeAsSequence$lambda$12$lambda$11(this.arg$0, (CallableMemberDescriptor)o);
    }
}
