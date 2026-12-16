// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;

class AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$1 implements Function2
{
    public static final AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$1 INSTANCE;
    
    public AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$1() {
    }
    
    static {
        INSTANCE = new AbstractBinaryClassAnnotationAndConstantLoader$$Lambda$1();
    }
    
    @Override
    public Object invoke(final Object o, final Object o2) {
        return loadAnnotationDefaultValue$lambda$1((AnnotationsContainerWithConstants)o, (MemberSignature)o2);
    }
}
