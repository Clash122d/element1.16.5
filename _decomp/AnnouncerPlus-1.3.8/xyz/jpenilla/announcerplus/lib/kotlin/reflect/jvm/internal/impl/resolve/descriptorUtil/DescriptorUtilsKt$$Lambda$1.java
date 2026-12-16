// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DescriptorUtilsKt$$Lambda$1 implements Function1
{
    public static final DescriptorUtilsKt$$Lambda$1 INSTANCE;
    
    public DescriptorUtilsKt$$Lambda$1() {
    }
    
    static {
        INSTANCE = new DescriptorUtilsKt$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o) {
        return _get_parentsWithSelf_$lambda$8((DeclarationDescriptor)o);
    }
}
