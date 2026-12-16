// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.functions.Function2;

class AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$2 implements Function2
{
    public static final AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$2 INSTANCE;
    
    public AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$2() {
    }
    
    static {
        INSTANCE = new AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return loadPropertyConstant$lambda$2((AnnotationsContainerWithConstants)o, (MemberSignature)o2);
    }
}
