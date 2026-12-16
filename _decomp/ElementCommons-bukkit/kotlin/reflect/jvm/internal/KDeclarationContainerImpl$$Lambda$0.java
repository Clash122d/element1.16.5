// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.jvm.functions.Function2;

class KDeclarationContainerImpl$$Lambda$0 implements Function2
{
    public static final KDeclarationContainerImpl$$Lambda$0 INSTANCE;
    
    public KDeclarationContainerImpl$$Lambda$0() {
    }
    
    static {
        INSTANCE = new KDeclarationContainerImpl$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return findPropertyDescriptor$lambda$3((DescriptorVisibility)o, (DescriptorVisibility)o2);
    }
}
