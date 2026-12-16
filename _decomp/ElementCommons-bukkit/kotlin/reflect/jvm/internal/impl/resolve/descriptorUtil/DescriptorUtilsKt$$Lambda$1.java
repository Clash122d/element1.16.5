// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.functions.Function1;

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
